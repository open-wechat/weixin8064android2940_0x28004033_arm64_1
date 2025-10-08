package com.tencent.mm.plugin.finder.feed;

import android.os.Bundle;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.FeedPostProgressEvent;
import com.tencent.mm.autogen.events.FinderCommentChangeEvent;
import com.tencent.mm.autogen.events.FinderPersonalizedUpdateEvent;
import com.tencent.mm.autogen.events.FinderStreamReRankEvent;
import com.tencent.mm.autogen.events.FinderTimelineRefreshEvent;
import com.tencent.mm.autogen.events.LiveFeedRemoveEvent;
import com.tencent.mm.autogen.events.LiveNotInterestedExposeEvent;
import com.tencent.mm.autogen.events.TestPreloadPreviewNotifyEvent;
import com.tencent.mm.plugin.finder.feed.model.FinderTimelineFeedLoader;
import com.tencent.mm.plugin.finder.feed.model.internal.DataBuffer;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import com.tencent.mm.plugin.finder.preload.tabPreload.FinderStreamTabPreloadCore;
import com.tencent.mm.plugin.finder.storage.FinderItem;
import com.tencent.mm.plugin.finder.storage.a20;
import com.tencent.mm.plugin.finder.storage.kd0;
import com.tencent.mm.plugin.finder.ui.fragment.FinderHomeTabFragment;
import com.tencent.mm.plugin.finder.video.FinderThumbPlayerProxy;
import com.tencent.mm.plugin.finder.video.FinderVideoLayout;
import com.tencent.mm.plugin.finder.view.ContactUninterestEventListener;
import com.tencent.mm.plugin.finder.view.FinderExposeChangedEventListener;
import com.tencent.mm.plugin.finder.view.FinderLikeDrawer;
import com.tencent.mm.plugin.finder.view.manager.FinderLinearLayoutManager;
import com.tencent.mm.plugin.finder.viewmodel.component.FinderSpeedControlUIC;
import com.tencent.mm.plugin.finder.viewmodel.component.j70;
import com.tencent.mm.protocal.protobuf.FinderObject;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.view.RefreshLoadMoreLayout;
import com.tencent.mm.view.recyclerview.WxRecyclerAdapter;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.CopyOnWriteArraySet;
import org.chromium.net.NetError;
import org.json.JSONException;
import wq4.al2;
import wq4.to2;
import wq4.ud2;
import wq4.vo2;
import wq4.yo2;

/* loaded from: classes2.dex */
public final class yx extends h42.d implements nr, c65.b {
    public static final ru E1 = new ru(null);
    public static final ConcurrentHashMap F1 = new ConcurrentHashMap();
    public static final CopyOnWriteArrayList G1 = new CopyOnWriteArrayList();
    public final oh5.g A;
    public final FinderTimelinePresenter$feedProgressListener$1 A1;
    public final oh5.g B;
    public List B1;
    public final FinderTimelineFeedLoader C;
    public vo2 C1;
    public final oh5.g D;
    public com.tencent.mm.protobuf.g D1;
    public final androidx.recyclerview.widget.v2 E;
    public final xm2.j7 F;
    public final s65.q1 G;
    public ContactUninterestEventListener H;
    public final oh5.g I;

    /* renamed from: J */
    public final oh5.g f105313J;
    public final FinderTimelinePresenter$commentChangeEventListener$1 K;
    public final FinderTimelinePresenter$autoRefreshEventListener$1 L;
    public final FinderTimelinePresenter$liveFeedRemoveEventListener$1 M;
    public final FinderTimelinePresenter$finderStreamReRankEventListener$1 N;
    public IListener P;
    public final FinderTimelinePresenter$finderPersonalizedUpdateEventListener$1 Q;
    public final oh5.g R;
    public boolean S;
    public final String T;
    public final oh5.g U;
    public boolean V;
    public boolean W;
    public boolean X;
    public final FinderTimelinePresenter$feedExposeInfoChangeListener$1 Y;
    public final sf2.r Z;

    /* renamed from: g */
    public final MMActivity f105314g;

    /* renamed from: h */
    public final FinderHomeTabFragment f105315h;

    /* renamed from: i */
    public final CopyOnWriteArraySet f105316i;

    /* renamed from: l1 */
    public final ConcurrentLinkedQueue f105317l1;

    /* renamed from: m */
    public or f105318m;

    /* renamed from: n */
    public final to2.l0 f105319n;

    /* renamed from: o */
    public to2.g0 f105320o;

    /* renamed from: p */
    public final int f105321p;

    /* renamed from: p0 */
    public final sf2.s f105322p0;

    /* renamed from: p1 */
    public final sf2.y1 f105323p1;

    /* renamed from: q */
    public boolean f105324q;

    /* renamed from: q1 */
    public boolean f105325q1;

    /* renamed from: r */
    public final qo4.w1 f105326r;

    /* renamed from: r1 */
    public Integer f105327r1;

    /* renamed from: s */
    public boolean f105328s;

    /* renamed from: s1 */
    public boolean f105329s1;

    /* renamed from: t */
    public op4.e f105330t;

    /* renamed from: t1 */
    public boolean f105331t1;

    /* renamed from: u */
    public IListener f105332u;

    /* renamed from: u1 */
    public long f105333u1;

    /* renamed from: v */
    public IListener f105334v;

    /* renamed from: v1 */
    public int f105335v1;

    /* renamed from: w */
    public final oh5.g f105336w;

    /* renamed from: w1 */
    public int f105337w1;

    /* renamed from: x */
    public final oh5.g f105338x;

    /* renamed from: x0 */
    public final c75.w f105339x0;

    /* renamed from: x1 */
    public int f105340x1;

    /* renamed from: y */
    public final oh5.g f105341y;

    /* renamed from: y0 */
    public final c75.w f105342y0;

    /* renamed from: y1 */
    public long f105343y1;

    /* renamed from: z */
    public final oh5.g f105344z;

    /* renamed from: z1 */
    public long f105345z1;

