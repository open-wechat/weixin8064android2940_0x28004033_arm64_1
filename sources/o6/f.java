package o6;

import bm5.n;
import bm5.o;
import coil.size.OriginalSize;
import coil.size.PixelSize;
import coil.size.Size;

/* loaded from: classes12.dex */
public abstract class f {

    /* renamed from: a */
    public static final /* synthetic */ int f316767a = 0;

    static {
        n nVar = o.f17068h;
        nVar.a("GIF87a");
        nVar.a("GIF89a");
        nVar.a("RIFF");
        nVar.a("WEBP");
        nVar.a("VP8X");
        nVar.a("ftyp");
        nVar.a("msf1");
        nVar.a("hevc");
        nVar.a("hevx");
    }

    public static final int a(int i16, int i17, int i18, int i19, w6.g scale) {
        kotlin.jvm.internal.o.g(scale, "scale");
        int iHighestOneBit = Integer.highestOneBit(i16 / i18);
        if (iHighestOneBit < 1) {
            iHighestOneBit = 1;
        }
        int iHighestOneBit2 = Integer.highestOneBit(i17 / i19);
        if (iHighestOneBit2 < 1) {
            iHighestOneBit2 = 1;
        }
        int iOrdinal = scale.ordinal();
        if (iOrdinal == 0) {
            return Math.min(iHighestOneBit, iHighestOneBit2);
        }
        if (iOrdinal == 1) {
            return Math.max(iHighestOneBit, iHighestOneBit2);
        }
        throw new oh5.j();
    }

    public static final PixelSize b(int i16, int i17, Size dstSize, w6.g scale) {
        kotlin.jvm.internal.o.g(dstSize, "dstSize");
        kotlin.jvm.internal.o.g(scale, "scale");
        if (dstSize instanceof OriginalSize) {
            return new PixelSize(i16, i17);
        }
        if (!(dstSize instanceof PixelSize)) {
            throw new oh5.j();
        }
        PixelSize pixelSize = (PixelSize) dstSize;
        double d16 = d(i16, i17, pixelSize.f25614d, pixelSize.f25615e, scale);
        return new PixelSize(fi5.d.a(i16 * d16), fi5.d.a(d16 * i17));
    }

    public static final double c(double d16, double d17, double d18, double d19, w6.g scale) {
        kotlin.jvm.internal.o.g(scale, "scale");
        double d26 = d18 / d16;
        double d27 = d19 / d17;
        int iOrdinal = scale.ordinal();
        if (iOrdinal == 0) {
            return Math.max(d26, d27);
        }
        if (iOrdinal == 1) {
            return Math.min(d26, d27);
        }
        throw new oh5.j();
    }

    public static final double d(int i16, int i17, int i18, int i19, w6.g scale) {
        kotlin.jvm.internal.o.g(scale, "scale");
        double d16 = i18 / i16;
        double d17 = i19 / i17;
        int iOrdinal = scale.ordinal();
        if (iOrdinal == 0) {
            return Math.max(d16, d17);
        }
        if (iOrdinal == 1) {
            return Math.min(d16, d17);
        }
        throw new oh5.j();
    }
}
