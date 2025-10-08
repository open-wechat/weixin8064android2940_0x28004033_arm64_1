package com.tencent.liteav.videoconsumer.renderer;

import com.tencent.liteav.base.annotations.JNINamespace;
import com.tencent.rtmp.ui.AndroidViewEventListener;

@JNINamespace("liteav::video")
/* loaded from: classes11.dex */
public class NativeAndroidViewEventListener implements AndroidViewEventListener {
    private long mNativeHandler;

    public NativeAndroidViewEventListener(long j16) {
        this.mNativeHandler = j16;
    }

    private static native void nativeOnTap(long j16, int i16, int i17, int i18, int i19);

    private static native void nativeOnZoom(long j16, float f16);

    private static native void nativeonSizeChanged(long j16, int i16, int i17, int i18, int i19);

    @Override // com.tencent.rtmp.ui.AndroidViewEventListener
    public void onSizeChanged(int i16, int i17, int i18, int i19) {
        long j16 = this.mNativeHandler;
        if (j16 != 0) {
            nativeonSizeChanged(j16, i16, i17, i18, i19);
        }
    }

    @Override // com.tencent.rtmp.ui.AndroidViewEventListener
    public synchronized void onTap(int i16, int i17, int i18, int i19) {
        long j16 = this.mNativeHandler;
        if (j16 != 0) {
            nativeOnTap(j16, i16, i17, i18, i19);
        }
    }

    @Override // com.tencent.rtmp.ui.AndroidViewEventListener
    public void onZoom(float f16) {
        long j16 = this.mNativeHandler;
        if (j16 != 0) {
            nativeOnZoom(j16, f16);
        }
    }

    public synchronized void resetNativeHandle() {
        this.mNativeHandler = 0L;
    }
}
