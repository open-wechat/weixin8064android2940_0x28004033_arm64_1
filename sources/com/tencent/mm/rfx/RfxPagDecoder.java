package com.tencent.mm.rfx;

import android.graphics.Bitmap;
import android.hardware.HardwareBuffer;
import qa5.k;

/* loaded from: classes9.dex */
public class RfxPagDecoder {
    private long nativeDecoder;

    static {
        k.a("xlabeffect");
        nativeInit();
    }

    private RfxPagDecoder(long j16) {
        this.nativeDecoder = j16;
    }

    public static RfxPagDecoder Make(RfxPagFile rfxPagFile) {
        return Make(rfxPagFile, rfxPagFile.frameRate(), 1.0f);
    }

    private static native long MakeFromScale(RfxPagFile rfxPagFile, float f16, float f17);

    private static native long MakeFromWH(RfxPagFile rfxPagFile, float f16, int i16, int i17);

    private native void nativeFinalize();

    private static native void nativeInit();

    private native void nativeRelease();

    public native boolean checkFrameChanged(int i16);

    public native boolean copyFrameTo(Bitmap bitmap, int i16);

    public void finalize() {
        nativeFinalize();
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x004e  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x002d A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public android.graphics.Bitmap frameAtIndex(int r21) {
        /*
            Method dump skipped, instructions count: 250
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.rfx.RfxPagDecoder.frameAtIndex(int):android.graphics.Bitmap");
    }

    public native float frameRate();

    public native int height();

    public native int numFrames();

    public native boolean readFrame(int i16, HardwareBuffer hardwareBuffer);

    public void release() {
        nativeRelease();
    }

    public native int width();

    public static RfxPagDecoder Make(RfxPagFile rfxPagFile, int i16, int i17) {
        long jMakeFromWH = MakeFromWH(rfxPagFile, rfxPagFile.frameRate(), i16, i17);
        if (jMakeFromWH == 0) {
            return null;
        }
        return new RfxPagDecoder(jMakeFromWH);
    }

    public static RfxPagDecoder Make(RfxPagFile rfxPagFile, float f16, float f17) {
        long jMakeFromScale = MakeFromScale(rfxPagFile, f16, f17);
        if (jMakeFromScale == 0) {
            return null;
        }
        return new RfxPagDecoder(jMakeFromScale);
    }

    public static RfxPagDecoder Make(RfxPagFile rfxPagFile, float f16, int i16, int i17) {
        long jMakeFromWH = MakeFromWH(rfxPagFile, f16, i16, i17);
        if (jMakeFromWH == 0) {
            return null;
        }
        return new RfxPagDecoder(jMakeFromWH);
    }
}
