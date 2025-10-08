package com.tencent.mm.plugin.finder.feed.model;

import java.util.List;

/* loaded from: classes2.dex */
public final class m3 extends com.tencent.mm.plugin.finder.feed.model.internal.p0 {

    /* renamed from: d, reason: collision with root package name */
    public final h32.j0 f102301d;

    /* renamed from: e, reason: collision with root package name */
    public final pj0.t f102302e = new pj0.t("LbsStreamListData");

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ FinderLbsStreamFeedLoader f102303f;

    public m3(FinderLbsStreamFeedLoader finderLbsStreamFeedLoader) {
        this.f102303f = finderLbsStreamFeedLoader;
        this.f102301d = new h32.j0(2, finderLbsStreamFeedLoader.getContextObj(), null);
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.internal.p0
    public void alive() {
        super.alive();
        this.f102302e.e();
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.internal.p0
    public void dead() {
        super.dead();
        h32.j0 j0Var = this.f102301d;
        j0Var.f258788m.dead();
        kotlinx.coroutines.y0.d(j0Var.f258789n, getTAG() + ":onDead", null, 2, null);
        this.f102302e.f();
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.internal.p0
    public void fetch(Object obj, com.tencent.mm.plugin.finder.feed.model.internal.n0 callback, boolean z16) {
        kotlin.jvm.internal.o.g(callback, "callback");
        if (obj instanceof i3) {
            this.f102302e.b(new pj0.r(new l3(this, obj, callback), null, 2, null));
        }
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.internal.p0
    public void fetchInit(com.tencent.mm.plugin.finder.feed.model.internal.n0 callback) {
        List list;
        kotlin.jvm.internal.o.g(callback, "callback");
        FinderLbsStreamFeedLoader finderLbsStreamFeedLoader = this.f102303f;
        s9 cache = finderLbsStreamFeedLoader.getCache();
        if (cache == null || (list = cache.f102466a) == null) {
            list = ph5.p0.f327427d;
        }
        com.tencent.mm.sdk.platformtools.m2.j(getTAG(), "[fetchInit] ret=" + list, null);
        j3 j3Var = new j3(0, 0, "", list.size());
        j3Var.setIncrementList(list);
        s9 cache2 = finderLbsStreamFeedLoader.getCache();
        j3Var.setLastBuffer(cache2 != null ? cache2.f102467b : null);
        j3Var.setPullType(1000);
        callback.onFetchDone(j3Var);
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.internal.p0
    public void fetchLoadMore(com.tencent.mm.plugin.finder.feed.model.internal.n0 callback, boolean z16) {
        kotlin.jvm.internal.o.g(callback, "callback");
        FinderLbsStreamFeedLoader finderLbsStreamFeedLoader = this.f102303f;
        com.tencent.mm.plugin.finder.feed.model.internal.p0.fetch$default(this, new i3(finderLbsStreamFeedLoader.f101611d, finderLbsStreamFeedLoader.getLastBuffer(), 2), callback, false, 4, null);
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.internal.p0
    public void fetchRefresh(com.tencent.mm.plugin.finder.feed.model.internal.n0 callback) {
        kotlin.jvm.internal.o.g(callback, "callback");
        FinderLbsStreamFeedLoader finderLbsStreamFeedLoader = this.f102303f;
        com.tencent.mm.plugin.finder.feed.model.internal.p0.fetch$default(this, new i3(finderLbsStreamFeedLoader.f101611d, finderLbsStreamFeedLoader.getLastBuffer(), 0), callback, false, 4, null);
    }
}
