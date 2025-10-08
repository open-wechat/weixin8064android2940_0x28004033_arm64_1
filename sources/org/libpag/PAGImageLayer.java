package org.libpag;

import java.nio.ByteBuffer;

/* loaded from: classes9.dex */
public class PAGImageLayer extends PAGLayer {
    static {
        fn5.a.a("pag");
        nativeInit();
    }

    public PAGImageLayer(long j16) {
        super(j16);
    }

    public static PAGImageLayer Make(int i16, int i17, long j16) {
        long jNativeMake = nativeMake(i16, i17, j16);
        if (jNativeMake == 0) {
            return null;
        }
        return new PAGImageLayer(jNativeMake);
    }

    private static native void nativeInit();

    private static native long nativeMake(int i16, int i17, long j16);

    private native void replaceImage(long j16);

    private native void setImage(long j16);

    public native long contentDuration();

    public native PAGVideoRange[] getVideoRanges();

    public native ByteBuffer imageBytes();

    public void replaceImage(PAGImage pAGImage) {
        replaceImage(pAGImage == null ? 0L : pAGImage.nativeContext);
    }

    public void setImage(PAGImage pAGImage) {
        setImage(pAGImage == null ? 0L : pAGImage.nativeContext);
    }
}
