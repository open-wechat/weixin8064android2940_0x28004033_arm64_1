package com.tencent.mm.plugin.finder.feed;

import com.tencent.mm.plugin.finder.feed.model.FinderFeedShareRelativeListLoader;
import com.tencent.mm.plugin.finder.feed.model.internal.BaseFeedLoader;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import com.tencent.mm.plugin.finder.storage.FinderItem;
import com.tencent.mm.plugin.finder.storage.a20;
import com.tencent.mm.plugin.finder.storage.ad0;
import com.tencent.mm.plugin.finder.viewmodel.component.FinderFeedMegaVideoBtnAnimUIC;
import com.tencent.mm.protocal.protobuf.FinderObject;
import com.tencent.mm.ui.MMActivity;
import java.util.ArrayList;
import wq4.al2;
import wq4.ws3;
import wq4.xm2;

/* loaded from: classes2.dex */
public abstract class s8 extends ji {
    public long A;
    public boolean B;
    public di5.p C;
    public di5.p D;
    public BaseFinderFeed E;
    public boolean F;
    public int G;
    public boolean H;
    public String I;

    /* renamed from: J, reason: collision with root package name */
    public boolean f103121J;
    public boolean K;
    public boolean L;
    public ws3 M;
    public String N;
    public int P;
    public String Q;
    public xm2 R;
    public long S;
    public boolean T;

    /* renamed from: t, reason: collision with root package name */
    public final int f103122t;

    /* renamed from: u, reason: collision with root package name */
    public final boolean f103123u;

    /* renamed from: v, reason: collision with root package name */
    public final boolean f103124v;

    /* renamed from: w, reason: collision with root package name */
    public final com.tencent.mm.protobuf.g f103125w;

    /* renamed from: x, reason: collision with root package name */
    public long f103126x;

    /* renamed from: y, reason: collision with root package name */
    public String f103127y;

    /* renamed from: z, reason: collision with root package name */
    public String f103128z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s8(int i16, MMActivity context, boolean z16, boolean z17, int i17, com.tencent.mm.protobuf.g gVar, int i18, kotlin.jvm.internal.i iVar) {
        super(context);
        z16 = (i18 & 4) != 0 ? false : z16;
        z17 = (i18 & 8) != 0 ? false : z17;
        i17 = (i18 & 16) != 0 ? 0 : i17;
        gVar = (i18 & 32) != 0 ? null : gVar;
        kotlin.jvm.internal.o.g(context, "context");
        this.f103122t = i16;
        this.f103123u = z16;
        this.f103124v = z17;
        this.f103125w = gVar;
        this.f101376m = i17;
        this.f103127y = "";
        this.f103128z = "";
        this.B = true;
    }

    @Override // com.tencent.mm.plugin.finder.feed.l0
    public void L() {
        com.tencent.mm.sdk.platformtools.m2.j(((com.tencent.mm.plugin.finder.ui.zk) this).V, "loadMoreData: needRelatedList=" + this.B + ", isFirstRefreshEnd=" + this.T, null);
        if (this.B && this.T) {
            fk2.p1 p1Var = fk2.p1.f230543a;
            int i16 = this.f101376m;
            MMActivity activity = this.f101370d;
            kotlin.jvm.internal.o.g(activity, "activity");
            fk2.p1.t(p1Var, i16, 2, ((com.tencent.mm.plugin.finder.viewmodel.component.jz) d05.z.f207384a.a(activity).a(com.tencent.mm.plugin.finder.viewmodel.component.jz.class)).J3(), 10L, false, 16, null);
            fk2.p1.o(p1Var, this.f101376m, true, null, false, 0L, false, 60, null);
            BaseFeedLoader baseFeedLoader = this.f101244s;
            if (baseFeedLoader != null) {
                BaseFeedLoader.requestLoadMore$default(baseFeedLoader, false, 1, null);
            }
        }
    }

    @Override // com.tencent.mm.plugin.finder.feed.l0
    public void M(r0 callback) {
        kotlin.jvm.internal.o.g(callback, "callback");
        super.M(callback);
        MMActivity activity = this.f101370d;
        kotlin.jvm.internal.o.g(activity, "activity");
        ((FinderFeedMegaVideoBtnAnimUIC) d05.z.f207384a.a(activity).a(FinderFeedMegaVideoBtnAnimUIC.class)).C3(callback.getRecyclerView());
    }

    @Override // com.tencent.mm.plugin.finder.feed.l0, com.tencent.mm.plugin.finder.feed.j8
    public boolean b0() {
        return this.f103124v;
    }

