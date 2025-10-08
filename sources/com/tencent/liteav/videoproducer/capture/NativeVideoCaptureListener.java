package com.tencent.liteav.videoproducer.capture;

import com.tencent.liteav.base.annotations.JNINamespace;
import com.tencent.liteav.base.util.LiteavLog;
import com.tencent.liteav.base.util.k;
import com.tencent.liteav.videobase.frame.PixelFrame;
import com.tencent.liteav.videobase.videobase.e;
import com.tencent.liteav.videoproducer.capture.CaptureSourceInterface;

@JNINamespace("liteav::video")
/* loaded from: classes13.dex */
class NativeVideoCaptureListener implements com.tencent.liteav.videobase.videobase.c, CaptureSourceInterface.CaptureSourceListener {
    private static final String TAG = "NativeVideoCaptureListener";
    private long mNativeHandler;

    public NativeVideoCaptureListener(long j16) {
        this.mNativeHandler = j16;
    }

    private static native void nativeOnAutoFocusEnabled(long j16, boolean z16);

    private static native void nativeOnCaptureError(long j16, int i16, String str);

    private static native void nativeOnCaptureFirstFrame(long j16);

    private static native void nativeOnCapturePaused(long j16);

    private static native void nativeOnCaptureResumed(long j16);

    private static native void nativeOnCaptureStopped(long j16);

    private static native void nativeOnFrameAvailable(long j16, PixelFrame pixelFrame);

    private static native void nativeOnScreenDisplayOrientationChanged(long j16, int i16);

    private static native void nativeOnStartFinish(long j16, boolean z16);

    private static native void nativeOnZoomEnabled(long j16, boolean z16);

    public synchronized void notifyError(e.a aVar, String str) {
        if (this.mNativeHandler == 0) {
            return;
        }
        int iA = com.tencent.liteav.videobase.videobase.e.a(aVar);
        if (iA != 0) {
            nativeOnCaptureError(this.mNativeHandler, iA, str);
            return;
        }
        LiteavLog.i(TAG, "notifyError error code:" + aVar + ", do not need transfer to LiteAvCode:" + iA);
    }

    public void notifyEvent(e.b bVar, int i16, String str) {
    }

    @Override // com.tencent.liteav.videobase.videobase.c
    public synchronized void notifyWarning(e.c cVar, String str) {
    }

    public synchronized void onCameraTouchEnable(boolean z16) {
        long j16 = this.mNativeHandler;
        if (j16 != 0) {
            nativeOnAutoFocusEnabled(j16, !z16);
        }
    }

    public synchronized void onCameraZoomEnable(boolean z16) {
        long j16 = this.mNativeHandler;
        if (j16 != 0) {
            nativeOnZoomEnabled(j16, z16);
        }
    }

    public synchronized void onCaptureError() {
    }

    public synchronized void onCaptureFirstFrame() {
        long j16 = this.mNativeHandler;
        if (j16 != 0) {
            nativeOnCaptureFirstFrame(j16);
        }
    }

    public synchronized void onFrameAvailable(CaptureSourceInterface captureSourceInterface, PixelFrame pixelFrame) {
        long j16 = this.mNativeHandler;
        if (j16 != 0) {
            nativeOnFrameAvailable(j16, pixelFrame);
        }
    }

    public synchronized void onScreenDisplayOrientationChanged(k kVar) {
        long j16 = this.mNativeHandler;
        if (j16 != 0) {
            nativeOnScreenDisplayOrientationChanged(j16, k.a(kVar));
        }
    }

    public synchronized void onStartFinish(boolean z16) {
        long j16 = this.mNativeHandler;
        if (j16 != 0) {
            nativeOnStartFinish(j16, z16);
        }
    }

    public synchronized void resetNativeHandle() {
        this.mNativeHandler = 0L;
    }

    public synchronized void updateStatus(com.tencent.liteav.videobase.videobase.f fVar, Object obj) {
    }

    public synchronized void notifyEvent(e.b bVar, Object obj, String str) {
        long j16 = this.mNativeHandler;
        if (j16 == 0) {
            return;
        }
        if (bVar == e.b.EVT_VIDEO_CAPTURE_FIRST_FRAME) {
            nativeOnCaptureFirstFrame(j16);
            return;
        }
        if (bVar == e.b.EVT_VIDEO_CAPTURE_SCREEN_CAPTURE_INTERRUPTED) {
            nativeOnCapturePaused(j16);
        } else if (bVar == e.b.EVT_VIDEO_CAPTURE_SCREEN_CAPTURE_RESUME) {
            nativeOnCaptureResumed(j16);
        } else {
            if (bVar == e.b.EVT_VIDEO_CAPTURE_SCREEN_CAPTURE_STOP_SUCCESS) {
                nativeOnCaptureStopped(j16);
            }
        }
    }

    @Override // com.tencent.liteav.videobase.videobase.c
    public synchronized void updateStatus(com.tencent.liteav.videobase.videobase.f fVar, int i16, Object obj) {
    }
}
