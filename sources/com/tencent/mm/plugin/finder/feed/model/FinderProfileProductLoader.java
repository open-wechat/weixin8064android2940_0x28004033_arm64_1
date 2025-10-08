package com.tencent.mm.plugin.finder.feed.model;

import androidx.fragment.app.Fragment;
import com.tencent.mm.plugin.finder.feed.model.internal.IResponse;
import kotlin.Metadata;
import wq4.al2;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001:\u0002\u0002\u0003\u00a8\u0006\u0004"}, d2 = {"Lcom/tencent/mm/plugin/finder/feed/model/FinderProfileProductLoader;", "Lcom/tencent/mm/plugin/finder/feed/model/BaseFinderProfileFeedLoader;", "com/tencent/mm/plugin/finder/feed/model/u6", "com/tencent/mm/plugin/finder/feed/model/v6", "plugin-finder_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes2.dex */
public final class FinderProfileProductLoader extends BaseFinderProfileFeedLoader {

    /* renamed from: d */
    public final String f101726d;

    /* renamed from: e */
    public final Fragment f101727e;

    /* renamed from: f */
    public di5.a f101728f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FinderProfileProductLoader(String finderUsername, al2 al2Var, Fragment fragment) {
        super(al2Var);
        kotlin.jvm.internal.o.g(finderUsername, "finderUsername");
        kotlin.jvm.internal.o.g(fragment, "fragment");
        this.f101726d = finderUsername;
        this.f101727e = fragment;
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.internal.BaseFeedLoader
    public com.tencent.mm.plugin.finder.feed.model.internal.p0 createDataFetch() {
        return new u6(this);
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.BaseFinderProfileFeedLoader, com.tencent.mm.plugin.finder.feed.model.BaseFinderFeedLoader, com.tencent.mm.plugin.finder.feed.model.internal.BaseFeedLoader, com.tencent.mm.plugin.finder.feed.model.internal.n0
    public void onFetchDone(IResponse response) {
        di5.a aVar;
        kotlin.jvm.internal.o.g(response, "response");
        super.onFetchDone(response);
        if (isInitOperation(response) || response.getHasMore() || (aVar = this.f101728f) == null) {
            return;
        }
        aVar.invoke();
    }
}
