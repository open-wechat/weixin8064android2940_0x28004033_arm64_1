package s;

import android.text.TextUtils;

/* loaded from: classes11.dex */
public abstract class m {

    /* renamed from: a, reason: collision with root package name */
    public static final char[] f351255a = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'a', 'b', 'c', 'd', 'e', 'f'};

    public static String a(byte[] bArr) {
        if (bArr == null || bArr.length == 0) {
            return "";
        }
        char[] cArr = new char[bArr.length * 2];
        for (int i16 = 0; i16 < bArr.length; i16++) {
            byte b16 = bArr[i16];
            int i17 = i16 * 2;
            char[] cArr2 = f351255a;
            cArr[i17 + 1] = cArr2[b16 & 15];
            cArr[i17] = cArr2[((byte) (b16 >>> 4)) & 15];
        }
        return new String(cArr);
    }

    public static byte[] b(String str) {
        int i16 = 0;
        if (TextUtils.isEmpty(str)) {
            return new byte[0];
        }
        int length = str.length();
        byte[] bArr = new byte[length / 2];
        while (true) {
            int i17 = i16 + 1;
            if (i17 >= length) {
                return bArr;
            }
            bArr[i16 / 2] = (byte) ((Character.digit(str.charAt(i16), 16) << 4) + Character.digit(str.charAt(i17), 16));
            i16 += 2;
        }
    }
}
