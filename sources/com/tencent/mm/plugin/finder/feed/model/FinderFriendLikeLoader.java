package com.tencent.mm.plugin.finder.feed.model;

import com.tencent.mm.plugin.finder.feed.model.internal.IResponse;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Metadata;
import wq4.al2;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001:\u0002\u0002\u0003\u00a8\u0006\u0004"}, d2 = {"Lcom/tencent/mm/plugin/finder/feed/model/FinderFriendLikeLoader;", "Lcom/tencent/mm/plugin/finder/feed/model/BaseFinderFeedLoader;", "com/tencent/mm/plugin/finder/feed/model/j2", "com/tencent/mm/plugin/finder/feed/model/k2", "plugin-finder_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes2.dex */
public final class FinderFriendLikeLoader extends BaseFinderFeedLoader {

    /* renamed from: g */
    public static final ConcurrentHashMap f101593g = new ConcurrentHashMap();

    /* renamed from: d */
    public final String f101594d;

    /* renamed from: e */
    public di5.l f101595e;

    /* renamed from: f */
    public di5.l f101596f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FinderFriendLikeLoader(String targetUsername, al2 al2Var) {
        super(al2Var);
        kotlin.jvm.internal.o.g(targetUsername, "targetUsername");
        this.f101594d = targetUsername;
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.internal.BaseFeedLoader
    public com.tencent.mm.plugin.finder.feed.model.internal.p0 createDataFetch() {
        return new j2(this);
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.internal.BaseFeedLoader, com.tencent.mm.plugin.finder.feed.model.internal.Dispatcher
    public com.tencent.mm.plugin.finder.feed.model.internal.a0 createDataMerger() {
        return new m2(this);
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.BaseFinderFeedLoader, com.tencent.mm.plugin.finder.feed.model.internal.BaseFeedLoader, com.tencent.mm.plugin.finder.feed.model.internal.n0
    public void onFetchDone(IResponse response) {
        di5.l lVar;
        kotlin.jvm.internal.o.g(response, "response");
        super.onFetchDone(response);
        if (isInitOperation(response)) {
            return;
        }
        di5.l lVar2 = this.f101596f;
        if (lVar2 != null) {
            lVar2.invoke(response);
        }
        response.getHasMore();
        if (response.getHasMore() || (lVar = this.f101595e) == null) {
            return;
        }
        lVar.invoke(response);
    }
}
