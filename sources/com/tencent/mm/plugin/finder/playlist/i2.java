package com.tencent.mm.plugin.finder.playlist;

/* loaded from: classes14.dex */
public final class i2 implements k75.c {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ q2 f115423a;

    public i2(q2 q2Var) {
        this.f115423a = q2Var;
    }

    @Override // k75.c
    public void a(boolean z16) {
    }

    @Override // k75.c
    public boolean onLoadMore() {
        q2 q2Var = this.f115423a;
        q2Var.getClass();
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderPlayListPresenter", "requestLoadMore CgiFinderGetTopicFeed", null);
        kotlinx.coroutines.l.d(q2Var.f115502e, null, null, new p2(q2Var, null), 3, null);
        return true;
    }
}