    /* JADX WARN: Type inference failed for: r2v17, types: [com.tencent.mm.plugin.finder.feed.FinderTimelinePresenter$feedExposeInfoChangeListener$1] */
    /* JADX WARN: Type inference failed for: r2v23, types: [com.tencent.mm.plugin.finder.feed.FinderTimelinePresenter$feedProgressListener$1] */
    /* JADX WARN: Type inference failed for: r2v4, types: [com.tencent.mm.plugin.finder.feed.FinderTimelinePresenter$commentChangeEventListener$1] */
    /* JADX WARN: Type inference failed for: r2v5, types: [com.tencent.mm.plugin.finder.feed.FinderTimelinePresenter$autoRefreshEventListener$1] */
    /* JADX WARN: Type inference failed for: r2v6, types: [com.tencent.mm.plugin.finder.feed.FinderTimelinePresenter$liveFeedRemoveEventListener$1] */
    /* JADX WARN: Type inference failed for: r2v7, types: [com.tencent.mm.plugin.finder.feed.FinderTimelinePresenter$finderStreamReRankEventListener$1] */
    /* JADX WARN: Type inference failed for: r2v8, types: [com.tencent.mm.plugin.finder.feed.FinderTimelinePresenter$finderPersonalizedUpdateEventListener$1] */
    public yx(MMActivity context, FinderHomeTabFragment finderHomeTabFragment, com.tencent.mm.protobuf.g gVar) {
        boolean z16;
        boolean z17;
        Bundle bundle;
        Bundle bundle2;
        Bundle bundle3;
        kotlin.jvm.internal.o.g(context, "context");
        this.f105314g = context;
        this.f105315h = finderHomeTabFragment;
        this.f105316i = new CopyOnWriteArraySet();
        d05.u uVar = d05.u.f207372a;
        androidx.lifecycle.c1 c1VarA = uVar.e(dz0.w6.class).a(to2.l0.class);
        kotlin.jvm.internal.o.f(c1VarA, "get(...)");
        to2.l0 l0Var = (to2.l0) c1VarA;
        this.f105319n = l0Var;
        boolean z18 = false;
        int i16 = finderHomeTabFragment != null ? finderHomeTabFragment.f121580p : 0;
        this.f105321p = i16;
        if (l0Var.F3(i16) && !context.getIntent().getBooleanExtra("KEY_FORCE_NOT_REFRESH_FIRST_TIME", false)) {
            z18 = true;
        }
        this.f105324q = z18;
        ((com.tencent.mm.pluginsdk.forward.m) ((qo4.w1) bv4.n0.c(qo4.w1.class))).getClass();
        this.f105326r = new com.tencent.mm.pluginsdk.forward.m();
        oh5.g gVarA = oh5.h.a(new hw(this));
        oh5.g gVarA2 = oh5.h.a(new xu(this));
        oh5.g gVarA3 = oh5.h.a(new vx(this));
        oh5.g gVarA4 = oh5.h.a(new yu(this));
        oh5.g gVarA5 = oh5.h.a(new ux(this));
        this.f105336w = oh5.h.a(new nw(this));
        oh5.g gVarA6 = oh5.h.a(new mw(this));
        this.f105338x = gVarA6;
        this.f105341y = oh5.h.a(new kw(this));
        this.f105344z = oh5.h.a(new jw(this));
        this.A = oh5.h.a(wx.f105169d);
        oh5.g gVarA7 = oh5.h.a(new qx(this));
        oh5.g gVarA8 = oh5.h.a(new px(this));
        this.B = oh5.h.a(gv.f100986d);
        FinderTimelineFeedLoader finderTimelineFeedLoader = new FinderTimelineFeedLoader(com.tencent.mm.plugin.finder.feed.model.internal.m0.f102154e.a(i16), !this.f105324q ? 1 : 0, ((com.tencent.mm.plugin.finder.viewmodel.component.jz) uVar.c(context).a(com.tencent.mm.plugin.finder.viewmodel.component.jz.class)).K3(i16), null, new hv(this), 8, null);
        Integer num = (Integer) ((oh5.n) gVarA3).getValue();
        h32.c0 c0Var = finderTimelineFeedLoader.f101779f;
        if (num != null && num.intValue() == i16) {
            c0Var.f258709b = gVar;
            c0Var.f258708a = (Long) ((oh5.n) gVarA).getValue();
            String str = (String) ((oh5.n) gVarA2).getValue();
            if (str != null) {
                str = (str.length() == 0) ^ true ? str : null;
                if (str != null) {
                    byte[] bytes = str.getBytes(wk5.c.f393260a);
                    kotlin.jvm.internal.o.f(bytes, "getBytes(...)");
                    c0Var.f258710c = new com.tencent.mm.protobuf.g(bytes, 0, bytes.length);
                }
            }
            c0Var.f258713f = ((Number) ((oh5.n) gVarA5).getValue()).intValue();
            c0Var.f258711d = I0();
            String str2 = (String) ((oh5.n) gVarA6).getValue();
            kotlin.jvm.internal.o.g(str2, "<set-?>");
            c0Var.f258712e = str2;
            if (M0() && i16 == 4) {
                c0Var.f258715h = 1;
            }
            c0Var.f258716i = ((Number) ((oh5.n) gVarA8).getValue()).intValue() == 15 ? 6 : ((Number) ((oh5.n) gVarA7).getValue()).intValue() < 0 ? 3 : ((Number) ((oh5.n) gVarA7).getValue()).intValue();
            String stringExtra = context.getIntent().getStringExtra("FLOAT_BALL_KEY");
            c0Var.f258717j = !(stringExtra == null || stringExtra.length() == 0);
        }
        if (finderHomeTabFragment == null || (bundle3 = finderHomeTabFragment.f121583s) == null) {
            z16 = false;
            z17 = false;
        } else {
            z16 = false;
            z17 = bundle3.getBoolean("IsFirstEnterTab", false);
        }
        c0Var.f258714g = z17;
        if (finderHomeTabFragment != null && (bundle2 = finderHomeTabFragment.f121583s) != null) {
            z16 = bundle2.getBoolean("shouldSilentLoading", z16);
        }
        c0Var.f258718k = z16;
        int i17 = -1;
        if (finderHomeTabFragment != null && (bundle = finderHomeTabFragment.f121583s) != null) {
            i17 = bundle.getInt("showUnreadCacheFeedTabType", -1);
        }
        HashSet hashSet = c0Var.f258719l;
        if (i17 > 0) {
            hashSet.add(Integer.valueOf(i17));
        }
        com.tencent.mm.sdk.platformtools.m2.j(finderTimelineFeedLoader.getF116508d(), "tabType=" + i16 + " requestArgs(" + c0Var.hashCode() + "): isFirstEnterFetch=" + c0Var.f258714g + " showUnreadCacheFeed=" + c0Var.f258718k + " showUnreadCacheFeedAtTabTypes=" + hashSet, null);
        finderTimelineFeedLoader.setInitDone(new mv(this, finderTimelineFeedLoader));
        this.C = finderTimelineFeedLoader;
        this.D = oh5.h.a(new jx(this));
        this.E = ((to2.d1) uVar.c(context).a(to2.d1.class)).f366188e;
        this.F = new xm2.j7(i16);
        this.I = oh5.h.a(new fv(this));
        this.f105313J = oh5.h.a(new nv(this));
        final com.tencent.mm.app.b0 b0Var = com.tencent.mm.app.b0.f50648d;
        this.K = new IListener<FinderCommentChangeEvent>(b0Var) { // from class: com.tencent.mm.plugin.finder.feed.FinderTimelinePresenter$commentChangeEventListener$1
            {
                this.__eventId = 449554913;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                gl.s3 s3Var;
                gl.s3 s3Var2;
                FinderCommentChangeEvent event = (FinderCommentChangeEvent) iEvent;
                kotlin.jvm.internal.o.g(event, "event");
                yx yxVar = this.f100315d;
                if (1 == yxVar.f105321p) {
                    dl.va vaVar = event.f51611g;
                    if ((vaVar == null || (s3Var2 = vaVar.f214346d) == null || s3Var2.field_state != -1) ? false : true) {
                        ah0.v.J(null, new dv(yxVar));
                        if (vaVar != null && vaVar.f214345c == kd0.Q) {
                            Iterator it = yxVar.f105317l1.iterator();
                            while (it.hasNext()) {
                                sf2.p pVar = (sf2.p) it.next();
                                if (vaVar != null && pVar.f355512d == vaVar.f214343a) {
                                    pVar.f355514f = (vaVar == null || (s3Var = vaVar.f214346d) == null) ? 0 : s3Var.field_canRemove;
                                }
                            }
                            ah0.v.V(new ev(yxVar));
                        }
                    }
                }
                return false;
            }
        };
        this.L = new IListener<FinderTimelineRefreshEvent>(b0Var) { // from class: com.tencent.mm.plugin.finder.feed.FinderTimelinePresenter$autoRefreshEventListener$1
            {
                this.__eventId = 999423702;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                FinderTimelineRefreshEvent event = (FinderTimelineRefreshEvent) iEvent;
                kotlin.jvm.internal.o.g(event, "event");
                ah0.v.V(new su(event, this.f100314d));
                return false;
            }
        };
        this.M = new IListener<LiveFeedRemoveEvent>(b0Var) { // from class: com.tencent.mm.plugin.finder.feed.FinderTimelinePresenter$liveFeedRemoveEventListener$1
            {
                this.__eventId = 1477379388;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                RecyclerView recyclerView;
                LiveFeedRemoveEvent event = (LiveFeedRemoveEvent) iEvent;
                kotlin.jvm.internal.o.g(event, "event");
                dl.xi xiVar = event.f51820g;
                boolean z19 = xiVar.f214580b;
                long j16 = xiVar.f214579a;
                yx yxVar = this.f100321d;
                or orVar = yxVar.f105318m;
                if (orVar == null || (recyclerView = ((gz) orVar).getRecyclerView()) == null) {
                    return false;
                }
                if (z19) {
                    yxVar.W0(recyclerView);
                }
                recyclerView.postDelayed(new ox(yxVar, j16), 500L);
                return false;
            }
        };
        this.N = new IListener<FinderStreamReRankEvent>(b0Var) { // from class: com.tencent.mm.plugin.finder.feed.FinderTimelinePresenter$finderStreamReRankEventListener$1
            {
                this.__eventId = 760048005;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                FinderStreamReRankEvent event = (FinderStreamReRankEvent) iEvent;
                kotlin.jvm.internal.o.g(event, "event");
                yx yxVar = this.f100320d;
                if (yxVar.f105321p != 4) {
                    return false;
                }
                ah0.v.V(new pv(yxVar, event));
                return false;
            }
        };
        this.Q = new IListener<FinderPersonalizedUpdateEvent>(b0Var) { // from class: com.tencent.mm.plugin.finder.feed.FinderTimelinePresenter$finderPersonalizedUpdateEventListener$1
            {
                this.__eventId = -270597589;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                FinderPersonalizedUpdateEvent event = (FinderPersonalizedUpdateEvent) iEvent;
                kotlin.jvm.internal.o.g(event, "event");
                ah0.v.V(new ov(this.f100319d));
                return false;
            }
        };
        this.R = oh5.h.a(new sx(this));
        this.T = "Finder.TimelinePresenter#" + i16;
        this.G = new qu(this);
        this.U = oh5.h.a(new xx(this));
        this.V = true;
        this.W = true;
        this.Y = new FinderExposeChangedEventListener() { // from class: com.tencent.mm.plugin.finder.feed.FinderTimelinePresenter$feedExposeInfoChangeListener$1

            /* renamed from: d, reason: collision with root package name */
            public final String f100316d;

            {
                this.f100316d = this.f100317e.T;
            }

            @Override // com.tencent.mm.plugin.finder.view.FinderExposeChangedEventListener
            public FinderItem d(long j16) {
                RecyclerView recyclerView;
                yx yxVar = this.f100317e;
                or orVar = yxVar.f105318m;
                if (orVar == null || (recyclerView = ((gz) orVar).getRecyclerView()) == null) {
                    return null;
                }
                androidx.recyclerview.widget.c2 adapter = recyclerView.getAdapter();
                kotlin.jvm.internal.o.e(adapter, "null cannot be cast to non-null type com.tencent.mm.view.recyclerview.RecyclerViewAdapterEx<@[FlexibleNullability] androidx.recyclerview.widget.RecyclerView.ViewHolder?>");
                androidx.recyclerview.widget.h3 h3VarV = c75.n0.V((c75.n0) adapter, j16, false, 2, null);
                if (h3VarV == null) {
                    return null;
                }
                int adapterPosition = h3VarV.getAdapterPosition();
                androidx.recyclerview.widget.c2 adapter2 = recyclerView.getAdapter();
                kotlin.jvm.internal.o.e(adapter2, "null cannot be cast to non-null type com.tencent.mm.view.recyclerview.RecyclerViewAdapterEx<@[FlexibleNullability] androidx.recyclerview.widget.RecyclerView.ViewHolder?>");
                sf2.j5 j5Var = (sf2.j5) yxVar.C.safeGet(adapterPosition - ((c75.n0) adapter2).X());
                if (j5Var instanceof BaseFinderFeed) {
                    return ((BaseFinderFeed) j5Var).getFeedObject();
                }
                return null;
            }

            @Override // com.tencent.mm.plugin.finder.view.FinderExposeChangedEventListener
            /* renamed from: e, reason: from getter */
            public String getF100316d() {
                return this.f100316d;
            }

            @Override // com.tencent.mm.plugin.finder.view.FinderExposeChangedEventListener
            public void f(long j16, ud2 ud2Var) {
                RecyclerView recyclerView;
                or orVar = this.f100317e.f105318m;
                if (orVar == null || (recyclerView = ((gz) orVar).getRecyclerView()) == null) {
                    return;
                }
                androidx.recyclerview.widget.c2 adapter = recyclerView.getAdapter();
                kotlin.jvm.internal.o.e(adapter, "null cannot be cast to non-null type com.tencent.mm.view.recyclerview.RecyclerViewAdapterEx<@[FlexibleNullability] androidx.recyclerview.widget.RecyclerView.ViewHolder?>");
                androidx.recyclerview.widget.h3 h3VarV = c75.n0.V((c75.n0) adapter, j16, false, 2, null);
                if (h3VarV != null) {
                    int adapterPosition = h3VarV.getAdapterPosition();
                    androidx.recyclerview.widget.c2 adapter2 = recyclerView.getAdapter();
                    if (adapter2 != null) {
                        adapter2.notifyItemChanged(adapterPosition, new oh5.l(1, ud2Var));
                    }
                }
            }
        };
        sf2.r rVar = new sf2.r();
        this.Z = rVar;
        sf2.s4 s4Var = new sf2.s4();
        this.f105322p0 = new sf2.s();
        this.f105339x0 = new sf2.q(null, 0, 0, null, 15, null);
        this.f105342y0 = new sf2.o();
        ConcurrentLinkedQueue concurrentLinkedQueue = new ConcurrentLinkedQueue();
        this.f105317l1 = concurrentLinkedQueue;
        this.f105323p1 = new sf2.y1(rVar, s4Var, concurrentLinkedQueue, null, null, null, 56, null);
        this.f105329s1 = true;
        this.A1 = new IListener<FeedPostProgressEvent>(b0Var) { // from class: com.tencent.mm.plugin.finder.feed.FinderTimelinePresenter$feedProgressListener$1
            {
                this.__eventId = 1870727551;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                FeedPostProgressEvent event = (FeedPostProgressEvent) iEvent;
                kotlin.jvm.internal.o.g(event, "event");
                this.f100318d.C.updateProgressByLocalId(event.f51597g.f213014a);
                return true;
            }
        };
    }

