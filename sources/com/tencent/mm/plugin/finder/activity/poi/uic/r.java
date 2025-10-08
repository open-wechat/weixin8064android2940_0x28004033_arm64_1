package com.tencent.mm.plugin.finder.activity.poi.uic;

import com.google.android.material.appbar.AppBarLayout;

/* loaded from: classes2.dex */
public final class r implements com.google.android.material.appbar.g {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ u0 f96275a;

    public r(u0 u0Var) {
        this.f96275a = u0Var;
    }

    @Override // com.google.android.material.appbar.e
    public final void a(AppBarLayout appBarLayout, int i16) {
        u0 u0Var = this.f96275a;
        if (u0Var.f96283h == null || i16 != 0 || appBarLayout == null) {
            return;
        }
        appBarLayout.postDelayed(new q(u0Var), 250L);
    }
}
