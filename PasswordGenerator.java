import java.security.SecureRandom;
import java.util.Scanner;

public class PasswordGenerator {

    // Define character sets for the password
    private static final String UPPERCASE_LETTERS = "ABCDEFGHIJKLMNOPQRSTUVWXYZ";
    private static final String LOWERCASE_LETTERS = "abcdefghijklmnopqrstuvwxyz";
    private static final String NUMBERS = "0123456789";
    private static final String SPECIAL_CHARACTERS = "@#$%^&*()-_=+[]{}|;:,.<>?/";

    // SecureRandom is more secure than Random
    private static final SecureRandom random = new SecureRandom();

    // Method to generate a password
    public static String generatePassword(int length, boolean useUpper, boolean useLower,
                                          boolean useNumbers, boolean useSpecial) {

        if (!useUpper && !useLower && !useNumbers && !useSpecial) {
            throw new IllegalArgumentException("At least one character type must be selected.");
        }

        StringBuilder password = new StringBuilder(length);
        String characterPool = "";

        // Add character sets based on user preferences
        if (useUpper) {
            characterPool += UPPERCASE_LETTERS;
        }
        if (useLower) {
            characterPool += LOWERCASE_LETTERS;
        }
        if (useNumbers) {
            characterPool += NUMBERS;
        }
        if (useSpecial) {
            characterPool += SPECIAL_CHARACTERS;
        }

        // Generate password
        for (int i = 0; i < length; i++) {
            int index = random.nextInt(characterPool.length());
            password.append(characterPool.charAt(index));
        }

        return password.toString();
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // Get password length
        System.out.println("Enter the desired password length:");
        int length = sc.nextInt();

        // Ask user preferences
        System.out.println("Include uppercase letters? (true/false):");
        boolean useUpper = sc.nextBoolean();

        System.out.println("Include lowercase letters? (true/false):");
        boolean useLower = sc.nextBoolean();

        System.out.println("Include numbers? (true/false):");
        boolean useNumbers = sc.nextBoolean();

        System.out.println("Include special characters? (true/false):");
        boolean useSpecial = sc.nextBoolean();

        // Generate and display password
        try {
            String password = generatePassword(length, useUpper, useLower, useNumbers, useSpecial);
            System.out.println("Generated Password: " + password);
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }

        sc.close();
    }
}