    /* JADX WARN: Removed duplicated region for block: B:86:0x0091  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final int Q0(java.util.List r9, java.util.List r10) {
        /*
            Method dump skipped, instructions count: 280
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.feed.yx.Q0(java.util.List, java.util.List):int");
    }

    public static final String R0(to2 to2Var) {
        return "[" + ah0.v.t(to2Var.getLong(0)) + ' ' + j42.i0.l((FinderObject) to2Var.getCustom(1));
    }

    public static final void r0(yx yxVar, BaseFinderFeed baseFinderFeed, tw4.g4 g4Var, com.tencent.mm.ui.widget.dialog.i1 i1Var, c75.s0 s0Var) {
        String string;
        RecyclerView recyclerView;
        FinderObject feedObject;
        com.tencent.mm.plugin.finder.assist.v4 v4Var = com.tencent.mm.plugin.finder.assist.v4.f97129a;
        MMActivity mMActivity = yxVar.f105314g;
        v4Var.j(mMActivity, g4Var, baseFinderFeed);
        v4Var.r(mMActivity, g4Var, baseFinderFeed);
        v4Var.o(mMActivity, g4Var, baseFinderFeed);
        FinderItem feedObject2 = baseFinderFeed.getFeedObject();
        if (!((feedObject2 == null || (feedObject = feedObject2.getFeedObject()) == null) ? false : j42.i0.q(feedObject)) && baseFinderFeed.h() == 4) {
            FinderVideoLayout finderVideoLayout = (FinderVideoLayout) s0Var.n(R.id.e_k);
            if ((finderVideoLayout != null ? finderVideoLayout.getVideoView() : null) instanceof FinderThumbPlayerProxy) {
                or orVar = yxVar.f105318m;
                if (orVar == null || (recyclerView = ((gz) orVar).getRecyclerView()) == null) {
                    string = mMActivity.getString(R.string.gue);
                    kotlin.jvm.internal.o.f(string, "getString(...)");
                } else {
                    string = FinderSpeedControlUIC.B.b(recyclerView);
                }
                g4Var.g(116, string, R.raw.icons_outlined_play_control_2);
            }
        }
        v4Var.x(yxVar.f105314g, baseFinderFeed, g4Var, i1Var, 200);
    }

    public static final void s0(yx yxVar, BaseFinderFeed baseFinderFeed, tw4.g4 g4Var) {
        Object next;
        yxVar.getClass();
        if (baseFinderFeed instanceof sf2.f1) {
            List list = g4Var.f367632d;
            kotlin.jvm.internal.o.f(list, "getItemList(...)");
            Iterator it = ((ArrayList) list).iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                } else {
                    next = it.next();
                    if (((MenuItem) next).getItemId() == 99) {
                        break;
                    }
                }
            }
            if (next != null) {
                LiveNotInterestedExposeEvent liveNotInterestedExposeEvent = new LiveNotInterestedExposeEvent();
                liveNotInterestedExposeEvent.f51822g.f214745a = baseFinderFeed.getItemId();
                liveNotInterestedExposeEvent.e();
            }
        }
    }

    public static final void t0(yx yxVar, String str) {
        yxVar.getClass();
        ArrayList arrayList = new ArrayList();
        DataBuffer<T> dataList = yxVar.C.getDataList();
        long j16 = yxVar.f105343y1;
        Iterator it = dataList.iterator();
        int i16 = -1;
        int i17 = 0;
        while (it.hasNext()) {
            Object next = it.next();
            int i18 = i17 + 1;
            if (i17 < 0) {
                ph5.c0.p();
                throw null;
            }
            sf2.j5 j5Var = (sf2.j5) next;
            if (j5Var instanceof BaseFinderFeed) {
                if (i16 != -1 && kotlin.jvm.internal.o.b(((BaseFinderFeed) j5Var).getFeedObject().getUserName(), str)) {
                    arrayList.add(j5Var);
                }
                if (((BaseFinderFeed) j5Var).getFeedObject().getId() == j16) {
                    i16 = i17;
                }
            }
            i17 = i18;
        }
        com.tencent.mm.sdk.platformtools.m2.j(yxVar.T, "removeUnFollow currentId " + j16 + " findIndex " + i16 + " size " + arrayList.size(), null);
        if (!(!arrayList.isEmpty()) || i16 == -1) {
            return;
        }
        int i19 = i16 + 1;
        List listSubList = dataList.subList(i19, dataList.size());
        kotlin.jvm.internal.o.f(listSubList, "subList(...)");
        ArrayList arrayList2 = new ArrayList();
        Iterator it5 = dataList.iterator();
        while (it5.hasNext()) {
            Object next2 = it5.next();
            sf2.j5 j5Var2 = (sf2.j5) next2;
            if (((j5Var2 instanceof BaseFinderFeed) && kotlin.jvm.internal.o.b(((BaseFinderFeed) j5Var2).getFeedObject().getUserName(), str)) ? false : true) {
                arrayList2.add(next2);
            }
        }
        int size = listSubList.size();
        listSubList.clear();
        c75.n0 n0VarC0 = yxVar.C0();
        if (n0VarC0 != null) {
            n0VarC0.notifyItemRangeRemoved(i19, size);
        }
        dataList.addAll(arrayList2);
        c75.n0 n0VarC02 = yxVar.C0();
        if (n0VarC02 != null) {
            n0VarC02.notifyItemRangeInserted(i19, arrayList2.size());
        }
    }

    public final void A0(bj2.k kVar, boolean z16, String str) {
        long jI0 = I0();
        kVar.getClass();
        cl2.k.f24702a.l(jI0);
        or orVar = this.f105318m;
        if (orVar != null) {
            ((gz) orVar).l(true);
        }
        ix ixVar = new ix(this);
        com.tencent.mm.sdk.platformtools.m2.j(this.T, "load share feed no hit cache objectId=" + I0() + " isMegaVideo=" + z16 + " username=" + str, null);
        long jI02 = I0();
        String str2 = (String) ((oh5.n) this.f105338x).getValue();
        MMActivity context = this.f105314g;
        kotlin.jvm.internal.o.g(context, "context");
        d05.z zVar = d05.z.f207384a;
        com.tencent.mm.plugin.finder.viewmodel.component.jz jzVar = (com.tencent.mm.plugin.finder.viewmodel.component.jz) zVar.a(context).a(com.tencent.mm.plugin.finder.viewmodel.component.jz.class);
        int i16 = jzVar != null ? jzVar.f126830m : 0;
        com.tencent.mm.plugin.finder.viewmodel.component.jz jzVar2 = (com.tencent.mm.plugin.finder.viewmodel.component.jz) zVar.a(context).a(com.tencent.mm.plugin.finder.viewmodel.component.jz.class);
        kVar.D3(jI02, str2, i16, jzVar2 != null ? jzVar2.J3() : null, z16, str, ixVar, 6);
    }

    public final String B0() {
        List<E> listOfType = this.C.getListOfType(BaseFinderFeed.class);
        boolean z16 = listOfType.size() == 0;
        long id6 = z16 ? 0L : ((BaseFinderFeed) listOfType.get(0)).getFeedObject().getId();
        long id7 = z16 ? 0L : ((BaseFinderFeed) listOfType.get(listOfType.size() - 1)).getFeedObject().getId();
        StringBuilder sb6 = new StringBuilder();
        sb6.append(this.f105321p);
        sb6.append('_');
        sb6.append(id6);
        sb6.append('_');
        sb6.append(id7);
        sb6.append('_');
        sb6.append(listOfType.size());
        return sb6.toString();
    }

    public final c75.n0 C0() {
        RecyclerView recyclerView;
        or orVar = this.f105318m;
        androidx.recyclerview.widget.c2 adapter = (orVar == null || (recyclerView = ((gz) orVar).getRecyclerView()) == null) ? null : recyclerView.getAdapter();
        if (adapter instanceof c75.n0) {
            return (c75.n0) adapter;
        }
        return null;
    }

    public String D0() {
        MMActivity activity = this.f105314g;
        kotlin.jvm.internal.o.g(activity, "activity");
        String str = ((com.tencent.mm.plugin.finder.viewmodel.component.jz) d05.z.f207384a.a(activity).a(com.tencent.mm.plugin.finder.viewmodel.component.jz.class)).f126832o;
        return str == null ? "" : str;
    }

    public final boolean E0() {
        return ((Boolean) this.f105344z.getValue()).booleanValue();
    }

    public final int F0() {
        c75.n0 n0VarC0 = C0();
        if (n0VarC0 != null) {
            return n0VarC0.getItemCount() - n0VarC0.X();
        }
        return 0;
    }

    @Override // com.tencent.mm.plugin.finder.feed.j8
    /* renamed from: F1 */
    public xm2.j7 getP() {
        return this.F;
    }

