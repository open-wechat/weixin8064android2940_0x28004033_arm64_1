package com.tencent.liteav.videoproducer2.capture;

import android.graphics.SurfaceTexture;
import android.os.Handler;
import android.os.Looper;
import com.tencent.liteav.base.annotations.JNINamespace;
import com.tencent.liteav.base.util.CustomHandler;
import com.tencent.liteav.videoproducer.capture.VirtualDisplayManager;

@JNINamespace("liteav::video")
/* loaded from: classes13.dex */
public class NativeScreenCaptureListener implements SurfaceTexture.OnFrameAvailableListener, VirtualDisplayManager.VirtualDisplayListener {
    private final CustomHandler mCallbackHandler = new CustomHandler(Looper.myLooper());
    private long mNativeHandle;

    public NativeScreenCaptureListener(long j16) {
        this.mNativeHandle = j16;
    }

    private static native void nativeOnCaptureError(long j16);

    private static native void nativeOnFrameAvailable(long j16, SurfaceTexture surfaceTexture);

    private static native void nativeOnStartFinish(long j16, boolean z16, boolean z17);

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized void notifyCaptureError() {
        long j16 = this.mNativeHandle;
        if (j16 != 0) {
            nativeOnCaptureError(j16);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized void notifyFrameAvailable(SurfaceTexture surfaceTexture) {
        long j16 = this.mNativeHandle;
        if (j16 != 0) {
            nativeOnFrameAvailable(j16, surfaceTexture);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized void notifyStartFinish(boolean z16, boolean z17) {
        long j16 = this.mNativeHandle;
        if (j16 != 0) {
            nativeOnStartFinish(j16, z16, z17);
        }
    }

    public Handler getCallbackHandler() {
        return this.mCallbackHandler;
    }

    @Override // com.tencent.liteav.videoproducer.capture.VirtualDisplayManager.VirtualDisplayListener
    public void onCaptureError() {
        this.mCallbackHandler.runOrPost(g.a(this));
    }

    @Override // android.graphics.SurfaceTexture.OnFrameAvailableListener
    public void onFrameAvailable(SurfaceTexture surfaceTexture) {
        this.mCallbackHandler.runOrPost(e.a(this, surfaceTexture));
    }

    @Override // com.tencent.liteav.videoproducer.capture.VirtualDisplayManager.VirtualDisplayListener
    public void onStartFinish(boolean z16, boolean z17) {
        this.mCallbackHandler.runOrPost(f.a(this, z16, z17));
    }

    public synchronized void resetNativeHandle() {
        this.mNativeHandle = 0L;
    }
}
