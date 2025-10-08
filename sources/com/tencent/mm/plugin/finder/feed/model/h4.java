package com.tencent.mm.plugin.finder.feed.model;

/* loaded from: classes2.dex */
public final class h4 extends com.tencent.mm.plugin.finder.feed.model.internal.p0 {

    /* renamed from: d */
    public final to2.s f102046d;

    public h4(FinderLiveRelatedFeedColumnLoader finderLiveRelatedFeedColumnLoader, to2.s sVar) {
        this.f102046d = sVar;
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.internal.p0
    public void fetch(Object obj, com.tencent.mm.plugin.finder.feed.model.internal.n0 callback, boolean z16) {
        kotlin.jvm.internal.o.g(callback, "callback");
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.internal.p0
    public void fetchInit(com.tencent.mm.plugin.finder.feed.model.internal.n0 callback) {
        kotlin.jvm.internal.o.g(callback, "callback");
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.internal.p0
    public void fetchLoadMore(com.tencent.mm.plugin.finder.feed.model.internal.n0 callback, boolean z16) {
        kotlin.jvm.internal.o.g(callback, "callback");
        boolean z17 = false;
        to2.s sVar = this.f102046d;
        if (sVar != null && sVar.D3()) {
            z17 = true;
        }
        if (z17) {
            return;
        }
        ah0.v.T(0L, new g4(callback));
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.internal.p0
    public void fetchRefresh(com.tencent.mm.plugin.finder.feed.model.internal.n0 callback) {
        kotlin.jvm.internal.o.g(callback, "callback");
    }
}
