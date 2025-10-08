package com.tencent.mm.plugin.appbrand.page;

import android.view.ViewGroup;

/* loaded from: classes6.dex */
public final class t8 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ a9 f82013d;

    public t8(a9 a9Var) {
        this.f82013d = a9Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        a9 a9Var = this.f82013d;
        ViewGroup.LayoutParams layoutParams = a9Var.f81352e.f302041m.getLayoutParams();
        kotlin.jvm.internal.o.e(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
        ((ViewGroup.MarginLayoutParams) layoutParams).topMargin = 0;
        ViewGroup.LayoutParams layoutParams2 = a9Var.getLayoutParams();
        kotlin.jvm.internal.o.e(layoutParams2, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
        ((ViewGroup.MarginLayoutParams) layoutParams2).topMargin = -r8.c(a9.f81345f);
        a9Var.requestLayout();
    }
}
