package org.libpag;

import android.graphics.SurfaceTexture;
import android.view.Surface;

/* loaded from: classes13.dex */
class VideoSurface implements SurfaceTexture.OnFrameAvailableListener {
    long nativeContext = 0;

    static {
        fn5.a.a("pag");
        nativeInit();
    }

    private VideoSurface(int i16, int i17) {
        nativeSetup(i16, i17);
    }

    public static VideoSurface a(int i16, int i17) {
        VideoSurface videoSurface = new VideoSurface(i16, i17);
        if (videoSurface.nativeContext == 0) {
            return null;
        }
        return videoSurface;
    }

    private native void nativeFinalize();

    private static native void nativeInit();

    private native void nativeRelease();

    private native void nativeSetup(int i16, int i17);

    private native void notifyFrameAvailable();

    public void finalize() {
        nativeFinalize();
    }

    public native Surface getInputSurface();

    @Override // android.graphics.SurfaceTexture.OnFrameAvailableListener
    public void onFrameAvailable(SurfaceTexture surfaceTexture) {
        notifyFrameAvailable();
    }

    public void a() {
        nativeRelease();
    }
}
