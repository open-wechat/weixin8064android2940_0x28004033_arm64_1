package com.tencent.mm.plugin.finder.member.question;

import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.c2;
import androidx.recyclerview.widget.v2;
import bv4.n0;
import c75.s0;
import com.tencent.mm.R;
import com.tencent.mm.app.b0;
import com.tencent.mm.autogen.events.FeedPostProgressEvent;
import com.tencent.mm.autogen.events.FinderMemberActionEvent;
import com.tencent.mm.plugin.finder.feed.model.FinderMemberQAFeedLoader;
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
public final class s extends c implements gj2.a {

    /* renamed from: d */
    public final MMActivity f114420d;

    /* renamed from: e */
    public final String f114421e;

    /* renamed from: f */
    public final FinderMemberQAFeedLoader f114422f;

    /* renamed from: g */
    public w f114423g;

    /* renamed from: h */
    public d f114424h;

    /* renamed from: i */
    public long f114425i;

    /* renamed from: m */
    public boolean f114426m;

    /* renamed from: n */
    public final FinderMemberQAPresenter$feedProgressListener$1 f114427n;

    /* renamed from: o */
    public final FinderMemberQAPresenter$memberManagerListener$1 f114428o;

    /* renamed from: p */
    public final v2 f114429p;

    /* renamed from: q */
    public final j7 f114430q;

    public s(MMActivity context, String authorFinderUsername, FinderMemberQAFeedLoader feedLoader) {
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(authorFinderUsername, "authorFinderUsername");
        kotlin.jvm.internal.o.g(feedLoader, "feedLoader");
        this.f114420d = context;
        this.f114421e = authorFinderUsername;
        this.f114422f = feedLoader;
        this.f114426m = true;
        b0 b0Var = b0.f50648d;
        this.f114427n = new IListener<FeedPostProgressEvent>(b0Var) { // from class: com.tencent.mm.plugin.finder.member.question.FinderMemberQAPresenter$feedProgressListener$1
            public FinderMemberQAPresenter$feedProgressListener$1(b0 b0Var2) {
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
                m2.j("Finder.FinderQAPresenter", sb6.toString(), null);
                this.f114394d.f114422f.updateProgressByLocalId(haVar.f213014a);
                return true;
            }
        };
        this.f114428o = new IListener<FinderMemberActionEvent>(b0Var2) { // from class: com.tencent.mm.plugin.finder.member.question.FinderMemberQAPresenter$memberManagerListener$1
            public FinderMemberQAPresenter$memberManagerListener$1(b0 b0Var2) {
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
                m2.j("Finder.FinderQAPresenter", sb6.toString(), null);
                if (icVar.f213141b == 2) {
                    String str = icVar.f213140a;
                    if (!(str == null || str.length() == 0)) {
                        s sVar = this.f114395d;
                        ah0.v.a0(sVar.f114422f.getDataListJustForAdapter(), new p(event));
                        w wVar = sVar.f114423g;
                        if (wVar != null && (recyclerView = wVar.a().getRecyclerView()) != null && (adapter = recyclerView.getAdapter()) != null) {
                            adapter.notifyDataSetChanged();
                        }
                    }
                }
                return true;
            }
        };
        this.f114429p = new v2();
        this.f114430q = new j7(0, 1, null);
    }

    @Override // com.tencent.mm.plugin.finder.feed.j8
    /* renamed from: F1 */
    public j7 getP() {
        return this.f114430q;
    }

    @Override // com.tencent.mm.plugin.finder.feed.j8
    public s4 F2(i1 bottomSheet, BaseFinderFeed feed, int i16, s0 holder) {
        kotlin.jvm.internal.o.g(bottomSheet, "bottomSheet");
        kotlin.jvm.internal.o.g(feed, "feed");
        kotlin.jvm.internal.o.g(holder, "holder");
        return i.f114404a;
    }

    @Override // com.tencent.mm.plugin.finder.feed.j8
    public o4 N3(BaseFinderFeed feed, i1 sheet, s0 holder) {
        kotlin.jvm.internal.o.g(feed, "feed");
        kotlin.jvm.internal.o.g(sheet, "sheet");
        kotlin.jvm.internal.o.g(holder, "holder");
        return g.f114401d;
    }

