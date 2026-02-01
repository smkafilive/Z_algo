public class Zalgo {

    public static void search(String text, String pattern) {

        String combined = pattern + "$" + text;
        int[] Z = buildZArray(combined);
        int patternLength = pattern.length();

        for (int i = 0; i < Z.length; i++) {
            if (Z[i] == patternLength) {
                System.out.println("Pattern found at index: " + (i - patternLength - 1));
            }
        }
    }


    public static int[] buildZArray(String s) {

        int n = s.length();
        int[] Z = new int[n];

        int L = 0, R = 0;

        for (int i = 1; i < n; i++) {

            if (i <= R) {
                Z[i] = Math.min(R - i + 1, Z[i - L]);
            }



            while (i + Z[i] < n && s.charAt(Z[i]) == s.charAt(i + Z[i])) {
                Z[i]++;
            }

            if (i + Z[i] - 1 > R) {
                L = i;
                R = i + Z[i] - 1;
            }
        }

        return Z;
    }
}
