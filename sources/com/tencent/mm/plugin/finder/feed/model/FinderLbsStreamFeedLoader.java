package com.tencent.mm.plugin.finder.feed.model;

import com.tencent.mm.plugin.finder.feed.model.internal.IResponse;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Metadata;
import wq4.al2;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001:\u0003\u0002\u0003\u0004\u00a8\u0006\u0005"}, d2 = {"Lcom/tencent/mm/plugin/finder/feed/model/FinderLbsStreamFeedLoader;", "Lcom/tencent/mm/plugin/finder/feed/model/BaseFinderFeedLoader;", "com/tencent/mm/plugin/finder/feed/model/i3", "com/tencent/mm/plugin/finder/feed/model/j3", "com/tencent/mm/plugin/finder/feed/model/m3", "plugin-finder_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes2.dex */
public final class FinderLbsStreamFeedLoader extends BaseFinderFeedLoader {

    /* renamed from: g */
    public static final ConcurrentHashMap f101610g = new ConcurrentHashMap();

    /* renamed from: d */
    public final String f101611d;

    /* renamed from: e */
    public di5.l f101612e;

    /* renamed from: f */
    public int f101613f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FinderLbsStreamFeedLoader(String finderUserName, al2 contextObj) {
        super(contextObj);
        kotlin.jvm.internal.o.g(finderUserName, "finderUserName");
        kotlin.jvm.internal.o.g(contextObj, "contextObj");
        this.f101611d = finderUserName;
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.internal.BaseFeedLoader
    public com.tencent.mm.plugin.finder.feed.model.internal.p0 createDataFetch() {
        return new m3(this);
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.internal.BaseFeedLoader, com.tencent.mm.plugin.finder.feed.model.internal.Dispatcher
    public com.tencent.mm.plugin.finder.feed.model.internal.a0 createDataMerger() {
        return new o3(this);
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.BaseFinderFeedLoader, com.tencent.mm.plugin.finder.feed.model.internal.BaseFeedLoader, com.tencent.mm.plugin.finder.feed.model.internal.n0
    public void onFetchDone(IResponse response) {
        di5.l lVar;
        kotlin.jvm.internal.o.g(response, "response");
        super.onFetchDone(response);
        if (response.getPullType() == 0 && (response instanceof j3)) {
            this.f101613f = ((j3) response).f102223a;
        }
        if (isInitOperation(response)) {
            return;
        }
        response.getHasMore();
        if (response.getHasMore() || (lVar = this.f101612e) == null) {
            return;
        }
        lVar.invoke(response);
    }
}
