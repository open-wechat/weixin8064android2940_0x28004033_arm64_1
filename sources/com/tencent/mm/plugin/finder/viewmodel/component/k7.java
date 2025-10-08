package com.tencent.mm.plugin.finder.viewmodel.component;

/* loaded from: classes9.dex */
public final class k7 implements k75.c {

    /* renamed from: a */
    public final /* synthetic */ t7 f126880a;

    public k7(t7 t7Var) {
        this.f126880a = t7Var;
    }

    @Override // k75.c
    public void a(boolean z16) {
    }

    @Override // k75.c
    public boolean onLoadMore() {
        t7 t7Var = this.f126880a;
        com.tencent.mm.sdk.platformtools.m2.j(t7Var.f127879p, "requestLoadMore CgiFinderGetTopicFeed", null);
        kotlinx.coroutines.l.d(t7Var.f127878o, null, null, new r7(t7Var, null), 3, null);
        return true;
    }
}