    @Override // com.tencent.mm.plugin.finder.feed.j8
    public void S0(BaseFinderFeed feed, boolean z16, int i16, al2 al2Var) {
        kotlin.jvm.internal.o.g(feed, "feed");
    }

    @Override // com.tencent.mm.plugin.finder.feed.j8
    public o4 Y(BaseFinderFeed feed, i1 sheet) {
        kotlin.jvm.internal.o.g(feed, "feed");
        kotlin.jvm.internal.o.g(sheet, "sheet");
        return new h(this, feed);
    }

    @Override // com.tencent.mm.plugin.finder.feed.j8
    /* renamed from: Z1 */
    public v2 getD() {
        return this.f114429p;
    }

    @Override // com.tencent.mm.plugin.finder.feed.j8
    public boolean b0() {
        return false;
    }

    @Override // com.tencent.mm.plugin.finder.feed.j8
    public com.tencent.mm.plugin.finder.view.s4 c2() {
        MMActivity activity = this.f114420d;
        kotlin.jvm.internal.o.g(activity, "activity");
        com.tencent.mm.plugin.finder.view.s4 s4VarC3 = ((y7) z.f207384a.a(activity).a(y7.class)).C3();
        return s4VarC3 == null ? new com.tencent.mm.plugin.finder.view.s4() : s4VarC3;
    }

    public final boolean f() {
        MMActivity mMActivity = this.f114420d;
        return kotlin.jvm.internal.o.b(this.f114421e, mMActivity != null ? np2.c.e(mMActivity) : null);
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
        v0.f355628a.c(this.f114420d, feed, z16, 2, i16, this.f114421e);
        if ((!((w6) ((f5) n0.c(f5.class))).xg()) && z16) {
            String strD = c0.f214813a.d("FinderObjectDynamicItemKey_FinderNoFinderUserFavToast");
            MMActivity mMActivity = this.f114420d;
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
        return this.f114420d;
    }

    @Override // com.tencent.mm.plugin.finder.feed.j8
    public t4 j4(BaseFinderFeed feed, int i16, s0 holder, di5.a aVar) {
        kotlin.jvm.internal.o.g(feed, "feed");
        kotlin.jvm.internal.o.g(holder, "holder");
        return j.f114405d;
    }

    @Override // gj2.a
    public void onDetach() {
        this.f114427n.dead();
        this.f114428o.dead();
        FinderMemberQAFeedLoader finderMemberQAFeedLoader = this.f114422f;
        finderMemberQAFeedLoader.onDead();
        d dVar = this.f114424h;
        if (dVar == null) {
            kotlin.jvm.internal.o.o("actionCallback");
            throw null;
        }
        finderMemberQAFeedLoader.unregister(dVar);
        ArrayList arrayList = com.tencent.mm.plugin.finder.member.convert.e.f114210a;
        com.tencent.mm.plugin.finder.member.convert.e.f114210a.clear();
    }

    @Override // com.tencent.mm.plugin.finder.feed.j8
    public t4 q0(BaseFinderFeed feed, s0 holder) {
        kotlin.jvm.internal.o.g(feed, "feed");
        kotlin.jvm.internal.o.g(holder, "holder");
        return new o(this, feed, holder);
    }

    @Override // com.tencent.mm.plugin.finder.feed.j8
    public r4 q6(BaseFinderFeed feed, i1 sheet) {
        kotlin.jvm.internal.o.g(feed, "feed");
        kotlin.jvm.internal.o.g(sheet, "sheet");
        return k.f114406a;
    }

    @Override // com.tencent.mm.plugin.finder.feed.j8
    public o4 t1(BaseFinderFeed feed, i1 sheet) {
        kotlin.jvm.internal.o.g(feed, "feed");
        kotlin.jvm.internal.o.g(sheet, "sheet");
        return f.f114400d;
    }

    @Override // com.tencent.mm.plugin.finder.feed.j8
    public void w0(BaseFinderFeed feed) {
        kotlin.jvm.internal.o.g(feed, "feed");
    }

    @Override // com.tencent.mm.plugin.finder.feed.j8
    public o4 y4(BaseFinderFeed feed, i1 sheet, int i16) {
        kotlin.jvm.internal.o.g(feed, "feed");
        kotlin.jvm.internal.o.g(sheet, "sheet");
        return e.f114399d;
    }
}
