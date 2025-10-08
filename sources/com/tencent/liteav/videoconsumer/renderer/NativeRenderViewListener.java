package com.tencent.liteav.videoconsumer.renderer;

import android.graphics.Bitmap;
import android.view.Surface;
import com.tencent.liteav.base.annotations.JNINamespace;
import com.tencent.liteav.videoconsumer.renderer.RenderViewHelperInterface;

@JNINamespace("liteav::video")
/* loaded from: classes11.dex */
class NativeRenderViewListener implements RenderViewHelperInterface.RenderViewListener {
    private long mNativeHandler;

    public NativeRenderViewListener(long j16) {
        this.mNativeHandler = j16;
    }

    private static native void nativeOnRequestRedraw(long j16, Bitmap bitmap);

    private static native void nativeOnSurfaceChanged(long j16, Surface surface, boolean z16);

    private static native void nativeOnSurfaceDestroy(long j16);

    @Override // com.tencent.liteav.videoconsumer.renderer.RenderViewHelperInterface.RenderViewListener
    public synchronized void onRequestRedraw(Bitmap bitmap) {
        long j16 = this.mNativeHandler;
        if (j16 != 0) {
            nativeOnRequestRedraw(j16, bitmap);
        }
    }

    @Override // com.tencent.liteav.videoconsumer.renderer.RenderViewHelperInterface.RenderViewListener
    public synchronized void onSurfaceChanged(Surface surface, boolean z16) {
        long j16 = this.mNativeHandler;
        if (j16 != 0) {
            nativeOnSurfaceChanged(j16, surface, z16);
        }
    }

    @Override // com.tencent.liteav.videoconsumer.renderer.RenderViewHelperInterface.RenderViewListener
    public synchronized void onSurfaceDestroy() {
        long j16 = this.mNativeHandler;
        if (j16 != 0) {
            nativeOnSurfaceDestroy(j16);
        }
    }

    public synchronized void resetNativeHandle() {
        this.mNativeHandler = 0L;
    }
}
