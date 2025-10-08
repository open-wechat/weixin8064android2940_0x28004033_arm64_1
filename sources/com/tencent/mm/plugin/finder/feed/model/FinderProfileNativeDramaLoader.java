package com.tencent.mm.plugin.finder.feed.model;

import com.tencent.mm.plugin.finder.feed.model.internal.IResponse;
import java.util.List;
import kotlin.Metadata;
import wq4.al2;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001:\u0002\u0002\u0003\u00a8\u0006\u0004"}, d2 = {"Lcom/tencent/mm/plugin/finder/feed/model/FinderProfileNativeDramaLoader;", "Lcom/tencent/mm/plugin/finder/feed/model/BaseFinderProfileFeedLoader;", "com/tencent/mm/plugin/finder/feed/model/q6", "com/tencent/mm/plugin/finder/feed/model/r6", "plugin-finder_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes2.dex */
public final class FinderProfileNativeDramaLoader extends BaseFinderProfileFeedLoader {

    /* renamed from: d */
    public final String f101718d;

    /* renamed from: e */
    public di5.l f101719e;

    /* renamed from: f */
    public List f101720f;

    /* renamed from: g */
    public com.tencent.mm.protobuf.g f101721g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FinderProfileNativeDramaLoader(String finderUsername, al2 al2Var) {
        super(al2Var);
        kotlin.jvm.internal.o.g(finderUsername, "finderUsername");
        this.f101718d = finderUsername;
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.internal.BaseFeedLoader
    public com.tencent.mm.plugin.finder.feed.model.internal.p0 createDataFetch() {
        return new q6(this);
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.BaseFinderProfileFeedLoader, com.tencent.mm.plugin.finder.feed.model.BaseFinderFeedLoader, com.tencent.mm.plugin.finder.feed.model.internal.BaseFeedLoader, com.tencent.mm.plugin.finder.feed.model.internal.n0
    public void onFetchDone(IResponse response) {
        di5.l lVar;
        kotlin.jvm.internal.o.g(response, "response");
        super.onFetchDone(response);
        if (isInitOperation(response) || (lVar = this.f101719e) == null) {
            return;
        }
        lVar.invoke((r6) response);
    }
}
