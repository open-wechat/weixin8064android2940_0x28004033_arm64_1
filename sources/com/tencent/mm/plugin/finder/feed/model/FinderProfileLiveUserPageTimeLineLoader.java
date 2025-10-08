package com.tencent.mm.plugin.finder.feed.model;

import com.tencent.mm.plugin.finder.feed.model.internal.IResponse;
import java.util.ArrayList;
import kotlin.Metadata;
import wq4.al2;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001:\u0002\u0002\u0003\u00a8\u0006\u0004"}, d2 = {"Lcom/tencent/mm/plugin/finder/feed/model/FinderProfileLiveUserPageTimeLineLoader;", "Lcom/tencent/mm/plugin/finder/feed/model/FinderProfileFeedLoader;", "com/tencent/mm/plugin/finder/feed/model/n6", "com/tencent/mm/plugin/finder/feed/model/o6", "plugin-finder_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes2.dex */
public final class FinderProfileLiveUserPageTimeLineLoader extends FinderProfileFeedLoader {

    /* renamed from: d, reason: collision with root package name */
    public final String f101714d;

    /* renamed from: e, reason: collision with root package name */
    public final String f101715e;

    /* renamed from: f, reason: collision with root package name */
    public final boolean f101716f;

    /* renamed from: g, reason: collision with root package name */
    public final ArrayList f101717g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FinderProfileLiveUserPageTimeLineLoader(String targetUsername, String myUsername, boolean z16, al2 al2Var, boolean z17) {
        super(com.tencent.mm.plugin.finder.feed.model.internal.m0.f102164r, targetUsername, al2Var, false, z17, 0, null, false, 0L, null, 0, null, 0 == true ? 1 : 0, 8168, null);
        kotlin.jvm.internal.o.g(targetUsername, "targetUsername");
        kotlin.jvm.internal.o.g(myUsername, "myUsername");
        this.f101714d = targetUsername;
        this.f101715e = myUsername;
        this.f101716f = z16;
        this.f101717g = new ArrayList();
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.FinderProfileFeedLoader, com.tencent.mm.plugin.finder.feed.model.internal.BaseFeedLoader
    public com.tencent.mm.plugin.finder.feed.model.internal.p0 createDataFetch() {
        return new n6(this);
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.FinderProfileFeedLoader, com.tencent.mm.plugin.finder.feed.model.internal.BaseFeedLoader, com.tencent.mm.plugin.finder.feed.model.internal.Dispatcher
    public com.tencent.mm.plugin.finder.feed.model.internal.a0 createDataMerger() {
        return new p6(this);
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.FinderProfileFeedLoader, com.tencent.mm.plugin.finder.feed.model.BaseFinderFeedLoader, com.tencent.mm.plugin.finder.feed.model.internal.BaseFeedLoader, com.tencent.mm.plugin.finder.feed.model.internal.Dispatcher
    public void onDead() {
        super.onDead();
        setFetchEndCallback(null);
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.FinderProfileFeedLoader, com.tencent.mm.plugin.finder.feed.model.BaseFinderProfileFeedLoader, com.tencent.mm.plugin.finder.feed.model.BaseFinderFeedLoader, com.tencent.mm.plugin.finder.feed.model.internal.BaseFeedLoader, com.tencent.mm.plugin.finder.feed.model.internal.n0
    public void onFetchDone(IResponse response) {
        kotlin.jvm.internal.o.g(response, "response");
        if (this.f101716f) {
            super.onFetchDone(response);
            if (isInitOperation(response)) {
                return;
            }
        }
        if (2 == response.getPullType()) {
            setInnerLoadingMore(false);
        }
        di5.l fetchEndCallback = getFetchEndCallback();
        if (fetchEndCallback != null) {
            fetchEndCallback.invoke(response);
        }
    }
}
