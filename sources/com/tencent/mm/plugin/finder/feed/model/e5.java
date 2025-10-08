package com.tencent.mm.plugin.finder.feed.model;

import com.tencent.mm.plugin.finder.feed.model.internal.IResponse;

/* loaded from: classes2.dex */
public final class e5 extends com.tencent.mm.plugin.finder.feed.model.internal.h {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ FinderMemberQAFeedLoader f101970a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e5(FinderMemberQAFeedLoader finderMemberQAFeedLoader) {
        super(finderMemberQAFeedLoader, false, 1, null);
        this.f101970a = finderMemberQAFeedLoader;
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.internal.h, com.tencent.mm.plugin.finder.feed.model.internal.a0
    public void mergeRefresh(IResponse response, di5.l lVar) {
        kotlin.jvm.internal.o.g(response, "response");
        if (response.getPullType() != 0) {
            super.mergeRefresh(response, lVar);
        } else {
            ah0.v.V(new d5(this, new com.tencent.mm.plugin.finder.feed.model.internal.b1(7, response.getIncrementList(), false, null, 12, null), new s65.q3(0), lVar, response, this.f101970a));
        }
    }
}
