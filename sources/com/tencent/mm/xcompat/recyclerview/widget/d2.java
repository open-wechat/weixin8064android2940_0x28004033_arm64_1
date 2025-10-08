package com.tencent.mm.xcompat.recyclerview.widget;

import android.view.View;

/* loaded from: classes14.dex */
public abstract class d2 extends i1 {

    /* renamed from: a, reason: collision with root package name */
    public RecyclerView f201113a;

    /* renamed from: b, reason: collision with root package name */
    public final k1 f201114b = new c2(this);

    public abstract int[] a(g1 g1Var, View view);

    public abstract View b(g1 g1Var);

    public void c() {
        g1 layoutManager;
        View viewB;
        RecyclerView recyclerView = this.f201113a;
        if (recyclerView == null || (layoutManager = recyclerView.getLayoutManager()) == null || (viewB = b(layoutManager)) == null) {
            return;
        }
        int[] iArrA = a(layoutManager, viewB);
        int i16 = iArrA[0];
        if (i16 == 0 && iArrA[1] == 0) {
            return;
        }
        this.f201113a.d0(i16, iArrA[1], null, Integer.MIN_VALUE, false);
    }
}
