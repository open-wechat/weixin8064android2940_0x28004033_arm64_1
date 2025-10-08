package com.tencent.mm.rfx;

import android.graphics.Matrix;
import qa5.k;

/* loaded from: classes14.dex */
public class RfxPagPlayer {
    private RfxPagSurface pagSurface = null;
    private long nativePlayer = 0;

    static {
        k.a("xlabeffect");
        nativeInit();
    }

    public RfxPagPlayer() {
        nativeSetup();
    }

    private native void nativeFinalize();

    private native RfxPagComposition nativeGetComposition();

    private native void nativeGetMatrix(float[] fArr);

    private static final native void nativeInit();

    private final native void nativeRelease();

    private native void nativeSetMatrix(float f16, float f17, float f18, float f19, float f26, float f27);

    private native void nativeSetSurface(long j16);

    private final native void nativeSetup();

    public native long duration();

    public void finalize() {
        nativeFinalize();
    }

    public boolean flush() {
        return flushAndFenceSync(null);
    }

    public native boolean flushAndFenceSync(long[] jArr);

    public native RfxPagFrameInfo flushWithInfo();

    public RfxPagFile getComposition() {
        return (RfxPagFile) nativeGetComposition();
    }

    public native double getProgress();

    public RfxPagSurface getSurface() {
        return this.pagSurface;
    }

    public Matrix matrix() {
        float[] fArr = new float[9];
        nativeGetMatrix(fArr);
        Matrix matrix = new Matrix();
        matrix.setValues(fArr);
        return matrix;
    }

    public native float maxFrameRate();

    public native void prepare();

    public void release() {
        nativeRelease();
    }

    public native int scaleMode();

    public native void setComposition(RfxPagFile rfxPagFile);

    public void setMatrix(Matrix matrix) {
        float[] fArr = new float[9];
        matrix.getValues(fArr);
        nativeSetMatrix(fArr[0], fArr[3], fArr[1], fArr[4], fArr[2], fArr[5]);
    }

    public native void setMaxFrameRate(float f16);

    public native void setProgress(double d16);

    public native void setScaleMode(int i16);

    public void setSurface(RfxPagSurface rfxPagSurface) {
        this.pagSurface = rfxPagSurface;
        if (rfxPagSurface == null) {
            nativeSetSurface(0L);
        } else {
            nativeSetSurface(rfxPagSurface.nativeSurface);
        }
    }

    public native boolean waitSync(long j16);
}
