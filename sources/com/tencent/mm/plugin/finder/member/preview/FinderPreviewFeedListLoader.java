package com.tencent.mm.plugin.finder.member.preview;

import com.tencent.mm.plugin.finder.feed.model.BaseFinderFeedLoader;
import com.tencent.mm.plugin.finder.feed.model.internal.IResponse;
import kotlin.Metadata;
import wq4.al2;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001:\u0004\u0002\u0003\u0004\u0005\u00a8\u0006\u0006"}, d2 = {"Lcom/tencent/mm/plugin/finder/member/preview/FinderPreviewFeedListLoader;", "Lcom/tencent/mm/plugin/finder/feed/model/BaseFinderFeedLoader;", "com/tencent/mm/plugin/finder/member/preview/o0", "com/tencent/mm/plugin/finder/member/preview/p0", "com/tencent/mm/plugin/finder/member/preview/q0", "com/tencent/mm/plugin/finder/member/preview/r0", "plugin-finder_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes2.dex */
public final class FinderPreviewFeedListLoader extends BaseFinderFeedLoader {

    /* renamed from: d */
    public final String f114235d;

    /* renamed from: e */
    public final String f114236e;

    /* renamed from: f */
    public final int f114237f;

    /* renamed from: g */
    public final long f114238g;

    /* renamed from: h */
    public di5.l f114239h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FinderPreviewFeedListLoader(al2 al2Var, String memberTicket, String authorFinderUsername, int i16, long j16) {
        super(al2Var);
        kotlin.jvm.internal.o.g(memberTicket, "memberTicket");
        kotlin.jvm.internal.o.g(authorFinderUsername, "authorFinderUsername");
        this.f114235d = memberTicket;
        this.f114236e = authorFinderUsername;
        this.f114237f = i16;
        this.f114238g = j16;
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.internal.BaseFeedLoader
    public com.tencent.mm.plugin.finder.feed.model.internal.p0 createDataFetch() {
        int i16 = this.f114237f;
        return i16 != 6 ? i16 != 7 ? new r0(this) : new q0(this) : new p0(this);
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.internal.BaseFeedLoader, com.tencent.mm.plugin.finder.feed.model.internal.Dispatcher
    public com.tencent.mm.plugin.finder.feed.model.internal.a0 createDataMerger() {
        return new t0(this);
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.BaseFinderFeedLoader, com.tencent.mm.plugin.finder.feed.model.internal.BaseFeedLoader, com.tencent.mm.plugin.finder.feed.model.internal.n0
    public void onFetchDone(IResponse response) {
        di5.l lVar;
        kotlin.jvm.internal.o.g(response, "response");
        super.onFetchDone(response);
        if (isInitOperation(response) || (lVar = this.f114239h) == null) {
            return;
        }
        lVar.invoke(response);
    }
}