    @Override // com.tencent.mm.plugin.finder.feed.ji, com.tencent.mm.plugin.finder.feed.nn
    public ArrayList e() {
        BaseFeedLoader baseFeedLoader = this.f101244s;
        if (baseFeedLoader != null) {
            return baseFeedLoader.getDataListJustForAdapter();
        }
        return null;
    }

    @Override // com.tencent.mm.plugin.finder.feed.l0
    public void k0() {
        FinderItem feedObject;
        if (this.H && this.B && this.L) {
            this.f103121J = true;
            if (this.K) {
                t0(false);
                return;
            }
            return;
        }
        this.L = true;
        String str = this.I;
        if (!(str == null || str.length() == 0)) {
            ah0.v.V(new q8(this));
        }
        fk2.p1 p1Var = fk2.p1.f230543a;
        int i16 = this.f101376m;
        MMActivity activity = this.f101370d;
        kotlin.jvm.internal.o.g(activity, "activity");
        d05.z zVar = d05.z.f207384a;
        fk2.p1.t(p1Var, i16, 0, ((com.tencent.mm.plugin.finder.viewmodel.component.jz) zVar.a(activity).a(com.tencent.mm.plugin.finder.viewmodel.component.jz.class)).J3(), 10L, false, 16, null);
        fk2.p1.o(p1Var, this.f101376m, true, null, false, 0L, false, 60, null);
        r8 r8Var = new r8(this);
        if (this.F) {
            com.tencent.mm.plugin.finder.ui.zk zkVar = (com.tencent.mm.plugin.finder.ui.zk) this;
            StringBuilder sb6 = new StringBuilder("loadFirstFeed objectId = 0, localId = ");
            BaseFinderFeed baseFinderFeed = this.E;
            sb6.append((baseFinderFeed == null || (feedObject = baseFinderFeed.getFeedObject()) == null) ? null : Long.valueOf(feedObject.getLocalId()));
            com.tencent.mm.sdk.platformtools.m2.j(zkVar.V, sb6.toString(), null);
            if (this.E == null) {
                ah0.v.V(new n8(this));
                return;
            }
            return;
        }
        if (((ad0) ((pp2.ia) bv4.n0.c(pp2.ia.class))).da() && ((Number) a20.f118939a.y().p()).intValue() == 1) {
            ah0.v.V(new o8(this));
            return;
        }
        if (activity.getIntent().getIntExtra("business_type", 0) != 1) {
            o0(r8Var);
            return;
        }
        String stringExtra = activity.getIntent().getStringExtra("finder_user_name");
        if (stringExtra == null) {
            stringExtra = "";
        }
        String str2 = stringExtra;
        long j16 = this.f103126x;
        String str3 = this.f103127y;
        com.tencent.mm.plugin.finder.viewmodel.component.jz jzVar = (com.tencent.mm.plugin.finder.viewmodel.component.jz) zVar.a(activity).a(com.tencent.mm.plugin.finder.viewmodel.component.jz.class);
        ma5.g gVarJ = new g32.d4(j16, str2, str3, 1, jzVar != null ? jzVar.J3() : null).j();
        gVarJ.m(activity);
        gVarJ.s(new p8(this, r8Var));
    }

    @Override // com.tencent.mm.plugin.finder.feed.ji
    public boolean l0() {
        return this.f103123u;
    }

    @Override // com.tencent.mm.plugin.finder.feed.ji
    public void m0() {
        super.m0();
        String stringExtra = this.f101370d.getIntent().getStringExtra("FLOAT_BALL_KEY");
        if (stringExtra == null || stringExtra.length() == 0) {
            return;
        }
        this.T = true;
    }

    public final void o0(di5.a aVar) {
        long j16 = this.f103126x;
        String str = this.f103127y;
        int i16 = this.f101371e;
        int i17 = this.f103122t;
        String str2 = this.f103128z;
        MMActivity context = this.f101370d;
        kotlin.jvm.internal.o.g(context, "context");
        com.tencent.mm.plugin.finder.viewmodel.component.jz jzVar = (com.tencent.mm.plugin.finder.viewmodel.component.jz) d05.z.f207384a.a(context).a(com.tencent.mm.plugin.finder.viewmodel.component.jz.class);
        g32.w3 w3Var = new g32.w3(j16, str, i16, i17, "", true, null, null, 0L, null, false, false, str2, jzVar != null ? jzVar.J3() : null, 0, null, false, null, this.f103125w, null, this.M, this.N, 0, this.P, this.Q, this.R, 4968384, null);
        fk2.p1.f230543a.l(this.f101376m, true, this.f103126x != 0, this.f103128z.length() > 0);
        ma5.g gVarJ = w3Var.j();
        gVarJ.m(context);
        gVarJ.s(new l8(this, aVar));
    }

