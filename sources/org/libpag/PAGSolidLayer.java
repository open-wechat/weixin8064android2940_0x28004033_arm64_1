package org.libpag;

/* loaded from: classes9.dex */
public class PAGSolidLayer extends PAGLayer {
    static {
        fn5.a.a("pag");
        nativeInit();
    }

    public PAGSolidLayer(long j16) {
        super(j16);
    }

    private static native void nativeInit();

    public native void setSolidColor(int i16);

    public native int solidColor();
}
