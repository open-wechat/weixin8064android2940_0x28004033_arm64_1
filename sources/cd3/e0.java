package cd3;

/* loaded from: classes11.dex */
public abstract class e0 {

    /* renamed from: a, reason: collision with root package name */
    public static final char[] f23055a = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'a', 'b', 'c', 'd', 'e', 'f'};

    public static String a(byte[] bArr, int i16, int i17) {
        char[] cArr = new char[(i17 - i16) * 2];
        int i18 = 0;
        while (i16 < i17) {
            byte b16 = bArr[i16];
            int i19 = i18 + 1;
            char[] cArr2 = f23055a;
            cArr[i18] = cArr2[(b16 >>> 4) & 15];
            i18 = i19 + 1;
            cArr[i19] = cArr2[b16 & 15];
            i16++;
        }
        return new String(cArr);
    }

    public static String b(String str) {
        StringBuilder sb6 = new StringBuilder(str.length());
        int i16 = 1;
        while (true) {
            int iCharAt = 0;
            try {
                try {
                    iCharAt = str.charAt(i16 - 1) ^ str.charAt(i16);
                    i16++;
                    if (i16 == str.length()) {
                        sb6.append((char) iCharAt);
                        return sb6.toString();
                    }
                    sb6.append((char) iCharAt);
                    return sb6.toString();
                } catch (Throwable th6) {
                    sb6.append((char) iCharAt);
                    throw th6;
                }
            }
        }
    }
}
