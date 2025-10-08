package com.tencent.mm.plugin.finder.feed.model;

import com.tencent.mm.plugin.finder.feed.model.internal.IResponse;
import com.tencent.mm.plugin.finder.storage.s40;
import java.util.List;
import kotlin.Metadata;
import wq4.al2;
import wq4.e92;
import wq4.s26;
import wq4.ws3;
import wq4.xm2;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001:\u0004\u0002\u0003\u0004\u0005\u00a8\u0006\u0006"}, d2 = {"Lcom/tencent/mm/plugin/finder/feed/model/FinderFeedShareRelativeListLoader;", "Lcom/tencent/mm/plugin/finder/feed/model/BaseFinderFeedLoader;", "com/tencent/mm/plugin/finder/feed/model/q1", "com/tencent/mm/plugin/finder/feed/model/y1", "com/tencent/mm/plugin/finder/feed/model/z1", "com/tencent/mm/plugin/finder/feed/model/a2", "plugin-finder_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes2.dex */
public final class FinderFeedShareRelativeListLoader extends BaseFinderFeedLoader {
    public long A;
    public bj2.g B;
    public boolean C;
    public di5.l D;
    public di5.l E;
    public di5.q F;
    public di5.l G;
    public di5.l H;
    public boolean I;

    /* renamed from: J */
    public boolean f101565J;
    public String K;
    public String L;
    public String M;
    public List N;
    public List P;

    /* renamed from: d */
    public long f101566d;

    /* renamed from: e */
    public final String f101567e;

    /* renamed from: f */
    public String f101568f;

    /* renamed from: g */
    public final int f101569g;

    /* renamed from: h */
    public final boolean f101570h;

    /* renamed from: i */
    public final int f101571i;

    /* renamed from: m */
    public final String f101572m;

    /* renamed from: n */
    public final boolean f101573n;

    /* renamed from: o */
    public final int f101574o;

    /* renamed from: p */
    public final boolean f101575p;

    /* renamed from: q */
    public final boolean f101576q;

    /* renamed from: r */
    public final s26 f101577r;

    /* renamed from: s */
    public final com.tencent.mm.protobuf.g f101578s;

    /* renamed from: t */
    public final String f101579t;

    /* renamed from: u */
    public final String f101580u;

    /* renamed from: v */
    public final String f101581v;

    /* renamed from: w */
    public ws3 f101582w;

    /* renamed from: x */
    public String f101583x;

    /* renamed from: y */
    public final xm2 f101584y;

    /* renamed from: z */
    public sf2.j5 f101585z;

    public /* synthetic */ FinderFeedShareRelativeListLoader(long j16, String str, String str2, int i16, boolean z16, int i17, String str3, al2 al2Var, boolean z17, int i18, boolean z18, boolean z19, s26 s26Var, com.tencent.mm.protobuf.g gVar, String str4, String str5, String str6, ws3 ws3Var, String str7, xm2 xm2Var, int i19, kotlin.jvm.internal.i iVar) {
        this(j16, str, str2, i16, (i19 & 16) != 0 ? false : z16, (i19 & 32) != 0 ? 3 : i17, (i19 & 64) != 0 ? "" : str3, al2Var, (i19 & 256) != 0 ? false : z17, (i19 & 512) != 0 ? 0 : i18, (i19 & 1024) != 0 ? false : z18, (i19 & 2048) != 0 ? false : z19, (i19 & 4096) != 0 ? null : s26Var, (i19 & 8192) != 0 ? null : gVar, (i19 & 16384) != 0 ? null : str4, (32768 & i19) != 0 ? null : str5, (65536 & i19) != 0 ? null : str6, (131072 & i19) != 0 ? null : ws3Var, (262144 & i19) != 0 ? null : str7, (i19 & 524288) != 0 ? null : xm2Var);
    }

    public final sf2.h c(int i16) {
        e92 e92Var = new e92();
        e92Var.set(0, Integer.valueOf(i16));
        e92Var.set(1, "");
        return new sf2.h(new s40(e92Var));
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.internal.BaseFeedLoader
    public com.tencent.mm.plugin.finder.feed.model.internal.p0 createDataFetch() {
        return this.f101569g == 1001 ? new q1(this) : this.f101570h ? new a2(this) : new y1(this);
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.internal.BaseFeedLoader, com.tencent.mm.plugin.finder.feed.model.internal.Dispatcher
    public com.tencent.mm.plugin.finder.feed.model.internal.a0 createDataMerger() {
        return new b2(this);
    }

    public final void d(String str) {
        kotlin.jvm.internal.o.g(str, "<set-?>");
        this.f101568f = str;
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.BaseFinderFeedLoader
    public boolean isObservePostEvent() {
        return this.A != 0;
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.BaseFinderFeedLoader, com.tencent.mm.plugin.finder.feed.model.internal.BaseFeedLoader, com.tencent.mm.plugin.finder.feed.model.internal.n0
    public void onFetchDone(IResponse response) {
        di5.l lVar;
        kotlin.jvm.internal.o.g(response, "response");
        z1 z1Var = response instanceof z1 ? (z1) response : null;
        if (z1Var != null) {
            z1Var.f102627b = response.getPullType();
        }
        if (response.getPullType() == 0 || response.getPullType() == 1000) {
            this.I = true;
            com.tencent.mm.sdk.platformtools.m2.j(getF116508d(), "refresh finish pullType = " + response.getPullType(), null);
        }
        if (response.getPullType() == 19) {
            this.f101565J = true;
            com.tencent.mm.sdk.platformtools.m2.j(getF116508d(), "slideUp finish pullType = " + response.getPullType(), null);
        }
        if (response.getPullType() == 2 && !this.I) {
            com.tencent.mm.sdk.platformtools.m2.j(getF116508d(), "loadmore before refresh", null);
            setInnerLoadingMore(false);
            return;
        }
        if (!isInitOperation(response) && (lVar = this.G) != null) {
            lVar.invoke(response);
        }
        if (response.getPullType() == 0) {
            response.setPullType(2);
        }
        super.onFetchDone(response);
        if (isInitOperation(response)) {
            di5.l lVar2 = this.H;
            if (lVar2 != null) {
                lVar2.invoke(response);
                return;
            }
            return;
        }
        di5.l lVar3 = this.D;
        if (lVar3 != null) {
            lVar3.invoke(response);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FinderFeedShareRelativeListLoader(long j16, String encryptedFeedId, String nonceId, int i16, boolean z16, int i17, String str, al2 al2Var, boolean z17, int i18, boolean z18, boolean z19, s26 s26Var, com.tencent.mm.protobuf.g gVar, String str2, String str3, String str4, ws3 ws3Var, String str5, xm2 xm2Var) {
        super(al2Var);
        kotlin.jvm.internal.o.g(encryptedFeedId, "encryptedFeedId");
        kotlin.jvm.internal.o.g(nonceId, "nonceId");
        this.f101566d = j16;
        this.f101567e = encryptedFeedId;
        this.f101568f = nonceId;
        this.f101569g = i16;
        this.f101570h = z16;
        this.f101571i = i17;
        this.f101572m = str;
        this.f101573n = z17;
        this.f101574o = i18;
        this.f101575p = z18;
        this.f101576q = z19;
        this.f101577r = s26Var;
        this.f101578s = gVar;
        this.f101579t = str2;
        this.f101580u = str3;
        this.f101581v = str4;
        this.f101582w = ws3Var;
        this.f101583x = str5;
        this.f101584y = xm2Var;
        this.f101565J = true;
        this.K = "";
        this.L = "";
        this.M = "";
    }
}
