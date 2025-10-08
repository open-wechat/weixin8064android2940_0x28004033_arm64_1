package he5;

/* loaded from: classes15.dex */
public abstract class f0 {
    public static int a(je5.a aVar) {
        int i16;
        int i17 = 0;
        int i18 = -1;
        int i19 = 0;
        do {
            int i26 = aVar.readByte() & 255;
            i17 |= (i26 & 127) << (i19 * 7);
            i18 <<= 7;
            i19++;
            i16 = i26 & 128;
            if (i16 != 128) {
                break;
            }
        } while (i19 < 5);
        if (i16 != 128) {
            return ((i18 >> 1) & i17) != 0 ? i17 | i18 : i17;
        }
        throw new z("invalid LEB128 sequence");
    }

    public static int b(je5.a aVar) {
        int i16;
        int i17 = 0;
        int i18 = 0;
        do {
            int i19 = aVar.readByte() & 255;
            i17 |= (i19 & 127) << (i18 * 7);
            i18++;
            i16 = i19 & 128;
            if (i16 != 128) {
                break;
            }
        } while (i18 < 5);
        if (i16 != 128) {
            return i17;
        }
        throw new z("invalid LEB128 sequence");
    }

    public static int c(je5.b bVar, int i16) {
        int i17 = i16 >> 7;
        int i18 = (Integer.MIN_VALUE & i16) == 0 ? 0 : -1;
        int i19 = 0;
        boolean z16 = true;
        while (true) {
            int i26 = i17;
            int i27 = i16;
            i16 = i26;
            if (!z16) {
                return i19;
            }
            z16 = (i16 == i18 && (i16 & 1) == ((i27 >> 6) & 1)) ? false : true;
            bVar.e((byte) ((i27 & 127) | (z16 ? 128 : 0)));
            i19++;
            i17 = i16 >> 7;
        }
    }

    public static int d(je5.b bVar, int i16) {
        int i17 = i16 >>> 7;
        int i18 = 0;
        while (true) {
            int i19 = i17;
            int i26 = i16;
            i16 = i19;
            if (i16 == 0) {
                bVar.e((byte) (i26 & 127));
                return i18 + 1;
            }
            bVar.e((byte) ((i26 & 127) | 128));
            i18++;
            i17 = i16 >>> 7;
        }
    }
}
