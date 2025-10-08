package com.tencent.mm.plugin.finder.feed.model;

import com.tencent.mm.plugin.finder.feed.model.internal.IResponse;
import kotlin.Metadata;
import wq4.al2;
import wq4.hm2;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001:\u0002\u0002\u0003\u00a8\u0006\u0004"}, d2 = {"Lcom/tencent/mm/plugin/finder/feed/model/FinderRelatedLoader;", "Lcom/tencent/mm/plugin/finder/feed/model/BaseFinderFeedLoader;", "com/tencent/mm/plugin/finder/feed/model/o7", "com/tencent/mm/plugin/finder/feed/model/p7", "plugin-finder_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes2.dex */
public final class FinderRelatedLoader extends BaseFinderFeedLoader {

    /* renamed from: d */
    public final int f101763d;

    /* renamed from: e */
    public final float f101764e;

    /* renamed from: f */
    public final float f101765f;

    /* renamed from: g */
    public final hm2 f101766g;

    /* renamed from: h */
    public di5.l f101767h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FinderRelatedLoader(int i16, int i17, float f16, float f17, hm2 sectionInfo, al2 al2Var) {
        super(al2Var);
        kotlin.jvm.internal.o.g(sectionInfo, "sectionInfo");
        this.f101763d = i16;
        this.f101764e = f16;
        this.f101765f = f17;
        this.f101766g = sectionInfo;
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.internal.BaseFeedLoader
    public com.tencent.mm.plugin.finder.feed.model.internal.p0 createDataFetch() {
        return new p7(this);
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.BaseFinderFeedLoader, com.tencent.mm.plugin.finder.feed.model.internal.BaseFeedLoader, com.tencent.mm.plugin.finder.feed.model.internal.n0
    public void onFetchDone(IResponse response) {
        di5.l lVar;
        kotlin.jvm.internal.o.g(response, "response");
        super.onFetchDone(response);
        if (isInitOperation(response) || response.getHasMore() || (lVar = this.f101767h) == null) {
            return;
        }
        lVar.invoke(response);
    }
}
