package com.tencent.mm.plugin.finder.live.viewmodel;

/* loaded from: classes7.dex */
public final class w1 implements k75.c {

    /* renamed from: a */
    public final /* synthetic */ e2 f111010a;

    public w1(e2 e2Var) {
        this.f111010a = e2Var;
    }

    @Override // k75.c
    public void a(boolean z16) {
    }

    @Override // k75.c
    public boolean onLoadMore() {
        StringBuilder sb6 = new StringBuilder("loadMoreSearchData query:");
        e2 e2Var = this.f111010a;
        sb6.append(e2Var.f110613r);
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderGameLiveSearchUIC", sb6.toString(), null);
        String str = e2Var.f110613r;
        if (e2Var.f110615t) {
            e2Var.f110612q = new g32.c5(str, e2Var.f110614s, 0, null, 12, null);
            rg0.j1.d().g(e2Var.f110612q);
            rg0.j1.d().a(4140, e2Var);
        }
        return e2Var.f110615t;
    }
}