    @Override // com.tencent.mm.plugin.finder.feed.ji, com.tencent.mm.plugin.finder.feed.l0, gj2.a
    public void onDetach() {
        super.onDetach();
    }

    public final void r0(BaseFinderFeed feed) {
        String str;
        kotlin.jvm.internal.o.g(feed, "feed");
        String str2 = this.I;
        if (!(str2 == null || str2.length() == 0) || feed.getFeedObject().isMemberFeed()) {
            MMActivity context = this.f101370d;
            kotlin.jvm.internal.o.g(context, "context");
            com.tencent.mm.plugin.finder.viewmodel.component.jz jzVar = (com.tencent.mm.plugin.finder.viewmodel.component.jz) d05.z.f207384a.a(context).a(com.tencent.mm.plugin.finder.viewmodel.component.jz.class);
            al2 al2VarJ3 = jzVar != null ? jzVar.J3() : null;
            String str3 = this.I;
            if (str3 != null) {
                str = str3;
            } else {
                b32.s1 contact = feed.getContact();
                String strO0 = contact != null ? contact.O0() : null;
                if (strO0 == null) {
                    str3 = "";
                    str = str3;
                } else {
                    str = strO0;
                }
            }
            ah0.v.S(new if2.c(al2VarJ3, str, 0, 4, null).j(), new m8(this, feed)).m(context);
        }
    }

    public final void s0() {
        if (this.K && this.H && this.B) {
            String str = ((com.tencent.mm.plugin.finder.ui.zk) this).V;
            com.tencent.mm.sdk.platformtools.m2.j(str, "preloadSlideUp", null);
            long jA = nt0.kc.a();
            if (jA - this.S <= 3500) {
                com.tencent.mm.sdk.platformtools.m2.j(str, "ignore preloadSlideUp", null);
            } else {
                this.S = jA;
                t0(true);
            }
        }
    }

    public final void t0(boolean z16) {
        BaseFeedLoader baseFeedLoader = this.f101244s;
        FinderFeedShareRelativeListLoader finderFeedShareRelativeListLoader = baseFeedLoader instanceof FinderFeedShareRelativeListLoader ? (FinderFeedShareRelativeListLoader) baseFeedLoader : null;
        if (finderFeedShareRelativeListLoader == null || !finderFeedShareRelativeListLoader.f101565J) {
            return;
        }
        finderFeedShareRelativeListLoader.f101565J = false;
        BaseFeedLoader.request$default(finderFeedShareRelativeListLoader, finderFeedShareRelativeListLoader.f101573n ? null : new g32.n0(finderFeedShareRelativeListLoader.f101566d, finderFeedShareRelativeListLoader.f101568f, finderFeedShareRelativeListLoader.f101569g, finderFeedShareRelativeListLoader.getLastBuffer(), null, finderFeedShareRelativeListLoader.f101571i, finderFeedShareRelativeListLoader.L, finderFeedShareRelativeListLoader.M, finderFeedShareRelativeListLoader.f101572m, null, finderFeedShareRelativeListLoader.getContextObj(), 0.0f, 0.0f, finderFeedShareRelativeListLoader.f101574o, 0, 19, null, finderFeedShareRelativeListLoader.f101578s, null, 0, finderFeedShareRelativeListLoader.f101579t, finderFeedShareRelativeListLoader.f101580u, finderFeedShareRelativeListLoader.f101581v, null, finderFeedShareRelativeListLoader.f101582w, finderFeedShareRelativeListLoader.f101583x, finderFeedShareRelativeListLoader.f101584y, 9263616, null), null, 2, null);
    }

    public final void u0(String str, FinderObject finderObject) {
        int i16 = ((dz0.w6) bv4.n0.c(dz0.w6.class)).Qd().I;
        if (i16 == 0 || i16 == 1 || i16 != 2) {
        }
        com.tencent.mm.sdk.platformtools.m2.j(((com.tencent.mm.plugin.finder.ui.zk) this).V, "startPreloadVideo " + str + " feedId:" + ah0.v.t(finderObject.getId()) + " return for disable", null);
    }
}
