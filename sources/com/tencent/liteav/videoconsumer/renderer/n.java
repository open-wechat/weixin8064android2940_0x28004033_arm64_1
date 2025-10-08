package com.tencent.liteav.videoconsumer.renderer;

/* loaded from: classes13.dex */
final /* synthetic */ class n implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    private final j f28515a;

    private n(j jVar) {
        this.f28515a = jVar;
    }

    public static Runnable a(j jVar) {
        return new n(jVar);
    }

    @Override // java.lang.Runnable
    public final void run() {
        j.b(this.f28515a);
    }
}
