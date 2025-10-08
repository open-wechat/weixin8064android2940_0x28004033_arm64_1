package com.tencent.mm.plugin.finder.live.widget;

import android.view.View;
import android.view.ViewGroup;

/* loaded from: classes3.dex */
public final class q5 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ u5 f112892d;

    /* renamed from: e */
    public final /* synthetic */ View f112893e;

    public q5(u5 u5Var, View view) {
        this.f112892d = u5Var;
        this.f112893e = view;
    }

    @Override // java.lang.Runnable
    public final void run() {
        u5 u5Var = this.f112892d;
        int iC = com.tencent.mm.ui.nk.c(u5Var.f111497e);
        com.tencent.mm.sdk.platformtools.m2.j(u5Var.K, "navigationBarHeight:" + iC, null);
        ViewGroup.LayoutParams layoutParams = this.f112893e.getLayoutParams();
        kotlin.jvm.internal.o.e(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
        ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin += iC;
    }
}
