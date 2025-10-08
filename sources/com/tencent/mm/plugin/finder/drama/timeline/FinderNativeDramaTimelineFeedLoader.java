package com.tencent.mm.plugin.finder.drama.timeline;

import com.tencent.mm.plugin.finder.feed.model.BaseFinderFeedLoader;
import com.tencent.mm.plugin.finder.feed.model.internal.IResponse;
import com.tencent.mm.plugin.finder.feed.model.internal.a0;
import com.tencent.mm.plugin.finder.feed.model.internal.p0;
import com.tencent.mm.protobuf.g;
import di5.l;
import e42.j;
import e42.k;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import wq4.al2;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001:\u0002\u0002\u0003\u00a8\u0006\u0004"}, d2 = {"Lcom/tencent/mm/plugin/finder/drama/timeline/FinderNativeDramaTimelineFeedLoader;", "Lcom/tencent/mm/plugin/finder/feed/model/BaseFinderFeedLoader;", "e42/j", "e42/k", "plugin-finder_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes2.dex */
public final class FinderNativeDramaTimelineFeedLoader extends BaseFinderFeedLoader {

    /* renamed from: r */
    public static final /* synthetic */ int f99519r = 0;

    /* renamed from: d */
    public final long f99520d;

    /* renamed from: e */
    public final String f99521e;

    /* renamed from: f */
    public long f99522f;

    /* renamed from: g */
    public String f99523g;

    /* renamed from: h */
    public int f99524h;

    /* renamed from: i */
    public final long f99525i;

    /* renamed from: m */
    public final int f99526m;

    /* renamed from: n */
    public final int f99527n;

    /* renamed from: o */
    public g f99528o;

    /* renamed from: p */
    public g f99529p;

    /* renamed from: q */
    public l f99530q;

    public FinderNativeDramaTimelineFeedLoader(al2 al2Var, long j16, String str, long j17, String str2, int i16, long j18, int i17, int i18) {
        super(al2Var);
        this.f99520d = j16;
        this.f99521e = str;
        this.f99522f = j17;
        this.f99523g = str2;
        this.f99524h = i16;
        this.f99525i = j18;
        this.f99526m = i17;
        this.f99527n = i18;
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.internal.BaseFeedLoader
    public p0 createDataFetch() {
        return new k(this);
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.internal.BaseFeedLoader, com.tencent.mm.plugin.finder.feed.model.internal.Dispatcher
    public a0 createDataMerger() {
        return new e42.l(this);
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.BaseFinderFeedLoader, com.tencent.mm.plugin.finder.feed.model.internal.BaseFeedLoader, com.tencent.mm.plugin.finder.feed.model.internal.n0
    public void onFetchDone(IResponse response) {
        o.g(response, "response");
        super.onFetchDone(response);
        if (!isInitOperation(response) && (response instanceof j)) {
            j jVar = (j) response;
            g gVar = jVar.f218473a;
            if (gVar != null) {
                this.f99528o = gVar;
            }
            g gVar2 = jVar.f218474b;
            if (gVar2 != null) {
                this.f99529p = gVar2;
            }
            l lVar = this.f99530q;
            if (lVar != null) {
                lVar.invoke(response);
            }
        }
    }
}
