class Solution {
    public String resultingString(String s) {
        StringBuilder st = new StringBuilder();
        for (char ch : s.toCharArray()) {
            if (st.length() > 0 && isConsecutive(st.charAt(st.length() - 1), ch)) {
                st.deleteCharAt(st.length() - 1);
            } else {
                st.append(ch);
            }
        }
        return st.toString();
    }

    private static boolean isConsecutive(char a, char b) {
        int diff = Math.abs(a - b);
        return diff == 1 || diff == 25;
    }
}