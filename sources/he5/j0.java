package he5;

import java.io.UTFDataFormatException;

/* loaded from: classes14.dex */
public abstract class j0 {
    public static String a(je5.a aVar, char[] cArr) throws UTFDataFormatException {
        int i16;
        int i17 = 0;
        while (true) {
            char c16 = (char) (aVar.readByte() & 255);
            if (c16 == 0) {
                return new String(cArr, 0, i17);
            }
            cArr[i17] = c16;
            if (c16 < '\u0080') {
                i17++;
            } else {
                if ((c16 & '\u00e0') == 192) {
                    int i18 = aVar.readByte() & 255;
                    if ((i18 & 192) != 128) {
                        throw new UTFDataFormatException("bad second byte");
                    }
                    i16 = i17 + 1;
                    cArr[i17] = (char) (((c16 & 31) << 6) | (i18 & 63));
                } else {
                    if ((c16 & '\u00f0') != 224) {
                        throw new UTFDataFormatException("bad byte");
                    }
                    int i19 = aVar.readByte() & 255;
                    int i26 = aVar.readByte() & 255;
                    if ((i19 & 192) != 128 || (i26 & 192) != 128) {
                        break;
                    }
                    i16 = i17 + 1;
                    cArr[i17] = (char) (((c16 & 15) << 12) | ((i19 & 63) << 6) | (i26 & 63));
                }
                i17 = i16;
            }
        }
        throw new UTFDataFormatException("bad second or third byte");
    }
}
