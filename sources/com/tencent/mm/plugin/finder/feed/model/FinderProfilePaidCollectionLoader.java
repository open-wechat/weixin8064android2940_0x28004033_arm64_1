package com.tencent.mm.plugin.finder.feed.model;

import com.tencent.mm.plugin.finder.feed.model.internal.IResponse;
import java.util.List;
import kotlin.Metadata;
import wq4.al2;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001:\u0002\u0002\u0003\u00a8\u0006\u0004"}, d2 = {"Lcom/tencent/mm/plugin/finder/feed/model/FinderProfilePaidCollectionLoader;", "Lcom/tencent/mm/plugin/finder/feed/model/BaseFinderProfileFeedLoader;", "com/tencent/mm/plugin/finder/feed/model/s6", "com/tencent/mm/plugin/finder/feed/model/t6", "plugin-finder_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes2.dex */
public final class FinderProfilePaidCollectionLoader extends BaseFinderProfileFeedLoader {

    /* renamed from: d */
    public final String f101722d;

    /* renamed from: e */
    public di5.a f101723e;

    /* renamed from: f */
    public List f101724f;

    /* renamed from: g */
    public com.tencent.mm.protobuf.g f101725g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FinderProfilePaidCollectionLoader(String finderUsername, al2 al2Var) {
        super(al2Var);
        kotlin.jvm.internal.o.g(finderUsername, "finderUsername");
        this.f101722d = finderUsername;
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.internal.BaseFeedLoader
    public com.tencent.mm.plugin.finder.feed.model.internal.p0 createDataFetch() {
        return new s6(this);
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.BaseFinderProfileFeedLoader, com.tencent.mm.plugin.finder.feed.model.BaseFinderFeedLoader, com.tencent.mm.plugin.finder.feed.model.internal.BaseFeedLoader, com.tencent.mm.plugin.finder.feed.model.internal.n0
    public void onFetchDone(IResponse response) {
        di5.a aVar;
        kotlin.jvm.internal.o.g(response, "response");
        super.onFetchDone(response);
        if (isInitOperation(response) || response.getHasMore() || (aVar = this.f101723e) == null) {
            return;
        }
        aVar.invoke();
    }
}
