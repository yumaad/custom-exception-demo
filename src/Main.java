public class Main {
    public static void validateAge(int age) throws AgeValidationException {
        if (age < 0 || age > 120) {
            throw new AgeValidationException("Invalid age: " + age);
        }
        System.out.println("Age is valid: " + age);
    }
    public static void main(String[] args) {
        int[] testAges = {25, -5, 130};

        for (int age : testAges) {
            try {
                System.out.println("\nChecking age: " + age);
                validateAge(age);
            } catch (AgeValidationException e) {
                System.out.println("Caught custom exception: " + e.getMessage());
            } catch (Exception e) {
                System.out.println("Caught unexpected exception: " + e.getMessage());
            } finally {
                System.out.println("Finished processing age: " + age);
            }
        }
    }
}