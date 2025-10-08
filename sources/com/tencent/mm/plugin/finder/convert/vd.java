package com.tencent.mm.plugin.finder.convert;

import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;

/* loaded from: classes2.dex */
public final class vd implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ c75.s0 f99079d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ View f99080e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ View f99081f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ ee f99082g;

    public vd(c75.s0 s0Var, View view, View view2, ee eeVar) {
        this.f99079d = s0Var;
        this.f99080e = view;
        this.f99081f = view2;
        this.f99082g = eeVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int[] iArr = new int[2];
        int[] iArr2 = new int[2];
        c75.s0 s0Var = this.f99079d;
        s0Var.itemView.getLocationInWindow(iArr);
        View view = this.f99080e;
        view.getLocationInWindow(iArr2);
        iArr2[0] = iArr2[0] - iArr[0];
        iArr2[1] = iArr2[1] - iArr[1];
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        kotlin.jvm.internal.o.e(layoutParams, "null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
        View view2 = this.f99081f;
        ViewGroup.LayoutParams layoutParams2 = view2.getLayoutParams();
        kotlin.jvm.internal.o.e(layoutParams2, "null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
        ((FrameLayout.LayoutParams) layoutParams2).topMargin = ((FrameLayout.LayoutParams) layoutParams).topMargin + (view.getHeight() / 2);
        view2.requestLayout();
        this.f99082g.s(s0Var);
    }
}
