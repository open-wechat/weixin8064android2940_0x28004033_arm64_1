package com.tencent.mm.plugin.finder.nearby.newlivesquare.adapter.main.viewconvert;

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* loaded from: classes9.dex */
public final class b1 extends androidx.recyclerview.widget.m2 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ l1 f114661d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f114662e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ ug2.o f114663f;

    public b1(l1 l1Var, boolean z16, ug2.o oVar) {
        this.f114661d = l1Var;
        this.f114662e = z16;
        this.f114663f = oVar;
    }

    @Override // androidx.recyclerview.widget.m2
    public void e(Rect outRect, View view, RecyclerView parent, androidx.recyclerview.widget.e3 state) {
        kotlin.jvm.internal.o.g(outRect, "outRect");
        kotlin.jvm.internal.o.g(view, "view");
        kotlin.jvm.internal.o.g(parent, "parent");
        kotlin.jvm.internal.o.g(state, "state");
        int iT0 = parent.t0(view);
        l1 l1Var = this.f114661d;
        if (iT0 == 0) {
            outRect.left = is4.a.b(l1Var.f114852e, 12);
        } else {
            outRect.left = is4.a.b(l1Var.f114852e, this.f114662e ? 9 : 10);
        }
        if (iT0 == this.f114663f.f372868e.size() - 1) {
            outRect.right = is4.a.b(l1Var.f114852e, 12);
        }
    }
}
