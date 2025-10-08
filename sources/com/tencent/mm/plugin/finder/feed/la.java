package com.tencent.mm.plugin.finder.feed;

import android.os.Bundle;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.autogen.events.FeedPostProgressEvent;
import com.tencent.mm.autogen.events.FinderTimelineRefreshEvent;
import com.tencent.mm.plugin.finder.feed.model.BaseFinderFeedLoader;
import com.tencent.mm.plugin.finder.feed.model.FinderTimelineFeedLoader;
import com.tencent.mm.plugin.finder.feed.model.internal.BaseFeedLoader;
import com.tencent.mm.plugin.finder.feed.model.internal.DataBuffer;
import com.tencent.mm.plugin.finder.feed.model.internal.IResponse;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import com.tencent.mm.plugin.finder.storage.a20;
import com.tencent.mm.plugin.finder.storage.f40;
import com.tencent.mm.plugin.finder.storage.jd0;
import com.tencent.mm.plugin.finder.ui.fragment.FinderHomeTabFragment;
import com.tencent.mm.plugin.finder.view.manager.FinderStaggeredGridLayoutManager;
import com.tencent.mm.plugin.finder.viewmodel.component.FinderHomeUIC;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.view.RefreshLoadMoreLayout;
import com.tencent.mm.view.recyclerview.WxRecyclerAdapter;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONException;
import wq4.al2;
import wq4.q04;

/* loaded from: classes2.dex */
public final class la extends t0 {

    /* renamed from: i, reason: collision with root package name */
    public final to2.l0 f101409i;

    /* renamed from: m, reason: collision with root package name */
    public final int f101410m;

    /* renamed from: n, reason: collision with root package name */
    public boolean f101411n;

    /* renamed from: o, reason: collision with root package name */
    public to2.g0 f101412o;

    /* renamed from: p, reason: collision with root package name */
    public final c75.w f101413p;

    /* renamed from: q, reason: collision with root package name */
    public final c75.w f101414q;

    /* renamed from: r, reason: collision with root package name */
    public final ConcurrentHashMap f101415r;

    /* renamed from: s, reason: collision with root package name */
    public y00.i0 f101416s;

    /* renamed from: t, reason: collision with root package name */
    public final FinderFollowFeedUIContract$Presenter$feedProgressListener$1 f101417t;

    /* renamed from: u, reason: collision with root package name */
    public final FinderFollowFeedUIContract$Presenter$autoRefreshEventListener$1 f101418u;

