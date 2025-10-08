package com.tencent.mm.plugin.finder.nearby.live;

import ah0.v;
import bg2.k;
import bg2.q;
import bg2.r;
import com.tencent.mm.plugin.finder.feed.kr;
import com.tencent.mm.plugin.finder.feed.model.BaseFinderFeedLoader;
import com.tencent.mm.plugin.finder.feed.model.internal.IResponse;
import com.tencent.mm.plugin.finder.feed.model.internal.a0;
import com.tencent.mm.plugin.finder.feed.model.internal.p0;
import com.tencent.mm.protobuf.g;
import com.tencent.mm.sdk.platformtools.m2;
import di5.a;
import di5.l;
import java.util.LinkedList;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import nt0.kc;
import qh2.s;
import sh2.c;
import sh2.d;
import wq4.al2;
import wq4.i52;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0016\u0018\u00002\u00020\u0001:\u0004\u0002\u0003\u0004\u0005\u00a8\u0006\u0006"}, d2 = {"Lcom/tencent/mm/plugin/finder/nearby/live/NearbyLiveFeedLoader;", "Lcom/tencent/mm/plugin/finder/feed/model/BaseFinderFeedLoader;", "bg2/g", "bg2/k", "bg2/l", "bg2/m", "plugin-finder-nearby_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes2.dex */
public class NearbyLiveFeedLoader extends BaseFinderFeedLoader {

    /* renamed from: d, reason: collision with root package name */
    public final int f114549d;

    /* renamed from: e, reason: collision with root package name */
    public final int f114550e;

    /* renamed from: f, reason: collision with root package name */
    public final String f114551f;

    /* renamed from: g, reason: collision with root package name */
    public final String f114552g;

    /* renamed from: h, reason: collision with root package name */
    public final a f114553h;

    /* renamed from: i, reason: collision with root package name */
    public l f114554i;

    /* renamed from: m, reason: collision with root package name */
    public int f114555m;

    /* renamed from: n, reason: collision with root package name */
    public i52 f114556n;

    /* renamed from: o, reason: collision with root package name */
    public int f114557o;

    /* renamed from: p, reason: collision with root package name */
    public int f114558p;

    /* renamed from: q, reason: collision with root package name */
    public g f114559q;

    /* renamed from: r, reason: collision with root package name */
    public g f114560r;

    /* renamed from: s, reason: collision with root package name */
    public boolean f114561s;

    /* renamed from: t, reason: collision with root package name */
    public boolean f114562t;

    /* renamed from: u, reason: collision with root package name */
    public final LinkedList f114563u;

    /* renamed from: v, reason: collision with root package name */
    public boolean f114564v;

    /* renamed from: w, reason: collision with root package name */
    public long f114565w;

    /* renamed from: x, reason: collision with root package name */
    public final k f114566x;

    /* renamed from: y, reason: collision with root package name */
    public kr f114567y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NearbyLiveFeedLoader(al2 al2Var, int i16, int i17, int i18, String by_pass, String str, a aVar) {
        super(al2Var);
        o.g(by_pass, "by_pass");
        this.f114549d = i16;
        this.f114550e = i17;
        this.f114551f = by_pass;
        this.f114552g = str;
        this.f114553h = aVar;
        this.f114555m = 1;
        this.f114557o = i17;
        this.f114558p = i18;
        this.f114563u = new LinkedList();
        this.f114566x = new k(this);
        setTAG("NearbyLiveFeedLoader." + i16);
    }

    public static final void c(NearbyLiveFeedLoader nearbyLiveFeedLoader, boolean z16, boolean z17, String str) {
        m2.j(nearbyLiveFeedLoader.getF113903f(), "checkIfSetFetchMoreFollowFeed " + str + " isFetchFollowMoreResp:" + z16 + " hasMoreFollowList:" + z17, null);
        nearbyLiveFeedLoader.f114562t = z16 && z17;
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.internal.BaseFeedLoader
    public p0 createDataFetch() {
        return this.f114566x;
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.internal.BaseFeedLoader, com.tencent.mm.plugin.finder.feed.model.internal.Dispatcher
    public a0 createDataMerger() {
        return new q(this);
    }

    public final void d(int i16, int i17, i52 i52Var) {
        this.f114557o = i16;
        this.f114558p = i17;
        this.f114556n = i52Var;
        super.requestInit(false);
    }

    public final void e(i52 i52Var, int i16, g gVar, boolean z16, long j16) {
        c.f356463i.a(this.f114557o).f356467c = System.currentTimeMillis();
        this.f114566x.b("requestRefresh");
        this.f114556n = i52Var;
        this.f114555m = i16;
        this.f114565w = j16;
        this.f114560r = gVar;
        this.f114561s = z16;
        super.requestRefresh();
        this.f114564v = false;
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.BaseFinderFeedLoader, com.tencent.mm.plugin.finder.feed.model.internal.BaseFeedLoader, com.tencent.mm.plugin.finder.feed.model.internal.n0
    public void onFetchDone(IResponse response) {
        o.g(response, "response");
        v.V(new r(this, response));
        s sVar = s.f337091a;
        int i16 = this.f114550e;
        qh2.q qVarB = sVar.b(i16);
        if (qVarB != null) {
            m2.j("FinderNearbyLiveLoadingReporter", "onDbStart tabType: " + i16, null);
            qVarB.f337075d = kc.c();
        }
        super.onFetchDone(response);
        qh2.q qVarB2 = sVar.b(i16);
        if (qVarB2 != null) {
            m2.j("FinderNearbyLiveLoadingReporter", "onDbEnd tabType: " + i16, null);
            qVarB2.f337076e = kc.c();
            qh2.q qVarB3 = sVar.b(i16);
            if (qVarB3 != null) {
                qVarB3.f337077f = kc.c();
                m2.j("FinderNearbyLiveLoadingReporter", "onUIShowBegin tabType: " + i16, null);
            }
        }
        c.f356463i.a(this.f114557o).f356470f = System.currentTimeMillis();
        sh2.a aVar = d.f356473a;
        d.f356473a.c("fetchLivesDone");
        isInitOperation(response);
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.BaseFinderFeedLoader
    public void requestLoadMore(i52 i52Var) {
        if (this.f114564v) {
            m2.j(getF113903f(), "requestLoadMore return for isFetchingLoadMore", null);
            this.f114566x.b("requestLoadMore");
        }
        m2.j(getF113903f(), "requestLoadMore isFetchMoreFollowFeed:" + this.f114562t, null);
        this.f114556n = i52Var;
        if (this.f114562t) {
            this.f114556n = i52Var;
            g gVar = this.f114559q;
            int i16 = this.f114557o;
            int i17 = this.f114550e;
            int i18 = this.f114549d;
            String str = this.f114551f;
            String str2 = this.f114552g;
            a aVar = this.f114553h;
            super.requestInsert(new bg2.l(2, i52Var, gVar, i16, i17, i18, str, 1, 0L, str2, aVar != null ? ((Number) aVar.invoke()).intValue() : -1, 256, null));
        } else {
            requestLoadMore(false);
        }
        this.f114564v = true;
    }
}
