package dev.ryk;

import org.bukkit.Bukkit;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerCommandPreprocessEvent;
import org.bukkit.plugin.java.JavaPlugin;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;

public class main extends JavaPlugin implements Listener {

    private File normalLogFile;
    private File opLogFile;

    @Override
    public void onEnable() {
        Bukkit.getPluginManager().registerEvents(this, this);

        if (!getDataFolder().exists()) {
            getDataFolder().mkdirs();
        }

        normalLogFile = new File(getDataFolder(), "commands.log");
        opLogFile = new File(getDataFolder(), "op-commands.log");

        try {
            if (!normalLogFile.exists()) {
                normalLogFile.createNewFile();
            }

            if (!opLogFile.exists()) {
                opLogFile.createNewFile();
            }
        } catch (IOException e) {
            e.printStackTrace();
        }

        getLogger().info("CommandLogger enabled!");
    }

    @Override
    public void onDisable() {
        getLogger().info("CommandLogger disabled!");
    }

    @EventHandler
    public void onCommand(PlayerCommandPreprocessEvent event) {
        Player player = event.getPlayer();
        String command = event.getMessage();

        String timestamp = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").format(new Date());

        String logLine = "[" + timestamp + "] " + player.getName() + ": " + command;

        logToFile(normalLogFile, logLine);

        if (player.isOp() || player.hasPermission("*")) {
            logToFile(opLogFile, logLine);
        }
    }

    private void logToFile(File file, String text) {
        try {
            FileWriter writer = new FileWriter(file, true);
            writer.write(text + System.lineSeparator());
            writer.close();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}