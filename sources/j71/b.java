package j71;

/* loaded from: classes8.dex */
public abstract class b {

    /* renamed from: a, reason: collision with root package name */
    public static final char[] f278068a = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'A', 'B', 'C', 'D', 'E', 'F'};

    /* renamed from: b, reason: collision with root package name */
    public static final byte[] f278069b = {0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1, 2, 3, 4, 5, 6, 7, 8, 9, 0, 0, 0, 0, 0, 0, 0, 10, 11, 12, 13, 14, 15, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 10, 11, 12, 13, 14, 15, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0};

    public static byte[] a(String str) {
        byte[] bArr = new byte[str.length() / 2];
        int length = (str.length() / 2) * 2;
        int i16 = 0;
        int i17 = 0;
        while (i16 < length) {
            byte[] bArr2 = f278069b;
            int i18 = i16 + 1;
            bArr[i17] = (byte) ((bArr2[str.charAt(i16)] << 4) | bArr2[str.charAt(i18)]);
            i17++;
            i16 = i18 + 1;
        }
        return bArr;
    }

    public static String b(byte[] bArr) {
        int length = bArr.length;
        StringBuilder sb6 = new StringBuilder(length * 2);
        int i16 = length + 0;
        for (int i17 = 0; i17 < i16; i17++) {
            char[] cArr = f278068a;
            sb6.append(cArr[(bArr[i17] & 240) >> 4]);
            sb6.append(cArr[bArr[i17] & 15]);
        }
        return sb6.toString();
    }
}
