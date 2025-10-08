package com.tencent.mm.plugin.appbrand.page;

/* loaded from: classes6.dex */
public final class o9 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final Runnable f81851d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ p9 f81852e;

    public o9(p9 p9Var, Runnable runnable, e9 e9Var) {
        this.f81852e = p9Var;
        this.f81851d = runnable;
        p9Var.D.add(this);
    }

    @Override // java.lang.Runnable
    public void run() {
        this.f81852e.D.remove(this);
        this.f81851d.run();
    }
}
