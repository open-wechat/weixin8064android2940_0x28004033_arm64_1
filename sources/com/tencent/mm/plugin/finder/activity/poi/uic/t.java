package com.tencent.mm.plugin.finder.activity.poi.uic;

import android.view.ViewGroup;
import com.google.android.material.appbar.AppBarLayout;

/* loaded from: classes2.dex */
public final class t implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ u0 f96278d;

    public t(u0 u0Var) {
        this.f96278d = u0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        u0 u0Var = this.f96278d;
        AppBarLayout appBarLayout = u0Var.C;
        ViewGroup.LayoutParams layoutParams = appBarLayout != null ? appBarLayout.getLayoutParams() : null;
        kotlin.jvm.internal.o.e(layoutParams, "null cannot be cast to non-null type androidx.coordinatorlayout.widget.CoordinatorLayout.LayoutParams");
        androidx.coordinatorlayout.widget.c cVar = (androidx.coordinatorlayout.widget.c) layoutParams;
        AppBarLayout.Behavior behavior = new AppBarLayout.Behavior();
        behavior.f25925w = new s();
        cVar.b(behavior);
        AppBarLayout appBarLayout2 = u0Var.C;
        if (appBarLayout2 == null) {
            return;
        }
        appBarLayout2.setLayoutParams(cVar);
    }
}
