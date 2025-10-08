package com.tencent.mm.plugin.appbrand.ui.recents;

import androidx.recyclerview.widget.h2;

/* loaded from: classes8.dex */
public final class u0 extends androidx.recyclerview.widget.e2 implements h2 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ AppBrandLauncherRecentsList f84929a;

    public u0(AppBrandLauncherRecentsList appBrandLauncherRecentsList, b0 b0Var) {
        this.f84929a = appBrandLauncherRecentsList;
    }

    @Override // androidx.recyclerview.widget.h2
    public void a() {
        this.f84929a.P(new t0(this, false));
    }

    @Override // androidx.recyclerview.widget.e2
    public void e(int i16, int i17) {
        this.f84929a.P(new t0(this, false));
    }

    @Override // androidx.recyclerview.widget.e2
    public void f(int i16, int i17, int i18) {
        this.f84929a.P(new t0(this, false));
    }

    @Override // androidx.recyclerview.widget.e2
    public void g(int i16, int i17) {
        this.f84929a.P(new t0(this, true));
    }
}
