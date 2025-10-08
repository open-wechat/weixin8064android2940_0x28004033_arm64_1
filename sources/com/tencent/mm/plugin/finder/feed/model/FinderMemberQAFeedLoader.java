package com.tencent.mm.plugin.finder.feed.model;

import com.tencent.mm.plugin.finder.feed.model.internal.IResponse;
import kotlin.Metadata;
import wq4.al2;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001:\u0002\u0002\u0003\u00a8\u0006\u0004"}, d2 = {"Lcom/tencent/mm/plugin/finder/feed/model/FinderMemberQAFeedLoader;", "Lcom/tencent/mm/plugin/finder/feed/model/BaseFinderFeedLoader;", "com/tencent/mm/plugin/finder/feed/model/b5", "com/tencent/mm/plugin/finder/feed/model/c5", "plugin-finder_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes2.dex */
public final class FinderMemberQAFeedLoader extends BaseFinderFeedLoader {

    /* renamed from: d */
    public final String f101652d;

    /* renamed from: e */
    public final String f101653e;

    /* renamed from: f */
    public final int f101654f;

    /* renamed from: g */
    public long f101655g;

    /* renamed from: h */
    public final boolean f101656h;

    /* renamed from: i */
    public final b5 f101657i;

    /* renamed from: m */
    public di5.l f101658m;

    /* renamed from: n */
    public di5.l f101659n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FinderMemberQAFeedLoader(al2 al2Var, String finderUsername, String myFinderUsername, com.tencent.mm.protobuf.g gVar, int i16, long j16) {
        super(al2Var);
        kotlin.jvm.internal.o.g(finderUsername, "finderUsername");
        kotlin.jvm.internal.o.g(myFinderUsername, "myFinderUsername");
        this.f101652d = finderUsername;
        this.f101653e = myFinderUsername;
        this.f101654f = i16;
        this.f101655g = j16;
        setLastBuffer(gVar);
        this.f101656h = (kotlin.jvm.internal.o.b(finderUsername, myFinderUsername) || i16 == 6) ? false : true;
        this.f101657i = new b5(this);
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.internal.BaseFeedLoader
    public com.tencent.mm.plugin.finder.feed.model.internal.p0 createDataFetch() {
        return this.f101657i;
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.internal.BaseFeedLoader, com.tencent.mm.plugin.finder.feed.model.internal.Dispatcher
    public com.tencent.mm.plugin.finder.feed.model.internal.a0 createDataMerger() {
        return new e5(this);
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.BaseFinderFeedLoader
    public boolean isObservePostEvent() {
        return true;
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.BaseFinderFeedLoader, com.tencent.mm.plugin.finder.feed.model.internal.BaseFeedLoader, com.tencent.mm.plugin.finder.feed.model.internal.n0
    public void onFetchDone(IResponse response) {
        kotlin.jvm.internal.o.g(response, "response");
        super.onFetchDone(response);
        di5.l lVar = this.f101658m;
        if (lVar != null) {
            lVar.invoke(response);
        }
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.BaseFinderFeedLoader
    public int supportMemberFeedType() {
        return 2;
    }
}
