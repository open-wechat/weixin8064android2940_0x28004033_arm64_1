package com.google.android.gms.common.util;

/* loaded from: classes6.dex */
public class NumberUtils {
    private NumberUtils() {
    }

    public static int compare(int i16, int i17) {
        if (i16 < i17) {
            return -1;
        }
        return i16 == i17 ? 0 : 1;
    }

    public static boolean isNumeric(String str) throws NumberFormatException {
        try {
            Long.parseLong(str);
            return true;
        } catch (NumberFormatException unused) {
            return false;
        }
    }

    public static long parseHexLong(String str) throws NumberFormatException {
        if (str.length() <= 16) {
            if (str.length() != 16) {
                return Long.parseLong(str, 16);
            }
            return (Long.parseLong(str.substring(0, 8), 16) << 32) | Long.parseLong(str.substring(8), 16);
        }
        StringBuilder sb6 = new StringBuilder(str.length() + 37);
        sb6.append("Invalid input: ");
        sb6.append(str);
        sb6.append(" exceeds 16 characters");
        throw new NumberFormatException(sb6.toString());
    }

    public static int compare(long j16, long j17) {
        if (j16 < j17) {
            return -1;
        }
        return j16 == j17 ? 0 : 1;
    }
}
