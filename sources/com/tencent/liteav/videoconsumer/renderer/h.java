package com.tencent.liteav.videoconsumer.renderer;

/* loaded from: classes13.dex */
final /* synthetic */ class h implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    private final e f28491a;

    private h(e eVar) {
        this.f28491a = eVar;
    }

    public static Runnable a(e eVar) {
        return new h(eVar);
    }

    @Override // java.lang.Runnable
    public final void run() {
        e.b(this.f28491a);
    }
}
