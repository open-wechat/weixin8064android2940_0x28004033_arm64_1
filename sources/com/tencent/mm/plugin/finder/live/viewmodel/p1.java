package com.tencent.mm.plugin.finder.live.viewmodel;

import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

/* loaded from: classes7.dex */
public final class p1 extends androidx.recyclerview.widget.m2 {

    /* renamed from: d */
    public final /* synthetic */ s1 f110869d;

    public p1(s1 s1Var) {
        this.f110869d = s1Var;
    }

    @Override // androidx.recyclerview.widget.m2
    public void e(Rect outRect, View view, RecyclerView parent, androidx.recyclerview.widget.e3 state) {
        kotlin.jvm.internal.o.g(outRect, "outRect");
        kotlin.jvm.internal.o.g(view, "view");
        kotlin.jvm.internal.o.g(parent, "parent");
        kotlin.jvm.internal.o.g(state, "state");
        int iT0 = parent.t0(view);
        s1 s1Var = this.f110869d;
        if (iT0 < 4) {
            outRect.top = s1Var.f110922e;
        } else {
            outRect.top = s1Var.f110923f;
        }
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        kotlin.jvm.internal.o.e(layoutParams, "null cannot be cast to non-null type androidx.recyclerview.widget.GridLayoutManager.LayoutParams");
        float f16 = s1Var.f110924g;
        int i16 = ((GridLayoutManager.LayoutParams) layoutParams).f7541h;
        float f17 = 4;
        outRect.left = (int) ((i16 * f16) / f17);
        outRect.right = (int) ((f16 * (3.0f - i16)) / f17);
    }
}
