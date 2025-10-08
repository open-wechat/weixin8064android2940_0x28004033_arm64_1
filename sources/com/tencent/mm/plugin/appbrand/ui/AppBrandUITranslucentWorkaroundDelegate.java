package com.tencent.mm.plugin.appbrand.ui;

/* loaded from: classes8.dex */
class AppBrandUITranslucentWorkaroundDelegate implements androidx.lifecycle.x, tw4.c {

    /* renamed from: d, reason: collision with root package name */
    public final AppBrandUI f84215d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f84216e = false;

    /* renamed from: f, reason: collision with root package name */
    public boolean f84217f = false;

    public AppBrandUITranslucentWorkaroundDelegate(AppBrandUI appBrandUI) {
        this.f84215d = appBrandUI;
    }

    @Override // tw4.c
    public void e2() {
        this.f84216e = true;
    }

    @androidx.lifecycle.l0(androidx.lifecycle.m.ON_RESUME)
    public void onActivityResumed() {
        if (this.f84217f) {
            tw4.f.b(this.f84215d);
            this.f84217f = false;
        }
    }

    @Override // tw4.c
    public void r4() {
        this.f84216e = false;
    }
}
