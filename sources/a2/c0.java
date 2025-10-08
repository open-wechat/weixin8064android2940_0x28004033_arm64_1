package a2;

import org.chromium.net.NetError;

/* loaded from: classes12.dex */
public abstract class c0 implements Comparable {

    /* renamed from: d, reason: collision with root package name */
    public static final b0 f689d = new b0(null);

    /* renamed from: e, reason: collision with root package name */
    public static final float f690e;

    static {
        a(1.0f);
        a(-1.0f);
        f690e = Float.intBitsToFloat(1056964608);
    }

    public static short a(float f16) {
        int i16;
        int i17;
        f689d.getClass();
        int iFloatToRawIntBits = Float.floatToRawIntBits(f16);
        int i18 = iFloatToRawIntBits >>> 31;
        int i19 = (iFloatToRawIntBits >>> 23) & 255;
        int i26 = iFloatToRawIntBits & 8388607;
        int i27 = 31;
        int i28 = 0;
        if (i19 == 255) {
            if (i26 != 0) {
                i17 = 512;
                i28 = i17;
            }
            i16 = (i18 << 15) | (i27 << 10) | i28;
        } else {
            int i29 = i19 + NetError.ERR_PROXY_AUTH_REQUESTED + 15;
            if (i29 >= 31) {
                i27 = 49;
            } else if (i29 > 0) {
                i28 = i26 >> 13;
                if ((i26 & 4096) != 0) {
                    i16 = (((i29 << 10) | i28) + 1) | (i18 << 15);
                } else {
                    i27 = i29;
                }
            } else if (i29 >= -10) {
                int i36 = (i26 | 8388608) >> (1 - i29);
                if ((i36 & 4096) != 0) {
                    i36 += 8192;
                }
                i17 = i36 >> 13;
                i27 = 0;
                i28 = i17;
            } else {
                i27 = 0;
            }
            i16 = (i18 << 15) | (i27 << 10) | i28;
        }
        return (short) i16;
    }

    public static final float b(short s16) {
        int i16;
        int i17;
        int i18;
        int i19 = s16 & 65535;
        int i26 = 32768 & i19;
        int i27 = (i19 >>> 10) & 31;
        int i28 = i19 & 1023;
        if (i27 != 0) {
            int i29 = i28 << 13;
            if (i27 == 31) {
                i16 = 255;
                if (i29 != 0) {
                    i29 |= 4194304;
                }
            } else {
                i16 = (i27 - 15) + 127;
            }
            int i36 = i16;
            i17 = i29;
            i18 = i36;
        } else {
            if (i28 != 0) {
                float fIntBitsToFloat = Float.intBitsToFloat(i28 + 1056964608) - f690e;
                return i26 == 0 ? fIntBitsToFloat : -fIntBitsToFloat;
            }
            i18 = 0;
            i17 = 0;
        }
        return Float.intBitsToFloat((i18 << 23) | (i26 << 16) | i17);
    }
}