    @Override // com.tencent.mm.plugin.finder.feed.j8
    public tw4.s4 F2(com.tencent.mm.ui.widget.dialog.i1 bottomSheet, BaseFinderFeed feed, int i16, c75.s0 holder) {
        kotlin.jvm.internal.o.g(bottomSheet, "bottomSheet");
        kotlin.jvm.internal.o.g(feed, "feed");
        kotlin.jvm.internal.o.g(holder, "holder");
        return new wv(this, i16, feed, bottomSheet, holder);
    }

    public sf2.j5 G0() {
        c75.n0 n0VarC0 = C0();
        if (n0VarC0 != null) {
            int iH0 = H0() - n0VarC0.X();
            FinderTimelineFeedLoader finderTimelineFeedLoader = this.C;
            DataBuffer<T> dataListJustForAdapter = finderTimelineFeedLoader.getDataListJustForAdapter();
            if (iH0 >= 0 && iH0 < dataListJustForAdapter.size()) {
                return (sf2.j5) finderTimelineFeedLoader.getDataListJustForAdapter().get(iH0);
            }
        }
        return null;
    }

    public final int H0() {
        RecyclerView recyclerView;
        RecyclerView recyclerView2;
        or orVar = this.f105318m;
        if (((orVar == null || (recyclerView2 = ((gz) orVar).getRecyclerView()) == null) ? 0 : recyclerView2.getChildCount()) <= 0) {
            return 0;
        }
        or orVar2 = this.f105318m;
        Object layoutManager = (orVar2 == null || (recyclerView = ((gz) orVar2).getRecyclerView()) == null) ? null : recyclerView.getLayoutManager();
        LinearLayoutManager linearLayoutManager = layoutManager instanceof LinearLayoutManager ? (LinearLayoutManager) layoutManager : null;
        if (linearLayoutManager != null) {
            return linearLayoutManager.y();
        }
        return 0;
    }

    public final long I0() {
        return ((Number) this.f105336w.getValue()).longValue();
    }

    public final qy J0() {
        return (qy) this.D.getValue();
    }

    public final void K0(long j16, boolean z16) {
        RecyclerView recyclerView;
        RecyclerView recyclerView2;
        RecyclerView recyclerView3;
        or orVar = this.f105318m;
        androidx.recyclerview.widget.c2 adapter = (orVar == null || (recyclerView3 = ((gz) orVar).getRecyclerView()) == null) ? null : recyclerView3.getAdapter();
        WxRecyclerAdapter wxRecyclerAdapter = adapter instanceof WxRecyclerAdapter ? (WxRecyclerAdapter) adapter : null;
        sf2.s sVar = this.f105322p0;
        if ((wxRecyclerAdapter == null || wxRecyclerAdapter.S(sVar)) ? false : true) {
            return;
        }
        or orVar2 = this.f105318m;
        RecyclerView.LayoutManager layoutManager = (orVar2 == null || (recyclerView2 = ((gz) orVar2).getRecyclerView()) == null) ? null : recyclerView2.getLayoutManager();
        LinearLayoutManager linearLayoutManager = layoutManager instanceof LinearLayoutManager ? (LinearLayoutManager) layoutManager : null;
        c75.n0 n0VarC0 = C0();
        if ((n0VarC0 == null || n0VarC0.S(sVar)) ? false : true) {
            return;
        }
        if (!z16 && linearLayoutManager != null) {
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(0);
            arrayList.add(1);
            Collections.reverse(arrayList);
            ie0.a.d(linearLayoutManager, arrayList.toArray(), "com/tencent/mm/plugin/finder/feed/FinderTimelinePresenter", "hideSearchBar", "(JZ)V", "Undefined", "scrollToPositionWithOffset", "(II)V");
            linearLayoutManager.P(((Integer) arrayList.get(0)).intValue(), ((Integer) arrayList.get(1)).intValue());
            ie0.a.f(linearLayoutManager, "com/tencent/mm/plugin/finder/feed/FinderTimelinePresenter", "hideSearchBar", "(JZ)V", "Undefined", "scrollToPositionWithOffset", "(II)V");
        }
        or orVar3 = this.f105318m;
        if (orVar3 == null || (recyclerView = ((gz) orVar3).getRecyclerView()) == null) {
            return;
        }
        recyclerView.postDelayed(new iw(this, z16, linearLayoutManager, j16), j16);
    }

    public final boolean L0() {
        FinderTimelineFeedLoader finderTimelineFeedLoader;
        boolean z16;
        return (((Boolean) a20.f118939a.l0().p()).booleanValue() && (z16 = (finderTimelineFeedLoader = this.C).f101794x) && (!z16 || !finderTimelineFeedLoader.f101793w)) ? false : true;
    }

    public final boolean M0() {
        return ((Boolean) this.f105341y.getValue()).booleanValue();
    }

    public void N0(long j16) {
        if (this.f105331t1) {
            return;
        }
        Iterator it = G1.iterator();
        while (it.hasNext()) {
            ((f73.a) it.next()).b(this.f105321p);
        }
        or orVar = this.f105318m;
        if (orVar != null) {
            ((gz) orVar).g().J(true);
        }
        this.f105333u1 = System.currentTimeMillis();
        TestPreloadPreviewNotifyEvent testPreloadPreviewNotifyEvent = new TestPreloadPreviewNotifyEvent();
        dl.ry ryVar = testPreloadPreviewNotifyEvent.f52228g;
        ryVar.getClass();
        ryVar.f214026a = 1;
        ryVar.f214029d = j16;
        testPreloadPreviewNotifyEvent.e();
        this.f105331t1 = true;
    }

    @Override // com.tencent.mm.plugin.finder.feed.j8
    public tw4.o4 N3(BaseFinderFeed feed, com.tencent.mm.ui.widget.dialog.i1 sheet, c75.s0 holder) {
        kotlin.jvm.internal.o.g(feed, "feed");
        kotlin.jvm.internal.o.g(sheet, "sheet");
        kotlin.jvm.internal.o.g(holder, "holder");
        return new uv(this, feed, sheet, holder);
    }

