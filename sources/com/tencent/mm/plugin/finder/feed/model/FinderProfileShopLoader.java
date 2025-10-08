package com.tencent.mm.plugin.finder.feed.model;

import com.tencent.mm.plugin.finder.feed.model.internal.IResponse;
import kotlin.Metadata;
import wq4.al2;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001:\u0002\u0002\u0003\u00a8\u0006\u0004"}, d2 = {"Lcom/tencent/mm/plugin/finder/feed/model/FinderProfileShopLoader;", "Lcom/tencent/mm/plugin/finder/feed/model/BaseFinderProfileFeedLoader;", "com/tencent/mm/plugin/finder/feed/model/a7", "com/tencent/mm/plugin/finder/feed/model/b7", "plugin-finder_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes2.dex */
public final class FinderProfileShopLoader extends BaseFinderProfileFeedLoader {

    /* renamed from: d */
    public final long f101737d;

    /* renamed from: e */
    public final int f101738e;

    /* renamed from: f */
    public final String f101739f;

    /* renamed from: g */
    public final String f101740g;

    /* renamed from: h */
    public di5.a f101741h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FinderProfileShopLoader(long j16, int i16, String finderUsername, String ecSource, al2 al2Var) {
        super(al2Var);
        kotlin.jvm.internal.o.g(finderUsername, "finderUsername");
        kotlin.jvm.internal.o.g(ecSource, "ecSource");
        this.f101737d = j16;
        this.f101738e = i16;
        this.f101739f = finderUsername;
        this.f101740g = ecSource;
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.internal.BaseFeedLoader
    public com.tencent.mm.plugin.finder.feed.model.internal.p0 createDataFetch() {
        return new a7(this);
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.BaseFinderProfileFeedLoader, com.tencent.mm.plugin.finder.feed.model.BaseFinderFeedLoader, com.tencent.mm.plugin.finder.feed.model.internal.BaseFeedLoader, com.tencent.mm.plugin.finder.feed.model.internal.n0
    public void onFetchDone(IResponse response) {
        di5.a aVar;
        kotlin.jvm.internal.o.g(response, "response");
        super.onFetchDone(response);
        if (isInitOperation(response) || response.getHasMore() || (aVar = this.f101741h) == null) {
            return;
        }
        aVar.invoke();
    }
}
