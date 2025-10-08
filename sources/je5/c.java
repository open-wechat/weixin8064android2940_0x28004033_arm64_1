package je5;

import io.flutter.embedding.android.KeyboardMap;

/* loaded from: classes15.dex */
public abstract class c {
    public static int a(Comparable[] comparableArr, Comparable[] comparableArr2) {
        int length = comparableArr.length;
        int length2 = comparableArr2.length;
        if (length < length2) {
            return -1;
        }
        if (length > length2) {
            return 1;
        }
        for (int i16 = 0; i16 < length; i16++) {
            int iCompareTo = comparableArr[i16].compareTo(comparableArr2[i16]);
            if (iCompareTo != 0) {
                return iCompareTo;
            }
        }
        return 0;
    }

    public static int b(int[] iArr, int[] iArr2) {
        int length = iArr.length;
        int length2 = iArr2.length;
        if (length < length2) {
            return -1;
        }
        if (length > length2) {
            return 1;
        }
        for (int i16 = 0; i16 < length; i16++) {
            int iC = c(iArr[i16], iArr2[i16]);
            if (iC != 0) {
                return iC;
            }
        }
        return 0;
    }

    public static int c(int i16, int i17) {
        if (i16 == i17) {
            return 0;
        }
        return i16 < i17 ? -1 : 1;
    }

    public static int d(byte[] bArr, byte[] bArr2) {
        int length = bArr.length;
        int length2 = bArr2.length;
        if (length < length2) {
            return -1;
        }
        if (length > length2) {
            return 1;
        }
        for (int i16 = 0; i16 < length; i16++) {
            byte b16 = bArr[i16];
            byte b17 = bArr2[i16];
            int i17 = b16 == b17 ? 0 : (b16 & 255) < (b17 & 255) ? -1 : 1;
            if (i17 != 0) {
                return i17;
            }
        }
        return 0;
    }

    public static int e(short[] sArr, short[] sArr2) {
        int length = sArr.length;
        int length2 = sArr2.length;
        if (length < length2) {
            return -1;
        }
        if (length > length2) {
            return 1;
        }
        for (int i16 = 0; i16 < length; i16++) {
            short s16 = sArr[i16];
            short s17 = sArr2[i16];
            int i17 = s16 == s17 ? 0 : (s16 & 65535) < (s17 & 65535) ? -1 : 1;
            if (i17 != 0) {
                return i17;
            }
        }
        return 0;
    }

    public static int f(int i16, int i17) {
        if (i16 == i17) {
            return 0;
        }
        return (((long) i16) & KeyboardMap.kValueMask) < (((long) i17) & KeyboardMap.kValueMask) ? -1 : 1;
    }
}
