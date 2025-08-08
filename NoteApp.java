import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.io.*;

public class NoteApp extends JFrame {
    private JTextArea noteArea;
    private JButton saveButton, loadButton, clearButton;
    private static final String FILE_NAME = "notes.txt";

    public NoteApp() {
        setTitle("Simple Note App");
        setSize(500, 400);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        noteArea = new JTextArea();
        JScrollPane scrollPane = new JScrollPane(noteArea);

        saveButton = new JButton("Save");
        loadButton = new JButton("Load");
        clearButton = new JButton("Clear");

        JPanel buttonPanel = new JPanel();
        buttonPanel.add(saveButton);
        buttonPanel.add(loadButton);
        buttonPanel.add(clearButton);

        add(scrollPane, BorderLayout.CENTER);
        add(buttonPanel, BorderLayout.SOUTH);

        // Button actions
        saveButton.addActionListener(e -> saveNote());
        loadButton.addActionListener(e -> loadNote());
        clearButton.addActionListener(e -> noteArea.setText(""));

        setVisible(true);
    }

    private void saveNote() {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(FILE_NAME))) {
            writer.write(noteArea.getText());
            JOptionPane.showMessageDialog(this, "Note saved successfully!");
        } catch (IOException ex) {
            JOptionPane.showMessageDialog(this, "Error saving note: " + ex.getMessage());
        }
    }

    private void loadNote() {
        try (BufferedReader reader = new BufferedReader(new FileReader(FILE_NAME))) {
            noteArea.setText("");
            String line;
            while ((line = reader.readLine()) != null) {
                noteArea.append(line + "\n");
            }
        } catch (IOException ex) {
            JOptionPane.showMessageDialog(this, "Error loading note: " + ex.getMessage());
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(NoteApp::new);
    }
}