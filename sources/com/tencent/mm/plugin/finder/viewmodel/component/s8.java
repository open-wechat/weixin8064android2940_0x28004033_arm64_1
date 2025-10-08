package com.tencent.mm.plugin.finder.viewmodel.component;

/* loaded from: classes9.dex */
public final class s8 implements k75.c {

    /* renamed from: a */
    public final /* synthetic */ b9 f127742a;

    public s8(b9 b9Var) {
        this.f127742a = b9Var;
    }

    @Override // k75.c
    public void a(boolean z16) {
    }

    @Override // k75.c
    public boolean onLoadMore() {
        b9 b9Var = this.f127742a;
        b9Var.getClass();
        com.tencent.mm.sdk.platformtools.m2.j(d05.o.TAG, "requestLoadMore CgiFinderGetTopicFeed", null);
        kotlinx.coroutines.l.d(b9Var.f125846o, null, null, new z8(b9Var, null), 3, null);
        return true;
    }
}