    public boolean O0() {
        or orVar = this.f105318m;
        if (orVar != null) {
            gz gzVar = (gz) orVar;
            FinderLikeDrawer finderLikeDrawer = gzVar.f100997i;
            if (finderLikeDrawer == null) {
                kotlin.jvm.internal.o.o("friendLikeDrawer");
                throw null;
            }
            if (finderLikeDrawer.q()) {
                FinderLikeDrawer finderLikeDrawer2 = gzVar.f100997i;
                if (finderLikeDrawer2 != null) {
                    finderLikeDrawer2.u();
                    return true;
                }
                kotlin.jvm.internal.o.o("friendLikeDrawer");
                throw null;
            }
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:657:0x073a  */
    /* JADX WARN: Removed duplicated region for block: B:662:0x07c2  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void P0(java.util.List r39, wq4.vo2 r40, boolean r41) {
        /*
            Method dump skipped, instructions count: 2853
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.feed.yx.P0(java.util.List, wq4.vo2, boolean):void");
    }

    @Override // com.tencent.mm.plugin.finder.feed.j8
    public void S0(BaseFinderFeed feed, boolean z16, int i16, al2 al2Var) throws JSONException {
        int i17;
        kotlin.jvm.internal.o.g(feed, "feed");
        if (al2Var == null) {
            MMActivity activity = this.f105314g;
            kotlin.jvm.internal.o.g(activity, "activity");
            al2Var = ((com.tencent.mm.plugin.finder.viewmodel.component.jz) d05.z.f207384a.a(activity).a(com.tencent.mm.plugin.finder.viewmodel.component.jz.class)).J3();
        }
        sf2.x1.f355650a.a(this.f105314g, al2Var, feed, z16 ? 1 : 2, (16 & 16) != 0 ? false : false, (16 & 32) != 0 ? 0 : i16);
        b32.g gVar = b32.h.f11556a;
        b32.s1 contact = feed.getContact();
        String strO0 = contact != null ? contact.O0() : "";
        if (z16) {
            ht4.e0 e0Var = b32.s1.E2;
            i17 = b32.s1.G2;
        } else {
            ht4.e0 e0Var2 = b32.s1.E2;
            i17 = 0;
        }
        gVar.i(strO0, i17);
    }

    public final void T0(int i16) {
        RecyclerView recyclerView;
        c75.w wVar = this.f105339x0;
        sf2.q qVar = wVar instanceof sf2.q ? (sf2.q) wVar : null;
        if (qVar != null && qVar.f355527e == i16) {
            or orVar = this.f105318m;
            androidx.recyclerview.widget.c2 adapter = (orVar == null || (recyclerView = ((gz) orVar).getRecyclerView()) == null) ? null : recyclerView.getAdapter();
            WxRecyclerAdapter wxRecyclerAdapter = adapter instanceof WxRecyclerAdapter ? (WxRecyclerAdapter) adapter : null;
            if (wxRecyclerAdapter != null) {
                com.tencent.mm.sdk.platformtools.m2.j(this.T, "remove empty header for reason:" + i16, null);
                wxRecyclerAdapter.e0(wVar.getItemId(), false);
            }
        }
    }

    public void U0(l75.a aVar, com.tencent.mm.plugin.finder.feed.model.f fVar, boolean z16, boolean z17) {
        int i16;
        ArrayList arrayList = new ArrayList();
        String str = this.T;
        FinderTimelineFeedLoader finderTimelineFeedLoader = this.C;
        int i17 = this.f105321p;
        if (i17 == 3 || i17 == 1 || i17 == 35) {
            List<E> listOfType = finderTimelineFeedLoader.getListOfType(BaseFinderFeed.class);
            List listD = j42.a0.d(finderTimelineFeedLoader.getDataList().getBuffer(), BaseFinderFeed.class);
            com.tencent.mm.sdk.platformtools.m2.j(str, "[requestRefresh] tabType=" + i17 + ", dataList=" + listOfType.size() + " buffer=" + ((ArrayList) listD).size(), null);
            listOfType.addAll(listD);
            arrayList.addAll(j42.u.b(listOfType, i17));
            Iterator it = ph5.n0.v0(arrayList).iterator();
            while (it.hasNext()) {
                finderTimelineFeedLoader.remove(((BaseFinderFeed) it.next()).getFeedObject().field_id, true);
            }
            StringBuilder sb6 = new StringBuilder("[requestRefresh] tabType=");
            sb6.append(i17);
            sb6.append(", unreadList=");
            sb6.append(arrayList.size());
            sb6.append(" first=");
            BaseFinderFeed baseFinderFeed = (BaseFinderFeed) ph5.n0.i0(arrayList);
            sb6.append(ah0.v.t(baseFinderFeed != null ? baseFinderFeed.getItemId() : 0L));
            sb6.append(" isFirstLoad=");
            sb6.append(finderTimelineFeedLoader.f101778e);
            com.tencent.mm.sdk.platformtools.m2.j(str, sb6.toString(), null);
        }
        if (i17 == 4) {
            if (this.f105314g.getIntent().getIntExtra("KEY_SOURCE_TYPE", 0) == 2 && finderTimelineFeedLoader.f101778e == 0) {
                or orVar = this.f105318m;
                RecyclerView recyclerView = orVar != null ? ((gz) orVar).getRecyclerView() : null;
                if (recyclerView != null) {
                    recyclerView.setLayoutFrozen(true);
                }
            }
            androidx.lifecycle.c1 c1VarA = d05.u.f207372a.e(dz0.w6.class).a(to2.l0.class);
            kotlin.jvm.internal.o.f(c1VarA, "get(...)");
            long j16 = ((to2.l0) c1VarA).A3(i17).f366224g;
            if (j16 != 0) {
                Iterator it5 = finderTimelineFeedLoader.getDataList().iterator();
                i16 = 0;
                while (true) {
                    if (!it5.hasNext()) {
                        i16 = -1;
                        break;
                    } else {
                        if (((sf2.j5) it5.next()).getItemId() == j16) {
                            break;
                        } else {
                            i16++;
                        }
                    }
                }
            } else {
                i16 = 0;
            }
            StringBuilder sb7 = new StringBuilder("shouldSilentLoading=");
            h32.c0 c0Var = finderTimelineFeedLoader.f101779f;
            sb7.append(c0Var != null && c0Var.f258718k);
            sb7.append(" lastIndex=");
            sb7.append(i16);
            com.tencent.mm.sdk.platformtools.m2.j(str, sb7.toString(), null);
        }
        qy qyVarJ0 = J0();
        int iF0 = F0();
        CopyOnWriteArrayList cgiActionCallbackList = G1;
        qyVarJ0.getClass();
        kotlin.jvm.internal.o.g(cgiActionCallbackList, "cgiActionCallbackList");
        if (qyVarJ0.f()) {
            qyVarJ0.i(new oy(qyVarJ0, aVar, fVar, iF0, z17, z16, arrayList, cgiActionCallbackList));
        } else {
            qyVarJ0.k(aVar, fVar, iF0, z17, z16, arrayList, cgiActionCallbackList);
        }
    }

    public final void V0(yo2 yo2Var) {
        FinderHomeTabFragment finderHomeTabFragment = this.f105315h;
        if (finderHomeTabFragment != null) {
            sf2.y1 y1Var = this.f105323p1;
            if (yo2Var == null || yo2Var.getInteger(0) == 0) {
                y1Var.f355682g.f355373a = -100;
                ((com.tencent.mm.plugin.finder.viewmodel.component.l1) d05.z.f207384a.b(finderHomeTabFragment).a(com.tencent.mm.plugin.finder.viewmodel.component.l1.class)).D3();
            } else {
                sf2.g5 g5Var = y1Var.f355682g;
                g5Var.f355375c = yo2Var;
                g5Var.f355373a = 1;
                ((com.tencent.mm.plugin.finder.viewmodel.component.l1) d05.z.f207384a.b(finderHomeTabFragment).a(com.tencent.mm.plugin.finder.viewmodel.component.l1.class)).D3();
            }
        }
    }

    public final void W0(RecyclerView recyclerView) {
        RecyclerView.LayoutManager layoutManager = recyclerView.getLayoutManager();
        kotlin.jvm.internal.o.e(layoutManager, "null cannot be cast to non-null type com.tencent.mm.plugin.finder.view.manager.FinderLinearLayoutManager");
        kotlin.jvm.internal.f0 f0Var = new kotlin.jvm.internal.f0();
        int iW = ((FinderLinearLayoutManager) layoutManager).w() + 1;
        f0Var.f292775d = iW;
        if (this.f105325q1) {
            f0Var.f292775d = iW - 1;
        }
        com.tencent.mm.sdk.platformtools.m2.j(this.T, "[smoothScrollToNextPosition] nextPosition=" + f0Var.f292775d + ", hasOpenRecommendLoadMore=" + this.f105325q1, null);
        recyclerView.post(new tx(recyclerView, f0Var));
    }

    @Override // com.tencent.mm.plugin.finder.feed.j8
    public tw4.o4 Y(BaseFinderFeed feed, com.tencent.mm.ui.widget.dialog.i1 sheet) {
        kotlin.jvm.internal.o.g(feed, "feed");
        kotlin.jvm.internal.o.g(sheet, "sheet");
        return new vv(this, feed);
    }

    @Override // com.tencent.mm.plugin.finder.feed.j8
    /* renamed from: Z1 */
    public androidx.recyclerview.widget.v2 getD() {
        return this.E;
    }

    @Override // com.tencent.mm.plugin.finder.feed.j8
    public boolean b0() {
        return false;
    }

    @Override // com.tencent.mm.plugin.finder.feed.j8
    public com.tencent.mm.plugin.finder.view.s4 c2() {
        MMActivity activity = this.f105314g;
        kotlin.jvm.internal.o.g(activity, "activity");
        return ((com.tencent.mm.plugin.finder.viewmodel.component.y7) d05.z.f207384a.a(activity).a(com.tencent.mm.plugin.finder.viewmodel.component.y7.class)).C3();
    }

    @Override // com.tencent.mm.plugin.finder.feed.j8
    public void f5(BaseFinderFeed feed, boolean z16, boolean z17, int i16, boolean z18) {
        kotlin.jvm.internal.o.g(feed, "feed");
        MMActivity activity = this.f105314g;
        kotlin.jvm.internal.o.g(activity, "activity");
        sf2.c2.f355287a.b(((com.tencent.mm.plugin.finder.viewmodel.component.jz) d05.z.f207384a.a(activity).a(com.tencent.mm.plugin.finder.viewmodel.component.jz.class)).J3(), i16, feed.getFeedObject(), z16, z17, 2, feed.getShowLikeTips(), z18, j42.r.f(feed.getContact()));
    }

    @Override // com.tencent.mm.plugin.finder.feed.j8
    public void g3(FinderItem feed, boolean z16, c75.s0 s0Var, int i16) {
        kotlin.jvm.internal.o.g(feed, "feed");
        sf2.v0.d(sf2.v0.f355628a, this.f105314g, feed, z16, 2, i16, null, 32, null);
    }

    @Override // com.tencent.mm.plugin.finder.feed.j8
    /* renamed from: getActivity */
    public MMActivity getF115726d() {
        return this.f105314g;
    }

    @Override // com.tencent.mm.plugin.finder.feed.j8
    public tw4.t4 j4(BaseFinderFeed feed, int i16, c75.s0 holder, di5.a aVar) {
        kotlin.jvm.internal.o.g(feed, "feed");
        kotlin.jvm.internal.o.g(holder, "holder");
        return new ew(this, feed, aVar, holder, i16);
    }

    @Override // c65.b
    public void keep(c65.a p06) {
        kotlin.jvm.internal.o.g(p06, "p0");
        this.f105316i.add(p06);
    }

    @Override // h42.d
    public boolean m0(h42.c dispatcher, h42.a event) {
        kotlin.jvm.internal.o.g(dispatcher, "dispatcher");
        kotlin.jvm.internal.o.g(event, "event");
        if (event instanceof h42.s) {
            int i16 = ((h42.s) event).f258965d;
            return i16 == 0 || i16 == 5;
        }
        if (!(event instanceof g42.a)) {
            return false;
        }
        int i17 = ((g42.a) event).f236004d;
        return i17 == 1 || i17 == 2;
    }

    @Override // h42.d
    public void n0(h42.a ev5) {
        c75.n0 n0VarC0;
        c75.s0 s0Var;
        c75.n0 n0VarC02;
        h42.s sVar;
        int i16;
        kotlin.jvm.internal.o.g(ev5, "ev");
        int iR = rg0.j1.u().d().r(com.tencent.mm.storage.y2.USERINFO_FINDER_TIMELINE_PRELOAD_NUM_INT_SYNC, 3);
        this.f105337w1 = iR;
        boolean z16 = true;
        if (!(ev5 instanceof h42.s) || ((i16 = (sVar = (h42.s) ev5).f258965d) != 0 && i16 != 5)) {
            if (ev5 instanceof g42.a) {
                g42.a aVar = (g42.a) ev5;
                int i17 = aVar.f236004d;
                if ((i17 != 1 && i17 != 2) || (n0VarC0 = C0()) == null || (s0Var = (c75.s0) c75.n0.V(n0VarC0, aVar.f236005e, false, 2, null)) == null || (n0VarC02 = C0()) == null) {
                    return;
                }
                n0VarC02.notifyItemChanged(s0Var.getAdapterPosition(), new oh5.l(9, Long.valueOf(aVar.f236005e)));
                return;
            }
            return;
        }
        this.f105343y1 = sVar.f258972k;
        if (iR > 0) {
            c75.n0 n0VarC03 = C0();
            int itemCount = n0VarC03 != null ? n0VarC03.getItemCount() - n0VarC03.X() : 0;
            this.f105340x1 = (itemCount - 1) - this.f105337w1;
            to2.l0 l0Var = (to2.l0) d05.u.f207372a.e(dz0.w6.class).a(to2.l0.class);
            int i18 = this.f105321p;
            to2.g0 g0VarA3 = l0Var.A3(i18);
            if (this.f105335v1 == 1 && !this.f105331t1 && sVar.f258969h >= this.f105340x1 && !g0VarA3.f366228k && L0()) {
                N0(sVar.f258972k);
                if (!((Boolean) a20.f118939a.G().p()).booleanValue()) {
                    String str = com.tencent.mm.sdk.platformtools.z.f182616a;
                    z16 = false;
                }
                if (z16) {
                    ah0.v.V(ww.f105168d);
                }
                com.tencent.mm.sdk.platformtools.m2.j(this.T, "[onAutoToLoadMore] tabType=" + i18 + " configPosition=" + this.f105337w1 + ", lastPosition=" + sVar.f258969h + ", preLoadBeginPosition=" + this.f105340x1 + ", count=" + itemCount, null);
            }
        }
        ah0.v.V(new xw(this, ev5));
    }

    /* JADX WARN: Removed duplicated region for block: B:340:0x00c5  */
    /* JADX WARN: Removed duplicated region for block: B:374:0x0138  */
    /* JADX WARN: Removed duplicated region for block: B:384:0x014e  */
    /* JADX WARN: Removed duplicated region for block: B:387:0x0152 A[LOOP:1: B:361:0x0108->B:387:0x0152, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:425:0x023c  */
    /* JADX WARN: Removed duplicated region for block: B:458:0x0322  */
    /* JADX WARN: Removed duplicated region for block: B:461:0x034a  */
    /* JADX WARN: Removed duplicated region for block: B:462:0x0350  */
    /* JADX WARN: Removed duplicated region for block: B:465:0x035b  */
    /* JADX WARN: Removed duplicated region for block: B:466:0x0365  */
    /* JADX WARN: Removed duplicated region for block: B:469:0x0383  */
    /* JADX WARN: Removed duplicated region for block: B:470:0x0385  */
    /* JADX WARN: Removed duplicated region for block: B:473:0x038a  */
    /* JADX WARN: Removed duplicated region for block: B:475:0x0390  */
    /* JADX WARN: Removed duplicated region for block: B:497:0x03ec  */
    /* JADX WARN: Removed duplicated region for block: B:552:0x0526  */
    /* JADX WARN: Removed duplicated region for block: B:597:0x015c A[EDGE_INSN: B:597:0x015c->B:389:0x015c BREAK  A[LOOP:1: B:361:0x0108->B:387:0x0152], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:626:0x0529 A[SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r3v0 */
    /* JADX WARN: Type inference failed for: r3v1, types: [com.tencent.mm.sdk.event.IListener, op4.e] */
    /* JADX WARN: Type inference failed for: r3v19 */
    @Override // gj2.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onDetach() {
        /*
            Method dump skipped, instructions count: 1667
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.feed.yx.onDetach():void");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:462:0x00b8  */
    /* JADX WARN: Removed duplicated region for block: B:497:0x021b  */
    /* JADX WARN: Removed duplicated region for block: B:575:0x040b  */
    /* JADX WARN: Removed duplicated region for block: B:658:0x05cb  */
    /* JADX WARN: Removed duplicated region for block: B:685:0x0611  */
    /* JADX WARN: Removed duplicated region for block: B:825:0x0924  */
    /* JADX WARN: Type inference failed for: r2v3 */
    /* JADX WARN: Type inference failed for: r2v4, types: [com.tencent.mm.view.RefreshLoadMoreLayout] */
    /* JADX WARN: Type inference failed for: r2v56 */
    /* JADX WARN: Type inference failed for: r5v14 */
    /* JADX WARN: Type inference failed for: r5v15, types: [com.tencent.mm.plugin.finder.model.BaseFinderFeed] */
    /* JADX WARN: Type inference failed for: r5v26 */
    /* JADX WARN: Type inference failed for: r7v98, types: [java.lang.StringBuilder] */
    /* JADX WARN: Type inference failed for: r9v1 */
    /* JADX WARN: Type inference failed for: r9v2, types: [androidx.recyclerview.widget.RecyclerView] */
    /* JADX WARN: Type inference failed for: r9v50 */
    /* JADX WARN: Type inference failed for: r9v51, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r9v61 */
    /* JADX WARN: Type inference failed for: r9v62 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onRefreshEnd(s65.q3 r39) {
        /*
            Method dump skipped, instructions count: 2395
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.feed.yx.onRefreshEnd(s65.q3):void");
    }

    @Override // com.tencent.mm.plugin.finder.feed.j8
    public tw4.t4 q0(BaseFinderFeed feed, c75.s0 holder) {
        kotlin.jvm.internal.o.g(feed, "feed");
        kotlin.jvm.internal.o.g(holder, "holder");
        return new gw(this, feed, holder);
    }

    @Override // com.tencent.mm.plugin.finder.feed.j8
    public tw4.r4 q6(BaseFinderFeed feed, com.tencent.mm.ui.widget.dialog.i1 sheet) {
        kotlin.jvm.internal.o.g(feed, "feed");
        kotlin.jvm.internal.o.g(sheet, "sheet");
        return new fw(this, feed);
    }

    @Override // com.tencent.mm.plugin.finder.feed.j8
    public tw4.o4 t1(BaseFinderFeed feed, com.tencent.mm.ui.widget.dialog.i1 sheet) {
        kotlin.jvm.internal.o.g(feed, "feed");
        kotlin.jvm.internal.o.g(sheet, "sheet");
        return new tv(feed, this, sheet);
    }

    public boolean u0(boolean z16, boolean z17, long j16) {
        boolean z18;
        boolean z19;
        boolean z26;
        or orVar;
        RecyclerView recyclerView;
        RecyclerView recyclerView2;
        RecyclerView recyclerView3;
        FinderHomeTabFragment finderHomeTabFragment;
        cj2.x xVar;
        cj2.c0 c0Var;
        d05.u uVar = d05.u.f207372a;
        FinderStreamTabPreloadCore finderStreamTabPreloadCore = (FinderStreamTabPreloadCore) uVar.e(dz0.w6.class).a(FinderStreamTabPreloadCore.class);
        int i16 = this.f105321p;
        cj2.i1 i1VarD3 = finderStreamTabPreloadCore.D3(i16);
        boolean zF3 = this.f105319n.F3(i16);
        FinderTimelineFeedLoader finderTimelineFeedLoader = this.C;
        boolean z27 = zF3 && finderTimelineFeedLoader.f101778e == 0;
        boolean z28 = (i1VarD3 != null && (c0Var = i1VarD3.f24114u) != null && c0Var.f24042a) && i1VarD3.f24114u.f24043b == cj2.d0.f24053p;
        cj2.d0 d0Var = (i1VarD3 == null || (xVar = i1VarD3.f24112s) == null) ? null : xVar.f24187c;
        cj2.d0 d0Var2 = cj2.d0.f24053p;
        boolean z29 = d0Var == d0Var2;
        String str = this.T;
        if (z27 && z28) {
            if (i1VarD3 != null) {
                i1VarD3.x(false, d0Var2);
            }
            com.tencent.mm.sdk.platformtools.m2.s(str, "[checkAutoFlingToRefresh] reset loadingState tabType=" + i16, null);
        } else if (z27 && z29) {
            if (i1VarD3 != null) {
                i1VarD3.e(true, "HasRefreshContinueCache");
            }
            com.tencent.mm.sdk.platformtools.m2.s(str, "[checkAutoFlingToRefresh] clear last refresh response. tabType=" + i16, null);
        }
        boolean z36 = !z27 && (z28 || z29);
        a20 a20Var = a20.f118939a;
        long j17 = ((Number) ((o32.g) ((oh5.n) a20.f119181q2).getValue()).p()).intValue() == 1 ? 0L : j16;
        com.tencent.mm.sdk.platformtools.m2.j(str, "[checkAutoFlingToRefresh] isContinueRefresh=" + z36 + ",isAutoRefresh=" + z27 + ",isHard=" + z16, null);
        if (z36 || z27 || z16) {
            or orVar2 = this.f105318m;
            RecyclerView.LayoutManager layoutManager = (orVar2 == null || (recyclerView3 = ((gz) orVar2).getRecyclerView()) == null) ? null : recyclerView3.getLayoutManager();
            LinearLayoutManager linearLayoutManager = layoutManager instanceof LinearLayoutManager ? (LinearLayoutManager) layoutManager : null;
            int iW = linearLayoutManager != null ? linearLayoutManager.w() : 0;
            StringBuilder sb6 = new StringBuilder("[checkAutoFlingToRefresh] isHard=");
            sb6.append(z16);
            sb6.append(" isWithRefresh=");
            sb6.append(z17);
            sb6.append(" isContinueRefresh=");
            sb6.append(z36);
            sb6.append(" offset=");
            sb6.append(iW);
            sb6.append(" delayMs=");
            sb6.append(j17);
            sb6.append(" tabType=");
            sb6.append(i16);
            sb6.append(" isFromShareToTimeline=");
            sb6.append(M0());
            sb6.append(" size=");
            sb6.append(finderTimelineFeedLoader.getDataList().size());
            sb6.append(" showUnreadCacheFeed=");
            h32.c0 c0Var2 = finderTimelineFeedLoader.f101779f;
            sb6.append(c0Var2.f258718k);
            sb6.append(", isFinishFirstRefresh=");
            sb6.append(finderTimelineFeedLoader.f101784n);
            sb6.append(" requestArgs=");
            sb6.append(c0Var2.hashCode());
            com.tencent.mm.sdk.platformtools.m2.j(str, sb6.toString(), null);
            or orVar3 = this.f105318m;
            Object layoutManager2 = (orVar3 == null || (recyclerView2 = ((gz) orVar3).getRecyclerView()) == null) ? null : recyclerView2.getLayoutManager();
            LinearLayoutManager linearLayoutManager2 = layoutManager2 instanceof LinearLayoutManager ? (LinearLayoutManager) layoutManager2 : null;
            if (linearLayoutManager2 != null) {
                ArrayList arrayList = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList.add(0);
                arrayList.add(0);
                Collections.reverse(arrayList);
                LinearLayoutManager linearLayoutManager3 = linearLayoutManager2;
                ie0.a.d(linearLayoutManager3, arrayList.toArray(), "com/tencent/mm/plugin/finder/feed/FinderTimelinePresenter", "checkAutoFlingToRefresh", "(ZZJ)Z", "Undefined", "scrollToPositionWithOffset", "(II)V");
                linearLayoutManager2.P(((Integer) arrayList.get(0)).intValue(), ((Integer) arrayList.get(1)).intValue());
                ie0.a.f(linearLayoutManager3, "com/tencent/mm/plugin/finder/feed/FinderTimelinePresenter", "checkAutoFlingToRefresh", "(ZZJ)Z", "Undefined", "scrollToPositionWithOffset", "(II)V");
            }
            if (iW <= -1 && (orVar = this.f105318m) != null && (recyclerView = ((gz) orVar).getRecyclerView()) != null) {
                recyclerView.post(new zu(linearLayoutManager2));
            }
            if (z17) {
                fk2.p1.f230543a.b(i16);
                if ((c0Var2.f258718k || M0()) && !finderTimelineFeedLoader.f101784n && c0Var2.f258719l.contains(Integer.valueOf(i16)) && (!finderTimelineFeedLoader.getDataList().isEmpty())) {
                    or orVar4 = this.f105318m;
                    if (orVar4 != null) {
                        or.i(orVar4, 0L, true, true, null, 8, null);
                    }
                } else {
                    or orVar5 = this.f105318m;
                    if (orVar5 != null) {
                        or.i(orVar5, j17, false, false, null, 12, null);
                    }
                }
                this.f105328s = true;
                z19 = true;
                z18 = false;
            } else {
                z18 = false;
                z19 = false;
            }
            this.f105324q = z18;
            z26 = z19;
        } else {
            MMActivity activity = this.f105314g;
            kotlin.jvm.internal.o.g(activity, "activity");
            ((j70) ((pp2.ja) d05.z.f207384a.a(activity).c(pp2.ja.class))).B3();
            z26 = false;
        }
        if (i16 == 4 && (finderHomeTabFragment = this.f105315h) != null) {
            pp2.z8 z8VarKe = ((dz0.w6) bv4.n0.c(dz0.w6.class)).ke();
            sf2.y1 y1Var = this.f105323p1;
            if (z26 && (z8VarKe.I() == 7 || z8VarKe.I() == 8 || z8VarKe.I() == 10)) {
                y1Var.f355682g.f355373a = NetError.ERR_CERT_COMMON_NAME_INVALID;
            } else {
                y1Var.f355682g.f355373a = -100;
            }
            ((com.tencent.mm.plugin.finder.viewmodel.component.l1) uVar.d(finderHomeTabFragment).a(com.tencent.mm.plugin.finder.viewmodel.component.l1.class)).D3();
        }
        fk2.p1.f230543a.c();
        return z26;
    }

    /* JADX WARN: Removed duplicated region for block: B:145:0x0084  */
    /* JADX WARN: Removed duplicated region for block: B:148:0x0088 A[LOOP:1: B:123:0x004d->B:148:0x0088, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:199:0x008c A[EDGE_INSN: B:199:0x008c->B:150:0x008c BREAK  A[LOOP:1: B:123:0x004d->B:148:0x0088], SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void v0() {
        /*
            Method dump skipped, instructions count: 371
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.feed.yx.v0():void");
    }

    @Override // com.tencent.mm.plugin.finder.feed.j8
    public void w0(BaseFinderFeed feed) {
        kotlin.jvm.internal.o.g(feed, "feed");
        Collection listOfType = this.C.getListOfType(BaseFinderFeed.class);
        LinkedList<oh5.l> linkedList = new LinkedList();
        synchronized (listOfType) {
            int i16 = 0;
            for (Object obj : listOfType) {
                int i17 = i16 + 1;
                if (i16 < 0) {
                    ph5.c0.p();
                    throw null;
                }
                BaseFinderFeed baseFinderFeed = (BaseFinderFeed) obj;
                if ((baseFinderFeed instanceof BaseFinderFeed) && baseFinderFeed.getFeedObject().getId() == feed.getFeedObject().getId()) {
                    linkedList.add(0, new oh5.l(Integer.valueOf(i16), baseFinderFeed));
                }
                i16 = i17;
            }
        }
        for (oh5.l lVar : linkedList) {
            this.C.getDataListJustForAdapter().remove(lVar.f319908e);
            ((qu) this.G).onItemRangeRemoved(((Number) lVar.f319907d).intValue(), 1);
        }
    }

    @Override // com.tencent.mm.plugin.finder.feed.j8
    public boolean w3() {
        MMActivity activity = this.f105314g;
        kotlin.jvm.internal.o.g(activity, "activity");
        com.tencent.mm.plugin.finder.view.s4 s4VarB3 = ((com.tencent.mm.plugin.finder.viewmodel.component.y7) d05.z.f207384a.a(activity).a(com.tencent.mm.plugin.finder.viewmodel.component.y7.class)).B3();
        return s4VarB3 != null && s4VarB3.b();
    }

    public final void x0(String source) {
        sf2.j5 j5Var;
        or orVar;
        kotlin.jvm.internal.o.g(source, "source");
        if (this.f105321p == 4 && (j5Var = (sf2.j5) ph5.n0.i0(this.C.getDataListJustForAdapter())) != null && (j5Var instanceof sf2.l1) && ((sf2.l1) j5Var).K1(7) && (orVar = this.f105318m) != null) {
            RefreshLoadMoreLayout refreshLoadMoreLayoutG = ((gz) orVar).g();
            refreshLoadMoreLayoutG.setEnableLoadMore(false);
            refreshLoadMoreLayoutG.setHasBottomMore(false);
            View viewInflate = com.tencent.mm.ui.ad.b(refreshLoadMoreLayoutG.getContext()).inflate(R.layout.dxa, (ViewGroup) null);
            kotlin.jvm.internal.o.f(viewInflate, "inflate(...)");
            refreshLoadMoreLayoutG.setLoadMoreFooter(viewInflate);
            View viewFindViewById = refreshLoadMoreLayoutG.findViewById(R.id.m6l);
            if (viewFindViewById != null) {
                ArrayList arrayList = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList.add(8);
                Collections.reverse(arrayList);
                ie0.a.d(viewFindViewById, arrayList.toArray(), "com/tencent/mm/plugin/finder/feed/FinderTimelinePresenter", "checkCloseRecommendDisableLoadMore", "(Ljava/lang/String;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                viewFindViewById.setVisibility(((Integer) arrayList.get(0)).intValue());
                ie0.a.f(viewFindViewById, "com/tencent/mm/plugin/finder/feed/FinderTimelinePresenter", "checkCloseRecommendDisableLoadMore", "(Ljava/lang/String;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
            View viewFindViewById2 = refreshLoadMoreLayoutG.findViewById(R.id.ile);
            if (viewFindViewById2 != null) {
                ArrayList arrayList2 = new ArrayList();
                ThreadLocal threadLocal2 = je0.c.f279565a;
                arrayList2.add(0);
                Collections.reverse(arrayList2);
                ie0.a.d(viewFindViewById2, arrayList2.toArray(), "com/tencent/mm/plugin/finder/feed/FinderTimelinePresenter", "checkCloseRecommendDisableLoadMore", "(Ljava/lang/String;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                viewFindViewById2.setVisibility(((Integer) arrayList2.get(0)).intValue());
                ie0.a.f(viewFindViewById2, "com/tencent/mm/plugin/finder/feed/FinderTimelinePresenter", "checkCloseRecommendDisableLoadMore", "(Ljava/lang/String;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
            com.tencent.mm.sdk.platformtools.m2.j(this.T, "close rec disable loadmore, source".concat(source), null);
        }
    }

    public final void y0(s65.q3 q3Var) {
        ah0.v.V(new av(q3Var, this));
    }

    @Override // com.tencent.mm.plugin.finder.feed.j8
    public tw4.o4 y4(BaseFinderFeed feed, com.tencent.mm.ui.widget.dialog.i1 sheet, int i16) {
        kotlin.jvm.internal.o.g(feed, "feed");
        kotlin.jvm.internal.o.g(sheet, "sheet");
        return new sv(this, feed, i16, sheet);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void z0(s65.q3 q3Var, boolean z16) {
        RecyclerView recyclerView;
        or orVar = this.f105318m;
        androidx.recyclerview.widget.c2 adapter = (orVar == null || (recyclerView = ((gz) orVar).getRecyclerView()) == null) ? null : recyclerView.getAdapter();
        WxRecyclerAdapter wxRecyclerAdapter = adapter instanceof WxRecyclerAdapter ? (WxRecyclerAdapter) adapter : null;
        byte b16 = (wxRecyclerAdapter != null ? wxRecyclerAdapter.v() : 0) <= 0;
        a20 a20Var = a20.f118939a;
        if (b16 == true) {
            return;
        }
        int i16 = this.f105321p;
        if ((i16 == 3 || i16 == 1 || i16 == 35) && q3Var != null) {
            if (((Number) ((o32.g) ((oh5.n) a20.P).getValue()).p()).intValue() == 1 && j42.e.a()) {
                if (b16 != true && !q3Var.f352593f) {
                    ah0.v.V(new bv(wxRecyclerAdapter, this));
                    F1.put(B0(), q3Var);
                    return;
                }
                if (!z16 || wxRecyclerAdapter == null) {
                    return;
                }
                c75.w info = this.f105342y0;
                kotlin.jvm.internal.o.g(info, "info");
                if (wxRecyclerAdapter.f20414m.contains(info)) {
                    c75.n0.d0(wxRecyclerAdapter, ((sf2.o) info).hashCode(), false, 2, null);
                }
                or orVar2 = this.f105318m;
                RefreshLoadMoreLayout refreshLoadMoreLayoutG = orVar2 != null ? ((gz) orVar2).g() : null;
                if (refreshLoadMoreLayoutG != null) {
                    refreshLoadMoreLayoutG.setCanLoadMore(true);
                }
                or orVar3 = this.f105318m;
                RefreshLoadMoreLayout refreshLoadMoreLayoutG2 = orVar3 != null ? ((gz) orVar3).g() : null;
                if (refreshLoadMoreLayoutG2 == null) {
                    return;
                }
                refreshLoadMoreLayoutG2.setHasBottomMore(true);
                return;
            }
            if (b16 == true || q3Var.f352593f) {
                return;
            }
            or orVar4 = this.f105318m;
            View viewFindViewById = orVar4 != null ? ((gz) orVar4).g().findViewById(R.id.m6l) : null;
            if (viewFindViewById != null) {
                ArrayList arrayList = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList.add(8);
                Collections.reverse(arrayList);
                View view = viewFindViewById;
                ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/finder/feed/FinderTimelinePresenter", "checkNoMoreFooter", "(Lcom/tencent/mm/view/RefreshLoadMoreLayout$MoreReason;Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                viewFindViewById.setVisibility(((Integer) arrayList.get(0)).intValue());
                ie0.a.f(view, "com/tencent/mm/plugin/finder/feed/FinderTimelinePresenter", "checkNoMoreFooter", "(Lcom/tencent/mm/view/RefreshLoadMoreLayout$MoreReason;Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
            or orVar5 = this.f105318m;
            View viewFindViewById2 = orVar5 != null ? ((gz) orVar5).g().findViewById(R.id.ile) : null;
            if (viewFindViewById2 == null) {
                return;
            }
            ArrayList arrayList2 = new ArrayList();
            ThreadLocal threadLocal2 = je0.c.f279565a;
            arrayList2.add(0);
            Collections.reverse(arrayList2);
            View view2 = viewFindViewById2;
            ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/finder/feed/FinderTimelinePresenter", "checkNoMoreFooter", "(Lcom/tencent/mm/view/RefreshLoadMoreLayout$MoreReason;Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById2.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(view2, "com/tencent/mm/plugin/finder/feed/FinderTimelinePresenter", "checkNoMoreFooter", "(Lcom/tencent/mm/view/RefreshLoadMoreLayout$MoreReason;Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
    }
}
