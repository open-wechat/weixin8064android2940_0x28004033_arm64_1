package com.google.protobuf;

/* loaded from: classes14.dex */
public abstract class ob {

    /* renamed from: a, reason: collision with root package name */
    public static final kb f26987a;

    static {
        f26987a = (!(ib.f26823f && ib.f26822e) || i.a()) ? new lb() : new nb();
    }

    public static int a(byte[] bArr, int i16, int i17) {
        byte b16 = bArr[i16 - 1];
        int i18 = i17 - i16;
        if (i18 == 0) {
            if (b16 > -12) {
                b16 = -1;
            }
            return b16;
        }
        if (i18 == 1) {
            return c(b16, bArr[i16]);
        }
        if (i18 == 2) {
            return d(b16, bArr[i16], bArr[i16 + 1]);
        }
        throw new AssertionError();
    }

    public static int b(CharSequence charSequence) {
        int length = charSequence.length();
        int i16 = 0;
        int i17 = 0;
        while (i17 < length && charSequence.charAt(i17) < '\u0080') {
            i17++;
        }
        int i18 = length;
        while (true) {
            if (i17 >= length) {
                break;
            }
            char cCharAt = charSequence.charAt(i17);
            if (cCharAt < '\u0800') {
                i18 += ('\u007f' - cCharAt) >>> 31;
                i17++;
            } else {
                int length2 = charSequence.length();
                while (i17 < length2) {
                    char cCharAt2 = charSequence.charAt(i17);
                    if (cCharAt2 < '\u0800') {
                        i16 += ('\u007f' - cCharAt2) >>> 31;
                    } else {
                        i16 += 2;
                        if ('\ud800' <= cCharAt2 && cCharAt2 <= '\udfff') {
                            if (Character.codePointAt(charSequence, i17) < 65536) {
                                throw new mb(i17, length2);
                            }
                            i17++;
                        }
                    }
                    i17++;
                }
                i18 += i16;
            }
        }
        if (i18 >= length) {
            return i18;
        }
        StringBuilder sb6 = new StringBuilder(54);
        sb6.append("UTF-8 length does not fit in int: ");
        sb6.append(i18 + 4294967296L);
        throw new IllegalArgumentException(sb6.toString());
    }

    public static int c(int i16, int i17) {
        if (i16 > -12 || i17 > -65) {
            return -1;
        }
        return i16 ^ (i17 << 8);
    }

    public static int d(int i16, int i17, int i18) {
        if (i16 > -12 || i17 > -65 || i18 > -65) {
            return -1;
        }
        return (i16 ^ (i17 << 8)) ^ (i18 << 16);
    }
}
