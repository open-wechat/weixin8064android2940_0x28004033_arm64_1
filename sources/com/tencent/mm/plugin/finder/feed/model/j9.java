package com.tencent.mm.plugin.finder.feed.model;

import com.tencent.mm.plugin.finder.feed.model.internal.IResponse;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes2.dex */
public final class j9 extends com.tencent.mm.plugin.finder.feed.model.internal.h {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ FinderTopicFeedLoader f102231a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j9(FinderTopicFeedLoader finderTopicFeedLoader) {
        super(finderTopicFeedLoader, false, 1, null);
        this.f102231a = finderTopicFeedLoader;
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.internal.h, com.tencent.mm.plugin.finder.feed.model.internal.a0
    public int findMergeIndex(ArrayList srcList, List newList, int i16, Object obj) {
        kotlin.jvm.internal.o.g(srcList, "srcList");
        kotlin.jvm.internal.o.g(newList, "newList");
        if (this.f102231a.f101797d == 4 && newList.size() == 1 && (newList.get(0) instanceof BaseFinderFeed)) {
            Object obj2 = newList.get(0);
            kotlin.jvm.internal.o.e(obj2, "null cannot be cast to non-null type com.tencent.mm.plugin.finder.model.BaseFinderFeed");
            if (((BaseFinderFeed) obj2).getFeedObject().getFeedObject().getId() == 0) {
                return 1;
            }
        }
        return super.findMergeIndex(srcList, newList, i16, obj);
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.internal.h, com.tencent.mm.plugin.finder.feed.model.internal.a0
    public void mergeLoadMore(IResponse response, di5.l lVar) {
        kotlin.jvm.internal.o.g(response, "response");
        s65.q3 q3Var = new s65.q3(1);
        List incrementList = response.getIncrementList();
        q3Var.f352594g = incrementList != null ? incrementList.isEmpty() : true;
        q3Var.f352593f = response.getHasMore();
        q3Var.f352592e = response;
        com.tencent.mm.plugin.finder.feed.model.internal.b1 b1Var = new com.tencent.mm.plugin.finder.feed.model.internal.b1(response.getHasMore() ? 1 : 5, response.getIncrementList(), false, null, 12, null);
        com.tencent.mm.sdk.platformtools.m2.j(this.f102231a.getB(), "mergeLoadMore hasMore: " + response.getHasMore(), null);
        ah0.v.V(new h9(this, b1Var, q3Var, this.f102231a, lVar, response));
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.internal.h, com.tencent.mm.plugin.finder.feed.model.internal.a0
    public void mergeRefresh(IResponse response, di5.l lVar) {
        kotlin.jvm.internal.o.g(response, "response");
        s65.q3 q3Var = new s65.q3(response.getPullType() == 1 ? 3 : 4);
        com.tencent.mm.plugin.finder.feed.model.internal.b1 b1Var = new com.tencent.mm.plugin.finder.feed.model.internal.b1(response.getPullType() == 1 ? 3 : 4, response.getIncrementList(), false, null, 12, null);
        q3Var.f352593f = response.getHasMore();
        q3Var.f352592e = response;
        com.tencent.mm.sdk.platformtools.m2.j(this.f102231a.getB(), "mergeRefresh hasMore: " + response.getHasMore() + ", pullType = " + response.getPullType(), null);
        ah0.v.V(new i9(this, b1Var, q3Var, this.f102231a, lVar, response));
    }
}
