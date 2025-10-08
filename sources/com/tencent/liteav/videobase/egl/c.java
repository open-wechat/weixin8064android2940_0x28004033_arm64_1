package com.tencent.liteav.videobase.egl;

/* loaded from: classes13.dex */
final /* synthetic */ class c implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    private final EGLCore f28285a;

    private c(EGLCore eGLCore) {
        this.f28285a = eGLCore;
    }

    public static Runnable a(EGLCore eGLCore) {
        return new c(eGLCore);
    }

    @Override // java.lang.Runnable
    public final void run() {
        EGLCore.lambda$destroyAsync$0(this.f28285a);
    }
}
