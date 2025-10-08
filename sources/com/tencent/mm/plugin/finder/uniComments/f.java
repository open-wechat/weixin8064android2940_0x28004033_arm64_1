package com.tencent.mm.plugin.finder.uniComments;

import androidx.recyclerview.widget.RecyclerView;

/* loaded from: classes2.dex */
public final class f implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ o0 f122461d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ RecyclerView f122462e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f122463f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f122464g;

    public f(o0 o0Var, RecyclerView recyclerView, int i16, int i17) {
        this.f122461d = o0Var;
        this.f122462e = recyclerView;
        this.f122463f = i16;
        this.f122464g = i17;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f122461d.getClass();
        RecyclerView recyclerView = this.f122462e;
        kotlin.jvm.internal.o.g(recyclerView, "<this>");
        m0 m0Var = new m0(this.f122464g, 0, recyclerView.getContext());
        m0Var.f7684a = this.f122463f;
        RecyclerView.LayoutManager layoutManager = recyclerView.getLayoutManager();
        if (layoutManager != null) {
            layoutManager.startSmoothScroll(m0Var);
        }
    }
}
