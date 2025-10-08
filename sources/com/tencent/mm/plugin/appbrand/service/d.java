package com.tencent.mm.plugin.appbrand.service;

/* loaded from: classes6.dex */
public final class d implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Runnable f83487d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.plugin.appbrand.jsruntime.t f83488e;

    public d(Runnable runnable, com.tencent.mm.plugin.appbrand.jsruntime.t tVar) {
        this.f83487d = runnable;
        this.f83488e = tVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Runnable runnable = this.f83487d;
        if (runnable != null) {
            runnable.run();
        }
        ((rd5.t0) rd5.t0.f344539d).a(new c(this.f83488e));
    }
}
