package com.tencent.mm.plugin.finder.ui;

/* loaded from: classes2.dex */
public final class gh implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderShareFeedRelUI f121617d;

    public gh(FinderShareFeedRelUI finderShareFeedRelUI) {
        this.f121617d = finderShareFeedRelUI;
    }

    @Override // java.lang.Runnable
    public final void run() {
        bv4.m mVarC = bv4.n0.c(pp2.qa.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        pp2.qa qaVar = (pp2.qa) mVarC;
        FinderShareFeedRelUI finderShareFeedRelUI = this.f121617d;
        com.tencent.mm.plugin.finder.feed.v8 v8Var = finderShareFeedRelUI.B;
        if (v8Var != null) {
            pp2.qa.K3(qaVar, v8Var.getRecyclerView(), yc2.u1.f434587g, String.valueOf(finderShareFeedRelUI.getA()), yc2.w.f434643e, 0, 0L, 0, 112, null);
        } else {
            kotlin.jvm.internal.o.o("viewCallback");
            throw null;
        }
    }
}
