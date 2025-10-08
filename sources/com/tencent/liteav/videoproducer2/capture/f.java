package com.tencent.liteav.videoproducer2.capture;

/* loaded from: classes13.dex */
final /* synthetic */ class f implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    private final NativeScreenCaptureListener f28714a;

    /* renamed from: b, reason: collision with root package name */
    private final boolean f28715b;

    /* renamed from: c, reason: collision with root package name */
    private final boolean f28716c;

    private f(NativeScreenCaptureListener nativeScreenCaptureListener, boolean z16, boolean z17) {
        this.f28714a = nativeScreenCaptureListener;
        this.f28715b = z16;
        this.f28716c = z17;
    }

    public static Runnable a(NativeScreenCaptureListener nativeScreenCaptureListener, boolean z16, boolean z17) {
        return new f(nativeScreenCaptureListener, z16, z17);
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f28714a.notifyStartFinish(this.f28715b, this.f28716c);
    }
}
