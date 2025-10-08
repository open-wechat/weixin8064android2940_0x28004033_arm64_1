package com.tencent.mm.plugin.finder.ui;

import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

/* loaded from: classes13.dex */
public final class d6 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ i6 f121374d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ RecyclerView f121375e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ LinearLayoutManager f121376f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.f0 f121377g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.f0 f121378h;

    public d6(i6 i6Var, RecyclerView recyclerView, LinearLayoutManager linearLayoutManager, kotlin.jvm.internal.f0 f0Var, kotlin.jvm.internal.f0 f0Var2) {
        this.f121374d = i6Var;
        this.f121375e = recyclerView;
        this.f121376f = linearLayoutManager;
        this.f121377g = f0Var;
        this.f121378h = f0Var2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        i6 i6Var = this.f121374d;
        i6Var.o(this.f121375e, this.f121376f, i6Var.f121671n, true);
        i6 i6Var2 = this.f121374d;
        i6.n(i6Var2, this.f121375e, this.f121376f, this.f121377g.f292775d, this.f121378h.f292775d, i6Var2.f121671n);
        i6Var.f121671n = 0;
        i6Var.f121672o = null;
    }
}
