package com.tencent.mm.plugin.finder.feed.model;

import com.tencent.mm.plugin.finder.convert.FinderStreamCardAlbumConvert$fetchContent$loader$1;
import com.tencent.mm.plugin.finder.feed.model.internal.IResponse;
import kotlin.Metadata;
import wq4.al2;
import wq4.j43;
import wq4.o41;
import wq4.u06;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0016\u0018\u00002\u00020\u0001:\u0003\u0002\u0003\u0004\u00a8\u0006\u0005"}, d2 = {"Lcom/tencent/mm/plugin/finder/feed/model/FinderFeedRelTimelineLoader;", "Lcom/tencent/mm/plugin/finder/feed/model/BaseFinderFeedLoader;", "com/tencent/mm/plugin/finder/feed/model/m1", "com/tencent/mm/plugin/finder/feed/model/n1", "com/tencent/mm/plugin/finder/feed/model/o1", "plugin-finder_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes2.dex */
public class FinderFeedRelTimelineLoader extends BaseFinderFeedLoader {

    /* renamed from: d */
    public final long f101549d;

    /* renamed from: e */
    public final String f101550e;

    /* renamed from: f */
    public final int f101551f;

    /* renamed from: g */
    public String f101552g;

    /* renamed from: h */
    public int f101553h;

    /* renamed from: i */
    public boolean f101554i;

    /* renamed from: m */
    public final j43 f101555m;

    /* renamed from: n */
    public final com.tencent.mm.protobuf.g f101556n;

    /* renamed from: o */
    public final u06 f101557o;

    /* renamed from: p */
    public final int f101558p;

    /* renamed from: q */
    public o41 f101559q;

    /* renamed from: r */
    public final float f101560r;

    /* renamed from: s */
    public final float f101561s;

    /* renamed from: t */
    public di5.l f101562t;

    /* renamed from: u */
    public di5.l f101563u;

    /* renamed from: v */
    public di5.l f101564v;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FinderFeedRelTimelineLoader(long j16, String str, int i16, String str2, int i17, boolean z16, com.tencent.mm.protobuf.g gVar, j43 j43Var, com.tencent.mm.protobuf.g gVar2, u06 u06Var, int i18, o41 o41Var, al2 al2Var, float f16, float f17, int i19, kotlin.jvm.internal.i iVar) {
        super(al2Var);
        long j17 = (i19 & 1) != 0 ? 0L : j16;
        String nonceId = (i19 & 2) != 0 ? "" : str;
        int i26 = (i19 & 4) != 0 ? 0 : i16;
        String str3 = (i19 & 8) == 0 ? str2 : "";
        int i27 = (i19 & 16) != 0 ? 0 : i17;
        boolean z17 = (i19 & 32) != 0 ? true : z16;
        j43 j43Var2 = (i19 & 128) != 0 ? null : j43Var;
        com.tencent.mm.protobuf.g gVar3 = (i19 & 256) != 0 ? null : gVar2;
        u06 u06Var2 = (i19 & 512) != 0 ? null : u06Var;
        int i28 = (i19 & 1024) == 0 ? i18 : 0;
        o41 o41Var2 = (i19 & 2048) == 0 ? o41Var : null;
        float f18 = (i19 & 8192) != 0 ? 0.0f : f16;
        float f19 = (i19 & 16384) == 0 ? f17 : 0.0f;
        kotlin.jvm.internal.o.g(nonceId, "nonceId");
        this.f101549d = j17;
        this.f101550e = nonceId;
        this.f101551f = i26;
        this.f101552g = str3;
        this.f101553h = i27;
        this.f101554i = z17;
        this.f101555m = j43Var2;
        this.f101556n = gVar3;
        this.f101557o = u06Var2;
        this.f101558p = i28;
        this.f101559q = o41Var2;
        this.f101560r = f18;
        this.f101561s = f19;
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.internal.BaseFeedLoader
    public com.tencent.mm.plugin.finder.feed.model.internal.p0 createDataFetch() {
        return new m1(this);
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.BaseFinderFeedLoader
    public boolean isObservePostEvent() {
        return !(this instanceof FinderStreamCardAlbumConvert$fetchContent$loader$1);
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.BaseFinderFeedLoader, com.tencent.mm.plugin.finder.feed.model.internal.BaseFeedLoader, com.tencent.mm.plugin.finder.feed.model.internal.n0
    public void onFetchDone(IResponse response) {
        di5.l lVar;
        kotlin.jvm.internal.o.g(response, "response");
        super.onFetchDone(response);
        if (isInitOperation(response) || response.getHasMore() || (lVar = this.f101562t) == null) {
            return;
        }
        lVar.invoke(response);
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.BaseFinderFeedLoader, com.tencent.mm.plugin.finder.feed.model.internal.BaseFeedLoader
    public void onFetchInitDone(IResponse initResponse) {
        di5.l lVar;
        kotlin.jvm.internal.o.g(initResponse, "initResponse");
        super.onFetchInitDone(initResponse);
        if (initResponse.getHasMore() || (lVar = this.f101562t) == null) {
            return;
        }
        lVar.invoke(initResponse);
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.BaseFinderFeedLoader, com.tencent.mm.plugin.finder.feed.model.internal.BaseFeedLoader
    public void onFetchLoadMoreDone(IResponse response) {
        kotlin.jvm.internal.o.g(response, "response");
        super.onFetchLoadMoreDone(response);
        di5.l lVar = this.f101564v;
        if (lVar != null) {
            lVar.invoke(response);
        }
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.BaseFinderFeedLoader, com.tencent.mm.plugin.finder.feed.model.internal.BaseFeedLoader
    public void onFetchRefreshDone(IResponse response) {
        kotlin.jvm.internal.o.g(response, "response");
        super.onFetchRefreshDone(response);
        di5.l lVar = this.f101563u;
        if (lVar != null) {
            lVar.invoke(response);
        }
    }
}