    /* JADX WARN: Illegal instructions before constructor call */
    /* JADX WARN: Type inference failed for: r3v2, types: [com.tencent.mm.plugin.finder.feed.FinderFollowFeedUIContract$Presenter$feedProgressListener$1] */
    /* JADX WARN: Type inference failed for: r3v3, types: [com.tencent.mm.plugin.finder.feed.FinderFollowFeedUIContract$Presenter$autoRefreshEventListener$1] */
    public la(final MMActivity context, final int i16, final int i17, final FinderHomeTabFragment finderHomeTabFragment) {
        kotlin.jvm.internal.o.g(context, "context");
        final com.tencent.mm.plugin.finder.feed.model.internal.m0 m0VarA = com.tencent.mm.plugin.finder.feed.model.internal.m0.f102154e.a(i17);
        d05.u uVar = d05.u.f207372a;
        final int i18 = !((to2.l0) uVar.e(dz0.w6.class).a(to2.l0.class)).F3(i17) ? 1 : 0;
        final al2 al2VarK3 = ((com.tencent.mm.plugin.finder.viewmodel.component.jz) uVar.c(context).a(com.tencent.mm.plugin.finder.viewmodel.component.jz.class)).K3(i17);
        super(context, 0, i16, new FinderTimelineFeedLoader(context, i17, finderHomeTabFragment, i16, m0VarA, i18, al2VarK3) { // from class: com.tencent.mm.plugin.finder.feed.FinderFollowFeedUIContract$Presenter$1
            public final /* synthetic */ int B;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                Bundle bundle;
                super(m0VarA, i18, al2VarK3, null, null, 24, null);
                this.B = i16;
                h32.c0 c0Var = this.f101779f;
                boolean z16 = false;
                if (context.getIntent().getIntExtra("KEY_TARGET_TAB_TYPE", 4) == i17) {
                    String stringExtra = context.getIntent().getStringExtra("KEY_BY_PASS_INFO");
                    context.getIntent().getIntExtra("KEY_BY_PASS_INFO_TYPE", 0);
                    int intExtra = context.getIntent().getIntExtra("KEY_SOURCE_TYPE", 0);
                    long longExtra = context.getIntent().getLongExtra("KEY_GUIDE_BAR_OBJ_ID", -1L);
                    Long lValueOf = longExtra != -1 ? Long.valueOf(longExtra) : null;
                    long longExtra2 = context.getIntent().getLongExtra("KEY_OBJECT_ID", 0L);
                    String stringExtra2 = context.getIntent().getStringExtra("KEY_OBJECT_NONCE_ID");
                    stringExtra2 = stringExtra2 == null ? "" : stringExtra2;
                    int intExtra2 = context.getIntent().getIntExtra("key_reuqest_scene", -1);
                    int intExtra3 = context.getIntent().getIntExtra("report_scene", 0);
                    c0Var.f258709b = com.tencent.mm.plugin.finder.convert.qt.f98699d == i17 ? com.tencent.mm.plugin.finder.convert.qt.f98698c : null;
                    c0Var.f258708a = lValueOf;
                    if (stringExtra != null) {
                        stringExtra = (stringExtra.length() == 0) ^ true ? stringExtra : null;
                        if (stringExtra != null) {
                            byte[] bytes = stringExtra.getBytes(wk5.c.f393260a);
                            kotlin.jvm.internal.o.f(bytes, "getBytes(...)");
                            c0Var.f258710c = new com.tencent.mm.protobuf.g(bytes, 0, bytes.length);
                        }
                    }
                    c0Var.f258713f = intExtra;
                    c0Var.f258711d = longExtra2;
                    c0Var.f258712e = stringExtra2;
                    if (intExtra3 == 15) {
                        intExtra2 = 6;
                    } else if (intExtra2 < 0) {
                        intExtra2 = 3;
                    }
                    c0Var.f258716i = intExtra2;
                    String stringExtra3 = context.getIntent().getStringExtra("FLOAT_BALL_KEY");
                    c0Var.f258717j = !(stringExtra3 == null || stringExtra3.length() == 0);
                }
                if (finderHomeTabFragment != null && (bundle = finderHomeTabFragment.f121583s) != null) {
                    z16 = bundle.getBoolean("IsFirstEnterTab", false);
                }
                c0Var.f258714g = z16;
            }

            @Override // com.tencent.mm.plugin.finder.feed.model.BaseFinderFeedLoader, com.tencent.mm.plugin.finder.feed.model.internal.BaseFeedLoader, com.tencent.mm.plugin.finder.feed.model.internal.n0
            public void onFetchDone(IResponse response) {
                kotlin.jvm.internal.o.g(response, "response");
                super.onFetchDone(response);
                if (this.B != 155) {
                    return;
                }
                a20 a20Var = a20.f118939a;
                ij0.i iVarH = oe2.p1.f319052a.h(((Number) ((o32.g) ((oh5.n) a20.f119097k8).getValue()).p()).intValue() == 0 ? oe2.o1.f319028g : oe2.o1.f319027f);
                List incrementList = response.getIncrementList();
                if (incrementList != null) {
                    Iterator it = ((ArrayList) ph5.j0.G(incrementList, BaseFinderFeed.class)).iterator();
                    while (it.hasNext()) {
                        BaseFinderFeed baseFinderFeed = (BaseFinderFeed) it.next();
                        q04 q04Var = baseFinderFeed.getFeedObject().isLiveFeed() ? (q04) ph5.n0.V(baseFinderFeed.getFeedObject().getLiveMediaList()) : (q04) ph5.n0.V(baseFinderFeed.getFeedObject().getMediaList());
                        int integer = q04Var.getInteger(2);
                        d05.u uVar2 = d05.u.f207372a;
                        if (integer == 4) {
                            String string = q04Var.getString(16);
                            if (string == null || string.length() == 0) {
                                new oe2.m1((ij0.e) ((oh5.n) ((oe2.p3) ((oe2.r4) uVar2.e(pp2.f5.class).c(oe2.r4.class))).H).getValue()).b(new oe2.l1(q04Var, f40.f119622f, null, null, 12, null), iVarH).a();
                            } else {
                                new oe2.m1((ij0.e) ((oh5.n) ((oe2.p3) ((oe2.r4) uVar2.e(pp2.f5.class).c(oe2.r4.class))).H).getValue()).b(new oe2.a4(q04Var, f40.f119621e, null, 4, null), iVarH).a();
                            }
                        } else if (q04Var.getInteger(2) == 2) {
                            new oe2.m1((ij0.e) ((oh5.n) ((oe2.p3) ((oe2.r4) uVar2.e(pp2.f5.class).c(oe2.r4.class))).H).getValue()).b(new oe2.l1(q04Var, f40.f119622f, null, null, 12, null), iVarH).a();
                        }
                    }
                }
            }
        });
        androidx.lifecycle.c1 c1VarA = uVar.e(dz0.w6.class).a(to2.l0.class);
        kotlin.jvm.internal.o.f(c1VarA, "get(...)");
        to2.l0 l0Var = (to2.l0) c1VarA;
        this.f101409i = l0Var;
        this.f101413p = new sf2.o();
        this.f101414q = new sf2.q(null, 0, 0, null, 15, null);
        this.f101415r = new ConcurrentHashMap();
        final MMActivity mMActivity = this.f103190d;
        this.f101417t = new IListener<FeedPostProgressEvent>(mMActivity) { // from class: com.tencent.mm.plugin.finder.feed.FinderFollowFeedUIContract$Presenter$feedProgressListener$1
            {
                this.__eventId = 1870727551;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                FeedPostProgressEvent event = (FeedPostProgressEvent) iEvent;
                kotlin.jvm.internal.o.g(event, "event");
                BaseFeedLoader baseFeedLoader = this.f100290d.f103191e;
                kotlin.jvm.internal.o.e(baseFeedLoader, "null cannot be cast to non-null type com.tencent.mm.plugin.finder.feed.model.BaseFinderFeedLoader");
                ((BaseFinderFeedLoader) baseFeedLoader).updateProgressByLocalId(event.f51597g.f213014a);
                return true;
            }
        };
        final MMActivity mMActivity2 = this.f103190d;
        this.f101418u = new IListener<FinderTimelineRefreshEvent>(mMActivity2) { // from class: com.tencent.mm.plugin.finder.feed.FinderFollowFeedUIContract$Presenter$autoRefreshEventListener$1
            {
                this.__eventId = 999423702;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                FinderTimelineRefreshEvent event = (FinderTimelineRefreshEvent) iEvent;
                kotlin.jvm.internal.o.g(event, "event");
                ah0.v.V(new aa(event, this.f100289d));
                return false;
            }
        };
        this.f101410m = i17;
        this.f101411n = l0Var.F3(i17);
        BaseFeedLoader baseFeedLoader = this.f103191e;
        baseFeedLoader.setInitDone(new z9(finderHomeTabFragment, baseFeedLoader, this, i17));
    }

    public final void J(String source) {
        kotlin.jvm.internal.o.g(source, "source");
        int iR = rg0.j1.u().d().r(com.tencent.mm.storage.y2.USERINFO_FINDER_TWO_FLOW_PRELOAD_NUM_INT_SYNC, 0);
        if (iR > 0) {
            com.tencent.mm.sdk.platformtools.m2.j("FinderFollowFeedUIContract.ViewCallback", "checkPreloadThreshold: source=" + source + ", set customPreloadThreshold=" + iR, null);
            j1 j1Var = this.f103192f;
            t42.l7 l7Var = j1Var != null ? (t42.l7) ((oh5.n) j1Var.f101173u).getValue() : null;
            if (l7Var == null) {
                return;
            }
            l7Var.f361076f = iR;
        }
    }

    public final String L() {
        List<E> listOfType = this.f103191e.getListOfType(BaseFinderFeed.class);
        boolean z16 = listOfType.size() == 0;
        long id6 = z16 ? 0L : ((BaseFinderFeed) listOfType.get(0)).getFeedObject().getId();
        long id7 = z16 ? 0L : ((BaseFinderFeed) listOfType.get(listOfType.size() - 1)).getFeedObject().getId();
        StringBuilder sb6 = new StringBuilder();
        sb6.append(this.f101410m);
        sb6.append('_');
        sb6.append(id6);
        sb6.append('_');
        sb6.append(id7);
        sb6.append('_');
        sb6.append(listOfType.size());
        return sb6.toString();
    }

    @Override // com.tencent.mm.plugin.finder.feed.t0
    public c75.s c() {
        j1 j1Var = this.f103192f;
        jd0 jd0VarL = j1Var != null ? j1Var.l() : null;
        kotlin.jvm.internal.o.d(jd0VarL);
        return jd0VarL.b(new ca(this));
    }

    @Override // com.tencent.mm.plugin.finder.feed.t0
    public void f() {
        j1 j1Var = this.f103192f;
        if (j1Var != null) {
            j1Var.n(this.f103191e.getDataListJustForAdapter());
        }
        J("initViewCallback");
    }

    @Override // com.tencent.mm.plugin.finder.feed.t0
    public void i() {
    }

    @Override // com.tencent.mm.plugin.finder.feed.t0
    public void k() {
        BaseFeedLoader.requestLoadMore$default(this.f103191e, false, 1, null);
    }

    @Override // com.tencent.mm.plugin.finder.feed.t0
    public void n(j1 callback) {
        RecyclerView recyclerView;
        kotlin.jvm.internal.o.g(callback, "callback");
        super.n(callback);
        d05.u uVar = d05.u.f207372a;
        this.f101412o = ((to2.l0) uVar.e(dz0.w6.class).a(to2.l0.class)).A3(this.f101410m);
        alive();
        alive();
        BaseFeedLoader baseFeedLoader = this.f103191e;
        kotlin.jvm.internal.o.e(baseFeedLoader, "null cannot be cast to non-null type com.tencent.mm.plugin.finder.feed.model.FinderTimelineFeedLoader");
        FinderTimelineFeedLoader finderTimelineFeedLoader = (FinderTimelineFeedLoader) baseFeedLoader;
        j1 j1Var = this.f103192f;
        finderTimelineFeedLoader.f101783m = new WeakReference(j1Var != null ? j1Var.getRecyclerView() : null);
        fg2.s0 s0Var = (fg2.s0) ((dc5.e) uVar.e(dc5.g.class).c(dc5.e.class));
        MMActivity mMActivity = this.f103190d;
        s0Var.A3(mMActivity);
        j1 j1Var2 = this.f103192f;
        if (j1Var2 != null && (recyclerView = j1Var2.getRecyclerView()) != null) {
            dc5.g gVar = (dc5.g) bv4.n0.c(dc5.g.class);
            List dataListJustForAdapter = baseFeedLoader.getDataListJustForAdapter();
            j1 j1Var3 = this.f103192f;
            kotlin.jvm.internal.o.d(j1Var3);
            y00.i0 i0VarDa = ((vf2.k) gVar).da(mMActivity, recyclerView, dataListJustForAdapter, j1Var3.j());
            this.f101416s = i0VarDa;
            if (i0VarDa != null) {
                ((fg2.i0) i0VarDa).e(null);
            }
        }
        BaseFeedLoader.requestInit$default(baseFeedLoader, false, 1, null);
    }

    @Override // com.tencent.mm.plugin.finder.feed.t0
    public void o(s65.q3 reason) {
        RecyclerView recyclerView;
        kotlin.jvm.internal.o.g(reason, "reason");
        ah0.v.V(new ea(reason, this));
        j1 j1Var = this.f103192f;
        if (j1Var != null && (recyclerView = j1Var.getRecyclerView()) != null) {
            recyclerView.post(new ga(this));
        }
        fk2.p1.o(fk2.p1.f230543a, this.f101410m, false, null, false, 0L, false, 28, null);
        com.tencent.mm.sdk.platformtools.m2.j("FinderFollowFeedUIContract.Presenter", "[onLoadMoreEnd] reason=" + reason, null);
        x(reason, false);
    }

    @Override // com.tencent.mm.plugin.finder.feed.t0, gj2.a
    public void onDetach() {
        super.onDetach();
        dead();
        dead();
        y00.i0 i0Var = this.f101416s;
        if (i0Var != null) {
            ((fg2.i0) i0Var).o();
        }
    }

    @Override // com.tencent.mm.plugin.finder.feed.t0
    public void onRefreshEnd(s65.q3 reason) throws JSONException {
        RecyclerView recyclerView;
        j1 j1Var;
        RefreshLoadMoreLayout refreshLoadMoreLayout;
        kotlin.jvm.internal.o.g(reason, "reason");
        fk2.f3 f3Var = (fk2.f3) bv4.n0.c(fk2.f3.class);
        MMActivity activity = this.f103190d;
        kotlin.jvm.internal.o.g(activity, "activity");
        d05.z zVar = d05.z.f207384a;
        String str = ((com.tencent.mm.plugin.finder.viewmodel.component.jz) zVar.a(activity).a(com.tencent.mm.plugin.finder.viewmodel.component.jz.class)).f126832o;
        if (str == null) {
            str = "";
        }
        f3Var.Fd(str, "EndCgi");
        com.tencent.mm.sdk.platformtools.m2.j("FinderFollowFeedUIContract.Presenter", "[onRefreshEnd] reason=" + reason, null);
        if (reason.f352595h <= 0 && (j1Var = this.f103192f) != null && (refreshLoadMoreLayout = j1Var.f101166n) != null) {
            refreshLoadMoreLayout.W(a20.f118939a.v0(), ha.f101032d);
        }
        ah0.v.V(new ea(reason, this));
        j1 j1Var2 = this.f103192f;
        if (j1Var2 != null && (recyclerView = j1Var2.getRecyclerView()) != null) {
            recyclerView.post(new ia(this));
        }
        x(reason, true);
        pp2.z8 z8VarKe = ((dz0.w6) bv4.n0.c(dz0.w6.class)).ke();
        int i16 = this.f101410m;
        if (i16 == 1) {
            z8VarKe.o0("TLRecommendTab", "onRefreshEnd");
            z8VarKe.Q("TLRecommendTab");
        } else if (i16 == 3) {
            z8VarKe.o0("TLFollow", "onRefreshEnd");
            z8VarKe.Q("TLFollow");
        } else if (i16 == 4) {
            z8VarKe.o0("finder_tl_hot_tab", "onRefreshEnd");
            z8VarKe.Q("finder_tl_hot_tab");
        }
        DataBuffer<T> dataListJustForAdapter = this.f103191e.getDataListJustForAdapter();
        boolean z16 = dataListJustForAdapter.size() > 0 && ((sf2.j5) dataListJustForAdapter.get(0)).h() == 2;
        y00.i0 i0Var = this.f101416s;
        if (i0Var != null) {
            ((fg2.i0) i0Var).g();
        }
        fk2.p1.o(fk2.p1.f230543a, this.f101410m, false, ((com.tencent.mm.plugin.finder.viewmodel.component.jz) zVar.a(activity).a(com.tencent.mm.plugin.finder.viewmodel.component.jz.class)).J3(), z16, 0L, false, 16, null);
        J("onRefreshEnd");
        FinderHomeUIC finderHomeUIC = (FinderHomeUIC) zVar.a(activity).e(FinderHomeUIC.class);
        if (finderHomeUIC != null) {
            finderHomeUIC.J3();
        }
    }

    @Override // com.tencent.mm.plugin.finder.feed.t0
    public void r() {
        fk2.p1.f230543a.c();
        y00.i0 i0Var = this.f101416s;
        if (i0Var != null) {
            y00.i0.a(i0Var, null, 1, null);
        }
    }

    @Override // com.tencent.mm.plugin.finder.feed.t0
    public void s() throws JSONException {
        com.tencent.mm.plugin.finder.assist.m5.f96902a.a();
        if (this.f101410m == 3) {
            if (!((rj2.p) ((w00.e) bv4.n0.c(w00.e.class))).Ta()) {
                com.tencent.mm.plugin.finder.assist.i8.f96776a.a(this.f103190d, this.f103191e);
            }
            ah0.v.V(new ea(null, this));
        }
        y00.i0 i0Var = this.f101416s;
        if (i0Var != null) {
            ((fg2.i0) i0Var).g();
        }
    }

    @Override // com.tencent.mm.plugin.finder.feed.t0
    public void t() {
        c75.c cVar;
        ArrayList arrayList = new ArrayList();
        BaseFeedLoader baseFeedLoader = this.f103191e;
        List<E> listOfType = baseFeedLoader.getListOfType(BaseFinderFeed.class);
        List listD = j42.a0.d(baseFeedLoader.getDataList().getBuffer(), BaseFinderFeed.class);
        StringBuilder sb6 = new StringBuilder("[requestRefresh] tabType=");
        int i16 = this.f101410m;
        sb6.append(i16);
        sb6.append(", dataList=");
        sb6.append(listOfType.size());
        sb6.append(" buffer=");
        sb6.append(((ArrayList) listD).size());
        com.tencent.mm.sdk.platformtools.m2.j("FinderFollowFeedUIContract.Presenter", sb6.toString(), null);
        listOfType.addAll(listD);
        arrayList.addAll(j42.u.b(listOfType, i16));
        j1 j1Var = this.f103192f;
        RecyclerView recyclerView = j1Var != null ? j1Var.getRecyclerView() : null;
        RecyclerView.LayoutManager layoutManager = recyclerView != null ? recyclerView.getLayoutManager() : null;
        FinderStaggeredGridLayoutManager finderStaggeredGridLayoutManager = layoutManager instanceof FinderStaggeredGridLayoutManager ? (FinderStaggeredGridLayoutManager) layoutManager : null;
        if (finderStaggeredGridLayoutManager == null) {
            return;
        }
        int i17 = finderStaggeredGridLayoutManager.f7602d;
        int[] iArr = new int[i17];
        int[] iArr2 = new int[i17];
        finderStaggeredGridLayoutManager.u(iArr);
        finderStaggeredGridLayoutManager.v(iArr2);
        int i18 = iArr[0];
        int i19 = iArr2[finderStaggeredGridLayoutManager.f7602d - 1];
        if (i18 <= i19) {
            while (true) {
                androidx.recyclerview.widget.h3 h3VarP0 = recyclerView.p0(i18, false);
                c75.s0 s0Var = h3VarP0 instanceof c75.s0 ? (c75.s0) h3VarP0 : null;
                if (s0Var != null && (cVar = (c75.c) s0Var.f20435i) != null) {
                    ah0.v.a0(arrayList, new ja(cVar));
                }
                if (i18 == i19) {
                    break;
                } else {
                    i18++;
                }
            }
        }
        StringBuilder sb7 = new StringBuilder("[requestRefresh] tabType=");
        sb7.append(i16);
        sb7.append(", unreadList=");
        sb7.append(arrayList.size());
        sb7.append(" first=");
        BaseFinderFeed baseFinderFeed = (BaseFinderFeed) ph5.n0.i0(arrayList);
        sb7.append(ah0.v.t(baseFinderFeed != null ? baseFinderFeed.getItemId() : 0L));
        sb7.append(" isFirstLoad=");
        kotlin.jvm.internal.o.e(baseFeedLoader, "null cannot be cast to non-null type com.tencent.mm.plugin.finder.feed.model.FinderTimelineFeedLoader");
        sb7.append(((FinderTimelineFeedLoader) baseFeedLoader).f101778e);
        com.tencent.mm.sdk.platformtools.m2.j("FinderFollowFeedUIContract.Presenter", sb7.toString(), null);
        if (((FinderTimelineFeedLoader) baseFeedLoader).f101778e == 0) {
            ((dz0.w6) bv4.n0.c(dz0.w6.class)).ke();
            ((to2.g1) d05.u.f207372a.e(dz0.w6.class).a(to2.g1.class)).f366231e.add(com.tencent.mm.plugin.finder.extension.reddot.l9.a(i16));
        }
        ah0.v.J(null, new ka(this, arrayList));
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0042  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean v(boolean r23, boolean r24) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 387
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.feed.la.v(boolean, boolean):boolean");
    }

    public final void x(s65.q3 q3Var, boolean z16) {
        RecyclerView recyclerView;
        j1 j1Var = this.f103192f;
        androidx.recyclerview.widget.c2 adapter = (j1Var == null || (recyclerView = j1Var.getRecyclerView()) == null) ? null : recyclerView.getAdapter();
        WxRecyclerAdapter wxRecyclerAdapter = adapter instanceof WxRecyclerAdapter ? (WxRecyclerAdapter) adapter : null;
        boolean z17 = (wxRecyclerAdapter != null ? wxRecyclerAdapter.v() : 0) <= 0;
        a20 a20Var = a20.f118939a;
        if (z17 || q3Var == null) {
            return;
        }
        if (!z17 && !q3Var.f352593f) {
            ah0.v.V(new fa(wxRecyclerAdapter, this));
            this.f101415r.put(L(), q3Var);
            return;
        }
        if (!z16 || wxRecyclerAdapter == null) {
            return;
        }
        c75.w info = this.f101413p;
        kotlin.jvm.internal.o.g(info, "info");
        if (wxRecyclerAdapter.f20414m.contains(info)) {
            c75.n0.d0(wxRecyclerAdapter, ((sf2.o) info).hashCode(), false, 2, null);
        }
        j1 j1Var2 = this.f103192f;
        RefreshLoadMoreLayout refreshLoadMoreLayout = j1Var2 != null ? j1Var2.f101166n : null;
        if (refreshLoadMoreLayout == null) {
            return;
        }
        refreshLoadMoreLayout.setEnableLoadMore(true);
    }
}
