package com.tencent.liteav.videoconsumer.renderer;

/* loaded from: classes13.dex */
final /* synthetic */ class o implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    private final j f28516a;

    private o(j jVar) {
        this.f28516a = jVar;
    }

    public static Runnable a(j jVar) {
        return new o(jVar);
    }

    @Override // java.lang.Runnable
    public final void run() {
        j jVar = this.f28516a;
        jVar.b(jVar.f28500h);
    }
}
