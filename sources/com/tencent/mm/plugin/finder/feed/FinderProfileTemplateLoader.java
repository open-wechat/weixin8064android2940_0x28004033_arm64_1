package com.tencent.mm.plugin.finder.feed;

import com.tencent.mm.plugin.finder.feed.model.BaseFinderProfileFeedLoader;
import com.tencent.mm.plugin.finder.feed.model.internal.IResponse;
import kotlin.Metadata;
import wq4.al2;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001:\u0004\u0002\u0003\u0004\u0005\u00a8\u0006\u0006"}, d2 = {"Lcom/tencent/mm/plugin/finder/feed/FinderProfileTemplateLoader;", "Lcom/tencent/mm/plugin/finder/feed/model/BaseFinderProfileFeedLoader;", "com/tencent/mm/plugin/finder/feed/jn", "com/tencent/mm/plugin/finder/feed/kn", "com/tencent/mm/plugin/finder/feed/ln", "com/tencent/mm/plugin/finder/feed/mn", "plugin-finder_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes2.dex */
public final class FinderProfileTemplateLoader extends BaseFinderProfileFeedLoader {

    /* renamed from: d, reason: collision with root package name */
    public final String f100299d;

    /* renamed from: e, reason: collision with root package name */
    public ln f100300e;

    /* renamed from: f, reason: collision with root package name */
    public jn f100301f;

    /* renamed from: g, reason: collision with root package name */
    public di5.a f100302g;

    public FinderProfileTemplateLoader(String str, al2 al2Var) {
        super(al2Var);
        this.f100299d = str;
        this.f100300e = ln.f101444d;
        this.f100301f = jn.f101250d;
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.internal.BaseFeedLoader
    public com.tencent.mm.plugin.finder.feed.model.internal.p0 createDataFetch() {
        return new mn(this);
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.BaseFinderProfileFeedLoader, com.tencent.mm.plugin.finder.feed.model.BaseFinderFeedLoader, com.tencent.mm.plugin.finder.feed.model.internal.BaseFeedLoader, com.tencent.mm.plugin.finder.feed.model.internal.n0
    public void onFetchDone(IResponse response) {
        di5.a aVar;
        kotlin.jvm.internal.o.g(response, "response");
        super.onFetchDone(response);
        this.f100301f = getDataListJustForAdapter().size() > 0 ? jn.f101252f : jn.f101251e;
        if (isInitOperation(response) || response.getHasMore() || (aVar = this.f100302g) == null) {
            return;
        }
        aVar.invoke();
    }
}
