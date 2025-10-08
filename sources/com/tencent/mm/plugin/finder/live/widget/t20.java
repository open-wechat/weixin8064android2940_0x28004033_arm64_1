package com.tencent.mm.plugin.finder.live.widget;

import android.view.View;
import android.view.ViewGroup;

/* loaded from: classes3.dex */
public final class t20 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ x20 f113184d;

    public t20(x20 x20Var) {
        this.f113184d = x20Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        x20 x20Var = this.f113184d;
        if (x20Var.f113594c.v0()) {
            View view = x20Var.f113598g;
            if (view == null) {
                kotlin.jvm.internal.o.o("rootView");
                throw null;
            }
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            kotlin.jvm.internal.o.e(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
            ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin = com.tencent.mm.ui.nk.c(x20Var.f113592a.getContext());
            return;
        }
        View view2 = x20Var.f113598g;
        if (view2 == null) {
            kotlin.jvm.internal.o.o("rootView");
            throw null;
        }
        ViewGroup.LayoutParams layoutParams2 = view2.getLayoutParams();
        kotlin.jvm.internal.o.e(layoutParams2, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
        ((ViewGroup.MarginLayoutParams) layoutParams2).bottomMargin = com.tencent.mm.ui.nk.c(x20Var.f113592a.getContext());
    }
}
