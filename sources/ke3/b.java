package ke3;

/* loaded from: classes6.dex */
public abstract class b {
    public static String a(String str) {
        if (str == null || str.isEmpty()) {
            return str;
        }
        int length = str.length();
        StringBuilder sb6 = new StringBuilder(length);
        for (int i16 = 0; i16 < length; i16++) {
            sb6.append((char) ((byte) (((((byte) str.charAt(i16)) ^ (i16 - length)) ^ 60) & 255)));
        }
        return sb6.toString();
    }
}
