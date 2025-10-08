package com.tencent.mm.plugin.finder.feed.model;

import com.tencent.mm.plugin.finder.feed.model.internal.IResponse;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001:\u0002\u0002\u0003\u00a8\u0006\u0004"}, d2 = {"Lcom/tencent/mm/plugin/finder/feed/model/FinderMemberAllFeedLoader;", "Lcom/tencent/mm/plugin/finder/feed/model/BaseFinderFeedLoader;", "com/tencent/mm/plugin/finder/feed/model/m4", "com/tencent/mm/plugin/finder/feed/model/o4", "plugin-finder_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes2.dex */
public final class FinderMemberAllFeedLoader extends BaseFinderFeedLoader {

    /* renamed from: d */
    public final String f101640d;

    /* renamed from: e */
    public final String f101641e;

    /* renamed from: f */
    public final int f101642f;

    /* renamed from: g */
    public final boolean f101643g;

    /* renamed from: h */
    public final o4 f101644h;

    /* renamed from: i */
    public di5.l f101645i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0020  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public FinderMemberAllFeedLoader(wq4.al2 r2, java.lang.String r3, java.lang.String r4, com.tencent.mm.protobuf.g r5, int r6) {
        /*
            r1 = this;
            java.lang.String r0 = "finderUsername"
            kotlin.jvm.internal.o.g(r3, r0)
            java.lang.String r0 = "myFinderUsername"
            kotlin.jvm.internal.o.g(r4, r0)
            r1.<init>(r2)
            r1.f101640d = r3
            r1.f101641e = r4
            r1.f101642f = r6
            r1.setLastBuffer(r5)
            boolean r2 = kotlin.jvm.internal.o.b(r3, r4)
            if (r2 != 0) goto L20
            r2 = 1
            if (r6 == r2) goto L20
            goto L21
        L20:
            r2 = 0
        L21:
            r1.f101643g = r2
            com.tencent.mm.plugin.finder.feed.model.o4 r2 = new com.tencent.mm.plugin.finder.feed.model.o4
            r2.<init>(r1)
            r1.f101644h = r2
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.feed.model.FinderMemberAllFeedLoader.<init>(wq4.al2, java.lang.String, java.lang.String, com.tencent.mm.protobuf.g, int):void");
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.internal.BaseFeedLoader
    public com.tencent.mm.plugin.finder.feed.model.internal.p0 createDataFetch() {
        return this.f101644h;
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.internal.BaseFeedLoader, com.tencent.mm.plugin.finder.feed.model.internal.Dispatcher
    public com.tencent.mm.plugin.finder.feed.model.internal.a0 createDataMerger() {
        return new q4(this);
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.BaseFinderFeedLoader, com.tencent.mm.plugin.finder.feed.model.internal.BaseFeedLoader, com.tencent.mm.plugin.finder.feed.model.internal.n0
    public void onFetchDone(IResponse response) {
        kotlin.jvm.internal.o.g(response, "response");
        super.onFetchDone(response);
        di5.l lVar = this.f101645i;
        if (lVar != null) {
            lVar.invoke(response);
        }
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.BaseFinderFeedLoader
    public int supportMemberFeedType() {
        return 3;
    }
}
