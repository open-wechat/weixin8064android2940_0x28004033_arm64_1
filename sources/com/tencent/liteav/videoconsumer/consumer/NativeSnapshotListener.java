package com.tencent.liteav.videoconsumer.consumer;

import android.graphics.Bitmap;
import com.tencent.liteav.base.annotations.JNINamespace;

@JNINamespace("liteav::video")
/* loaded from: classes8.dex */
public class NativeSnapshotListener {
    private long mNativeVideoSnapListener;

    private NativeSnapshotListener(long j16) {
        this.mNativeVideoSnapListener = j16;
    }

    private native void nativeDestroy(long j16);

    private native void nativeOnComplete(long j16, Bitmap bitmap);

    public void finalize() throws Throwable {
        long j16 = this.mNativeVideoSnapListener;
        if (j16 != 0) {
            nativeDestroy(j16);
            this.mNativeVideoSnapListener = 0L;
        }
        super.finalize();
    }

    public void onComplete(Bitmap bitmap) {
        long j16 = this.mNativeVideoSnapListener;
        if (j16 != 0) {
            nativeOnComplete(j16, bitmap);
            this.mNativeVideoSnapListener = 0L;
        }
    }
}
