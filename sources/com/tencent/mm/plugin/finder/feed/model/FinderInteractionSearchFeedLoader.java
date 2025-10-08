package com.tencent.mm.plugin.finder.feed.model;

import com.tencent.mm.plugin.finder.feed.model.internal.IResponse;
import java.util.ArrayList;
import java.util.LinkedList;
import kotlin.Metadata;
import wq4.al2;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001:\u0002\u0002\u0003\u00a8\u0006\u0004"}, d2 = {"Lcom/tencent/mm/plugin/finder/feed/model/FinderInteractionSearchFeedLoader;", "Lcom/tencent/mm/plugin/finder/feed/model/BaseFinderFeedLoader;", "com/tencent/mm/plugin/finder/feed/model/v2", "com/tencent/mm/plugin/finder/feed/model/w2", "plugin-finder_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes2.dex */
public final class FinderInteractionSearchFeedLoader extends BaseFinderFeedLoader {

    /* renamed from: d, reason: collision with root package name */
    public final boolean f101602d;

    /* renamed from: e, reason: collision with root package name */
    public final String f101603e;

    /* renamed from: f, reason: collision with root package name */
    public final String f101604f;

    /* renamed from: g, reason: collision with root package name */
    public final LinkedList f101605g;

    /* renamed from: h, reason: collision with root package name */
    public final int f101606h;

    /* renamed from: i, reason: collision with root package name */
    public di5.l f101607i;

    /* renamed from: m, reason: collision with root package name */
    public boolean f101608m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FinderInteractionSearchFeedLoader(al2 al2Var, boolean z16, String query, String requestId, LinkedList tags, int i16) {
        super(al2Var);
        kotlin.jvm.internal.o.g(query, "query");
        kotlin.jvm.internal.o.g(requestId, "requestId");
        kotlin.jvm.internal.o.g(tags, "tags");
        this.f101602d = z16;
        this.f101603e = query;
        this.f101604f = requestId;
        this.f101605g = tags;
        this.f101606h = i16;
        w2[] w2VarArr = w2.f102547d;
        new ArrayList();
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.internal.BaseFeedLoader
    public com.tencent.mm.plugin.finder.feed.model.internal.p0 createDataFetch() {
        return new v2(this);
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.internal.BaseFeedLoader, com.tencent.mm.plugin.finder.feed.model.internal.Dispatcher
    public com.tencent.mm.plugin.finder.feed.model.internal.a0 createDataMerger() {
        return new y2(this);
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.BaseFinderFeedLoader
    public int getPageName() {
        return 22;
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.BaseFinderFeedLoader, com.tencent.mm.plugin.finder.feed.model.internal.BaseFeedLoader, com.tencent.mm.plugin.finder.feed.model.internal.n0
    public void onFetchDone(IResponse response) {
        kotlin.jvm.internal.o.g(response, "response");
        super.onFetchDone(response);
        if (isInitOperation(response)) {
            return;
        }
        this.f101608m = response.getHasMore();
        di5.l lVar = this.f101607i;
        if (lVar != null) {
            lVar.invoke(response);
        }
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.internal.BaseFeedLoader
    public boolean requestLoadMore(boolean z16) {
        com.tencent.mm.sdk.platformtools.m2.j(getB(), "requestLoadMore hasMore:" + this.f101608m, null);
        if (this.f101602d || this.f101608m) {
            return super.requestLoadMore(z16);
        }
        return false;
    }
}
