package com.tencent.skyline.jni;

/* loaded from: classes8.dex */
class NativeRunnable implements Runnable {
    private boolean mHasRun;
    private final long mNativePeer;

    private NativeRunnable(long j16) {
        this.mNativePeer = j16;
    }

    public static NativeRunnable Create(long j16) {
        return new NativeRunnable(j16);
    }

    private native void releaseNative(long j16);

    private native void runNative(long j16);

    public void finalize() throws Throwable {
        super.finalize();
        if (this.mHasRun) {
            return;
        }
        releaseNative(this.mNativePeer);
    }

    @Override // java.lang.Runnable
    public void run() {
        if (this.mHasRun) {
            return;
        }
        runNative(this.mNativePeer);
        releaseNative(this.mNativePeer);
        this.mHasRun = true;
    }
}
