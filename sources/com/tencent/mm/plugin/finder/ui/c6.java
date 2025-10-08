package com.tencent.mm.plugin.finder.ui;

import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

/* loaded from: classes13.dex */
public final class c6 extends androidx.recyclerview.widget.e2 {

    /* renamed from: a */
    public final /* synthetic */ i6 f121303a;

    /* renamed from: b */
    public final /* synthetic */ RecyclerView f121304b;

    /* renamed from: c */
    public final /* synthetic */ LinearLayoutManager f121305c;

    public c6(i6 i6Var, RecyclerView recyclerView, LinearLayoutManager linearLayoutManager) {
        this.f121303a = i6Var;
        this.f121304b = recyclerView;
        this.f121305c = linearLayoutManager;
    }

    @Override // androidx.recyclerview.widget.e2
    public void g(int i16, int i17) {
        LinearLayoutManager linearLayoutManager = this.f121305c;
        i6 i6Var = this.f121303a;
        b6 b6Var = new b6(i6Var, linearLayoutManager);
        i6Var.f121672o = b6Var;
        RecyclerView recyclerView = i6Var.f121668k;
        if (recyclerView == null) {
            kotlin.jvm.internal.o.o("recyclerView");
            throw null;
        }
        androidx.recyclerview.widget.k2 itemAnimator = this.f121304b.getItemAnimator();
        recyclerView.postDelayed(b6Var, itemAnimator != null ? itemAnimator.n() : 20L);
    }
}
