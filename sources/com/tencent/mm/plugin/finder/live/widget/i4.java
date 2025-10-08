package com.tencent.mm.plugin.finder.live.widget;

import android.view.View;
import android.view.ViewGroup;

/* loaded from: classes3.dex */
public final class i4 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ r4 f112054d;

    public i4(r4 r4Var) {
        this.f112054d = r4Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        r4 r4Var = this.f112054d;
        if (r4Var.f112990c.v0()) {
            return;
        }
        View view = r4Var.f113002o;
        if (view == null) {
            kotlin.jvm.internal.o.o("rootView");
            throw null;
        }
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        kotlin.jvm.internal.o.e(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
        ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin = com.tencent.mm.ui.nk.c(r4Var.f112988a.getContext());
    }
}
