package xg5;

/* loaded from: classes8.dex */
public abstract class a {
    public static String a(byte[] bArr) {
        StringBuilder sb6 = new StringBuilder(bArr.length * 2);
        for (byte b16 : bArr) {
            int i16 = b16 & 255;
            sb6.append("0123456789abcdef".charAt(i16 >> 4));
            sb6.append("0123456789abcdef".charAt(i16 & 15));
        }
        return sb6.toString();
    }

    public static byte[] b(String str) {
        char[] charArray = str.toCharArray();
        int length = charArray.length / 2;
        byte[] bArr = new byte[length];
        for (int i16 = 0; i16 < length; i16++) {
            int i17 = i16 * 2;
            int iDigit = Character.digit(charArray[i17 + 1], 16) | (Character.digit(charArray[i17], 16) << 4);
            if (iDigit > 127) {
                iDigit -= 256;
            }
            bArr[i16] = (byte) iDigit;
        }
        return bArr;
    }
}
