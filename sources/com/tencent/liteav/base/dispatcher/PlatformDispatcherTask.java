package com.tencent.liteav.base.dispatcher;

import android.os.Handler;
import android.os.Looper;
import com.tencent.liteav.base.annotations.JNINamespace;

@JNINamespace("liteav")
/* loaded from: classes8.dex */
class PlatformDispatcherTask implements Runnable {
    private long mNativePlatformDispatcherTask;

    public PlatformDispatcherTask(long j16) {
        this.mNativePlatformDispatcherTask = j16;
    }

    private void destroyTask() {
        long j16 = this.mNativePlatformDispatcherTask;
        if (j16 != 0) {
            nativeDestroyTask(j16);
            this.mNativePlatformDispatcherTask = 0L;
        }
    }

    public static Handler getMainHandler() {
        return new Handler(Looper.getMainLooper());
    }

    private static native void nativeDestroyTask(long j16);

    private static native void nativeRunTask(long j16);

    public void finalize() throws Throwable {
        destroyTask();
        super.finalize();
    }

    @Override // java.lang.Runnable
    public void run() {
        long j16 = this.mNativePlatformDispatcherTask;
        if (j16 != 0) {
            nativeRunTask(j16);
            destroyTask();
        }
    }
}
