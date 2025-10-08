package com.tencent.mm.plugin.finder.member.all;

import ah0.v;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.c2;
import androidx.recyclerview.widget.v2;
import bv4.n0;
import c75.s0;
import com.tencent.mm.R;
import com.tencent.mm.app.b0;
import com.tencent.mm.autogen.events.FeedPostProgressEvent;
import com.tencent.mm.autogen.events.FinderMemberActionEvent;
import com.tencent.mm.plugin.finder.feed.model.FinderMemberAllFeedLoader;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import com.tencent.mm.plugin.finder.storage.FinderItem;
import com.tencent.mm.plugin.finder.viewmodel.component.y7;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.widget.dialog.i1;
import d05.z;
import dl.ha;
import dl.ic;
import dl2.c0;
import dz0.w6;
import java.util.ArrayList;
import ph5.b1;
import pp2.f5;
import sf2.v0;
import tw4.o4;
import tw4.r4;
import tw4.s4;
import tw4.t4;
import tw4.u7;
import wq4.al2;
import xm2.j7;

/* loaded from: classes2.dex */
public final class m extends com.tencent.mm.plugin.finder.member.question.c implements gj2.a {

    /* renamed from: d */
    public final MMActivity f114163d;

    /* renamed from: e */
    public final String f114164e;

    /* renamed from: f */
    public final FinderMemberAllFeedLoader f114165f;

    /* renamed from: g */
    public q f114166g;

    /* renamed from: h */
    public a f114167h;

    /* renamed from: i */
    public boolean f114168i;

    /* renamed from: m */
    public final FinderMemberAllPresenter$feedProgressListener$1 f114169m;

    /* renamed from: n */
    public final FinderMemberAllPresenter$memberManagerListener$1 f114170n;

    /* renamed from: o */
    public final v2 f114171o;

    /* renamed from: p */
    public final j7 f114172p;

    public m(MMActivity context, String authorFinderUsername, FinderMemberAllFeedLoader feedLoader) {
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(authorFinderUsername, "authorFinderUsername");
        kotlin.jvm.internal.o.g(feedLoader, "feedLoader");
        this.f114163d = context;
        this.f114164e = authorFinderUsername;
        this.f114165f = feedLoader;
        this.f114168i = true;
        b0 b0Var = b0.f50648d;
        this.f114169m = new IListener<FeedPostProgressEvent>(b0Var) { // from class: com.tencent.mm.plugin.finder.member.all.FinderMemberAllPresenter$feedProgressListener$1
            public FinderMemberAllPresenter$feedProgressListener$1(b0 b0Var2) {
                super(b0Var2);
                this.__eventId = 1870727551;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                FeedPostProgressEvent event = (FeedPostProgressEvent) iEvent;
                kotlin.jvm.internal.o.g(event, "event");
                StringBuilder sb6 = new StringBuilder("feedProgressListener localId:");
                ha haVar = event.f51597g;
                sb6.append(haVar.f213014a);
                sb6.append(", progress:");
                sb6.append(haVar.f213015b);
                m2.j("Finder.FinderMemberAllPresenter", sb6.toString(), null);
                this.f114143d.f114165f.updateProgressByLocalId(haVar.f213014a);
                return true;
            }
        };
        this.f114170n = new IListener<FinderMemberActionEvent>(b0Var2) { // from class: com.tencent.mm.plugin.finder.member.all.FinderMemberAllPresenter$memberManagerListener$1
            public FinderMemberAllPresenter$memberManagerListener$1(b0 b0Var2) {
                super(b0Var2);
                this.__eventId = -372620460;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                RecyclerView recyclerView;
                c2 adapter;
                FinderMemberActionEvent event = (FinderMemberActionEvent) iEvent;
                kotlin.jvm.internal.o.g(event, "event");
                StringBuilder sb6 = new StringBuilder("memberManagerListener username:");
                ic icVar = event.f51649g;
                sb6.append(icVar.f213140a);
                sb6.append(", operationType:");
                sb6.append(icVar.f213141b);
                m2.j("Finder.FinderMemberAllPresenter", sb6.toString(), null);
                if (icVar.f213141b == 2) {
                    String str = icVar.f213140a;
                    if (!(str == null || str.length() == 0)) {
                        m mVar = this.f114144d;
                        v.a0(mVar.f114165f.getDataListJustForAdapter(), new k(event));
                        q qVar = mVar.f114166g;
                        if (qVar != null && (recyclerView = qVar.a().getRecyclerView()) != null && (adapter = recyclerView.getAdapter()) != null) {
                            adapter.notifyDataSetChanged();
                        }
                    }
                }
                return true;
            }
        };
        this.f114171o = new v2();
        this.f114172p = new j7(0, 1, null);
    }

    @Override // com.tencent.mm.plugin.finder.feed.j8
    /* renamed from: F1 */
    public j7 getP() {
        return this.f114172p;
    }

    @Override // com.tencent.mm.plugin.finder.feed.j8
    public s4 F2(i1 bottomSheet, BaseFinderFeed feed, int i16, s0 holder) {
        kotlin.jvm.internal.o.g(bottomSheet, "bottomSheet");
        kotlin.jvm.internal.o.g(feed, "feed");
        kotlin.jvm.internal.o.g(holder, "holder");
        return f.f114151a;
    }

