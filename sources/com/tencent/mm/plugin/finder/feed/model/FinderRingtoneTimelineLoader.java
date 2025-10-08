package com.tencent.mm.plugin.finder.feed.model;

import com.tencent.mm.plugin.finder.feed.model.internal.IResponse;
import kotlin.Metadata;
import wq4.al2;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0016\u0018\u00002\u00020\u0001:\u0002\u0002\u0003\u00a8\u0006\u0004"}, d2 = {"Lcom/tencent/mm/plugin/finder/feed/model/FinderRingtoneTimelineLoader;", "Lcom/tencent/mm/plugin/finder/feed/model/BaseFinderFeedLoader;", "com/tencent/mm/plugin/finder/feed/model/u7", "com/tencent/mm/plugin/finder/feed/model/v7", "plugin-finder_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes2.dex */
public class FinderRingtoneTimelineLoader extends BaseFinderFeedLoader {

    /* renamed from: d */
    public final long f101768d;

    /* renamed from: e */
    public final String f101769e;

    /* renamed from: f */
    public final int f101770f;

    /* renamed from: g */
    public di5.l f101771g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FinderRingtoneTimelineLoader(long j16, String nonceId, int i16, al2 al2Var) {
        super(al2Var);
        kotlin.jvm.internal.o.g(nonceId, "nonceId");
        this.f101768d = j16;
        this.f101769e = nonceId;
        this.f101770f = i16;
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.internal.BaseFeedLoader
    public com.tencent.mm.plugin.finder.feed.model.internal.p0 createDataFetch() {
        return new u7(this);
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.internal.BaseFeedLoader, com.tencent.mm.plugin.finder.feed.model.internal.Dispatcher
    public com.tencent.mm.plugin.finder.feed.model.internal.a0 createDataMerger() {
        return new x7(this);
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.BaseFinderFeedLoader, com.tencent.mm.plugin.finder.feed.model.internal.BaseFeedLoader, com.tencent.mm.plugin.finder.feed.model.internal.n0
    public void onFetchDone(IResponse response) {
        di5.l lVar;
        kotlin.jvm.internal.o.g(response, "response");
        super.onFetchDone(response);
        if (isInitOperation(response) || (lVar = this.f101771g) == null) {
            return;
        }
        lVar.invoke(response);
    }
}
