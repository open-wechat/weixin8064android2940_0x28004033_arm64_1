package com.tencent.mm.plugin.appbrand.platform.window.activity;

/* loaded from: classes8.dex */
public final class e implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ g f82482d;

    public e(g gVar) {
        this.f82482d = gVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        g gVar = this.f82482d;
        if (gVar.f82497i.getAndSet(true)) {
            return;
        }
        gVar.f82493e.run();
    }
}
