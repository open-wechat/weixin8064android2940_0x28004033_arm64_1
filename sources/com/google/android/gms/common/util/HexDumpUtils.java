package com.google.android.gms.common.util;

import java.io.ByteArrayOutputStream;
import java.util.StringTokenizer;

/* loaded from: classes8.dex */
public final class HexDumpUtils {
    public static byte[] bytesFromString(String str) {
        StringTokenizer stringTokenizer = new StringTokenizer(str, " \t\n");
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        while (stringTokenizer.hasMoreTokens()) {
            try {
                byteArrayOutputStream.write(Integer.parseInt(stringTokenizer.nextToken(), 16) & 255);
            } catch (NumberFormatException unused) {
                return null;
            }
        }
        return byteArrayOutputStream.toByteArray();
    }

    public static String dump(byte[] bArr, int i16, int i17, boolean z16) {
        if (bArr == null || bArr.length == 0 || i16 < 0 || i17 <= 0 || i16 + i17 > bArr.length) {
            return null;
        }
        StringBuilder sb6 = new StringBuilder((z16 ? 75 : 57) * (((i17 + 16) - 1) / 16));
        int i18 = i17;
        int i19 = 0;
        int i26 = 0;
        while (i18 > 0) {
            if (i19 == 0) {
                sb6.append(i17 < 65536 ? String.format("%04X:", Integer.valueOf(i16)) : String.format("%08X:", Integer.valueOf(i16)));
                i26 = i16;
            } else if (i19 == 8) {
                sb6.append(" -");
            }
            sb6.append(String.format(" %02X", Integer.valueOf(bArr[i16] & 255)));
            i18--;
            i19++;
            if (z16 && (i19 == 16 || i18 == 0)) {
                int i27 = 16 - i19;
                if (i27 > 0) {
                    for (int i28 = 0; i28 < i27; i28++) {
                        sb6.append("   ");
                    }
                }
                if (i27 >= 8) {
                    sb6.append("  ");
                }
                sb6.append("  ");
                for (int i29 = 0; i29 < i19; i29++) {
                    char c16 = (char) bArr[i26 + i29];
                    if (c16 < ' ' || c16 > '~') {
                        c16 = '.';
                    }
                    sb6.append(c16);
                }
            }
            if (i19 == 16 || i18 == 0) {
                sb6.append('\n');
                i19 = 0;
            }
            i16++;
        }
        return sb6.toString();
    }
}