    @Override // com.tencent.mm.plugin.finder.feed.j8
    public o4 N3(BaseFinderFeed feed, i1 sheet, s0 holder) {
        kotlin.jvm.internal.o.g(feed, "feed");
        kotlin.jvm.internal.o.g(sheet, "sheet");
        kotlin.jvm.internal.o.g(holder, "holder");
        return d.f114148d;
    }

    @Override // com.tencent.mm.plugin.finder.feed.j8
    public void S0(BaseFinderFeed feed, boolean z16, int i16, al2 al2Var) {
        kotlin.jvm.internal.o.g(feed, "feed");
    }

    @Override // com.tencent.mm.plugin.finder.feed.j8
    public o4 Y(BaseFinderFeed feed, i1 sheet) {
        kotlin.jvm.internal.o.g(feed, "feed");
        kotlin.jvm.internal.o.g(sheet, "sheet");
        return new e(feed, this);
    }

    @Override // com.tencent.mm.plugin.finder.feed.j8
    /* renamed from: Z1 */
    public v2 getD() {
        return this.f114171o;
    }

    @Override // com.tencent.mm.plugin.finder.feed.j8
    public boolean b0() {
        return false;
    }

    @Override // com.tencent.mm.plugin.finder.feed.j8
    public com.tencent.mm.plugin.finder.view.s4 c2() {
        MMActivity activity = this.f114163d;
        kotlin.jvm.internal.o.g(activity, "activity");
        com.tencent.mm.plugin.finder.view.s4 s4VarC3 = ((y7) z.f207384a.a(activity).a(y7.class)).C3();
        return s4VarC3 == null ? new com.tencent.mm.plugin.finder.view.s4() : s4VarC3;
    }

    @Override // com.tencent.mm.plugin.finder.feed.j8
    public void f5(BaseFinderFeed feed, boolean z16, boolean z17, int i16, boolean z18) {
        kotlin.jvm.internal.o.g(feed, "feed");
    }

    @Override // com.tencent.mm.plugin.finder.feed.j8
    public void g3(FinderItem feed, boolean z16, s0 s0Var, int i16) {
        kotlin.jvm.internal.o.g(feed, "feed");
        if (s0Var == null) {
            return;
        }
        v0.f355628a.c(this.f114163d, feed, z16, 2, i16, this.f114164e);
        if ((!((w6) ((f5) n0.c(f5.class))).xg()) && z16) {
            String strD = c0.f214813a.d("FinderObjectDynamicItemKey_FinderNoFinderUserFavToast");
            MMActivity mMActivity = this.f114163d;
            if (strD == null) {
                strD = mMActivity.getString(R.string.er_);
                kotlin.jvm.internal.o.f(strD, "getString(...)");
            }
            u7.makeText(mMActivity, strD, 0).show();
        }
        ((kq1.a) ((lq1.v) n0.c(lq1.v.class))).hc("feed_fav_click", s0Var.n(R.id.ng5), b1.d(new oh5.l("is_action_fav", Integer.valueOf(z16 ? 1 : 0))), 24617);
    }

    @Override // com.tencent.mm.plugin.finder.feed.j8
    /* renamed from: getActivity */
    public MMActivity getF115726d() {
        return this.f114163d;
    }

    @Override // com.tencent.mm.plugin.finder.feed.j8
    public t4 j4(BaseFinderFeed feed, int i16, s0 holder, di5.a aVar) {
        kotlin.jvm.internal.o.g(feed, "feed");
        kotlin.jvm.internal.o.g(holder, "holder");
        return g.f114152d;
    }

    @Override // gj2.a
    public void onDetach() {
        this.f114169m.dead();
        this.f114170n.dead();
        FinderMemberAllFeedLoader finderMemberAllFeedLoader = this.f114165f;
        finderMemberAllFeedLoader.onDead();
        a aVar = this.f114167h;
        if (aVar == null) {
            kotlin.jvm.internal.o.o("actionCallback");
            throw null;
        }
        finderMemberAllFeedLoader.unregister(aVar);
        ArrayList arrayList = com.tencent.mm.plugin.finder.member.convert.e.f114210a;
        com.tencent.mm.plugin.finder.member.convert.e.f114210a.clear();
    }

    @Override // com.tencent.mm.plugin.finder.feed.j8
    public t4 q0(BaseFinderFeed feed, s0 holder) {
        kotlin.jvm.internal.o.g(feed, "feed");
        kotlin.jvm.internal.o.g(holder, "holder");
        return new j(feed, this, holder);
    }

    @Override // com.tencent.mm.plugin.finder.feed.j8
    public r4 q6(BaseFinderFeed feed, i1 sheet) {
        kotlin.jvm.internal.o.g(feed, "feed");
        kotlin.jvm.internal.o.g(sheet, "sheet");
        return h.f114153a;
    }

    @Override // com.tencent.mm.plugin.finder.feed.j8
    public o4 t1(BaseFinderFeed feed, i1 sheet) {
        kotlin.jvm.internal.o.g(feed, "feed");
        kotlin.jvm.internal.o.g(sheet, "sheet");
        return c.f114147d;
    }

    @Override // com.tencent.mm.plugin.finder.feed.j8
    public void w0(BaseFinderFeed feed) {
        kotlin.jvm.internal.o.g(feed, "feed");
    }

    @Override // com.tencent.mm.plugin.finder.feed.j8
    public o4 y4(BaseFinderFeed feed, i1 sheet, int i16) {
        kotlin.jvm.internal.o.g(feed, "feed");
        kotlin.jvm.internal.o.g(sheet, "sheet");
        return b.f114146d;
    }
}
