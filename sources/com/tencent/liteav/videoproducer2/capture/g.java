package com.tencent.liteav.videoproducer2.capture;

/* loaded from: classes13.dex */
final /* synthetic */ class g implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    private final NativeScreenCaptureListener f28717a;

    private g(NativeScreenCaptureListener nativeScreenCaptureListener) {
        this.f28717a = nativeScreenCaptureListener;
    }

    public static Runnable a(NativeScreenCaptureListener nativeScreenCaptureListener) {
        return new g(nativeScreenCaptureListener);
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f28717a.notifyCaptureError();
    }
}
