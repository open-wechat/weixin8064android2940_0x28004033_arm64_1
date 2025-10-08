package com.tencent.mm.plugin.appbrand.page;

/* loaded from: classes8.dex */
public abstract class i2 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final String f81638d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f81639e = false;

    /* renamed from: f, reason: collision with root package name */
    public boolean f81640f = false;

    public i2(String str) {
        this.f81638d = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if ((this.f81639e || this.f81640f) ? false : true) {
            this.f81639e = true;
            e2 e2Var = (e2) this;
            e2Var.f81502i.P(e2Var.f81500g, e2Var.f81638d);
            Runnable runnable = e2Var.f81501h;
            if (runnable != null) {
                runnable.run();
            }
        }
    }
}
