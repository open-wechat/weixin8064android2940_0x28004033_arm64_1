package org.libpag;

import android.graphics.Bitmap;
import android.hardware.HardwareBuffer;
import android.os.Build;
import android.util.Pair;

/* loaded from: classes9.dex */
public class PAGDecoder {
    private long nativeContext;

    static {
        fn5.a.a("pag");
        nativeInit();
    }

    private PAGDecoder(long j16) {
        this.nativeContext = j16;
    }

    public static PAGDecoder Make(PAGComposition pAGComposition) {
        return Make(pAGComposition, pAGComposition.frameRate(), 1.0f);
    }

    private static native long MakeFrom(PAGComposition pAGComposition, float f16, float f17);

    private native void nativeFinalize();

    private static native void nativeInit();

    private native void nativeRelease();

    public native boolean checkFrameChanged(int i16);

    public native boolean copyFrameTo(Bitmap bitmap, int i16);

    public void finalize() {
        nativeFinalize();
    }

    public Bitmap frameAtIndex(int i16) {
        boolean zCopyFrameTo;
        Pair pairA = a.a(width(), height(), false);
        Object obj = pairA.first;
        if (obj == null) {
            return null;
        }
        Object obj2 = pairA.second;
        if (obj2 == null || Build.VERSION.SDK_INT < 26) {
            zCopyFrameTo = copyFrameTo((Bitmap) obj, i16);
        } else {
            zCopyFrameTo = readFrame(i16, (HardwareBuffer) obj2);
            ((HardwareBuffer) pairA.second).close();
        }
        if (zCopyFrameTo) {
            return (Bitmap) pairA.first;
        }
        return null;
    }

    public native float frameRate();

    public native int height();

    public native int numFrames();

    public native boolean readFrame(int i16, HardwareBuffer hardwareBuffer);

    public void release() {
        nativeRelease();
    }

    public native int width();

    public static PAGDecoder Make(PAGComposition pAGComposition, float f16, float f17) {
        long jMakeFrom = MakeFrom(pAGComposition, f16, f17);
        if (jMakeFrom == 0) {
            return null;
        }
        return new PAGDecoder(jMakeFrom);
    }
}
