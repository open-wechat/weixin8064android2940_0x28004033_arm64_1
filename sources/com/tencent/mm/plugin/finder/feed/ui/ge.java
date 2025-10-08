package com.tencent.mm.plugin.finder.feed.ui;

import android.content.res.Resources;
import com.tencent.mm.plugin.finder.feed.model.BaseFinderFeedLoader;
import com.tencent.mm.plugin.finder.feed.model.internal.BaseFeedLoader;
import com.tencent.mm.plugin.finder.feed.model.internal.Dispatcher;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import com.tencent.mm.plugin.finder.viewmodel.component.fz;
import com.tencent.mm.plugin.finder.viewmodel.component.jz;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.view.RefreshLoadMoreLayout;
import java.util.List;
import org.json.JSONException;

/* loaded from: classes2.dex */
public final class ge extends com.tencent.mm.plugin.finder.feed.ji {

    /* renamed from: t */
    public final int f104328t;

    /* renamed from: u */
    public final List f104329u;

    /* renamed from: v */
    public final long f104330v;

    /* renamed from: w */
    public final com.tencent.mm.plugin.finder.feed.model.m0 f104331w;

    /* renamed from: x */
    public final pp2.i7 f104332x;

    /* renamed from: y */
    public h42.d f104333y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ge(MMActivity context, int i16, List feedIdList, int i17, int i18, long j16, boolean z16) {
        super(context);
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(feedIdList, "feedIdList");
        this.f104328t = i16;
        this.f104329u = feedIdList;
        this.f104330v = j16;
        this.f104331w = ((com.tencent.mm.plugin.finder.viewmodel.component.a8) d05.z.f207384a.a(context).a(com.tencent.mm.plugin.finder.viewmodel.component.a8.class)).f125721d;
        this.f104332x = ((p62.b4) ((pp2.h7) d05.z.f207384a.a(context).c(pp2.h7.class))).f324651d;
    }

    @Override // com.tencent.mm.plugin.finder.feed.ji, com.tencent.mm.plugin.finder.feed.l0
    public void J() {
        RefreshLoadMoreLayout refreshLoadMoreLayoutL;
        BaseFeedLoader baseFeedLoader;
        com.tencent.mm.plugin.finder.feed.r0 r0Var = this.f101373g;
        if (r0Var != null && (refreshLoadMoreLayoutL = r0Var.l()) != null && (baseFeedLoader = this.f101244s) != null) {
            Dispatcher.register$default(baseFeedLoader, refreshLoadMoreLayoutL, false, 2, null);
        }
        com.tencent.mm.plugin.finder.feed.r0 r0Var2 = this.f101373g;
        kotlin.jvm.internal.o.d(r0Var2);
        BaseFeedLoader baseFeedLoader2 = this.f101244s;
        kotlin.jvm.internal.o.d(baseFeedLoader2);
        r0Var2.n(baseFeedLoader2.getDataListJustForAdapter());
    }

    @Override // com.tencent.mm.plugin.finder.feed.l0
    public void L() {
        BaseFeedLoader baseFeedLoader = this.f101244s;
        if (baseFeedLoader != null) {
            BaseFeedLoader.requestLoadMore$default(baseFeedLoader, false, 1, null);
        }
    }

    @Override // com.tencent.mm.plugin.finder.feed.l0
    public void V(s65.q3 reason) {
        kotlin.jvm.internal.o.g(reason, "reason");
        ah0.v.V(new ee(this, reason));
    }

    @Override // com.tencent.mm.plugin.finder.feed.l0
    public void i(BaseFinderFeed feed, tw4.g4 menu, com.tencent.mm.ui.widget.dialog.i1 sheet, int i16) throws JSONException, Resources.NotFoundException {
        kotlin.jvm.internal.o.g(feed, "feed");
        kotlin.jvm.internal.o.g(menu, "menu");
        kotlin.jvm.internal.o.g(sheet, "sheet");
        super.i(feed, menu, sheet, i16);
        MMActivity activity = this.f101370d;
        kotlin.jvm.internal.o.g(activity, "activity");
        fk2.p5.f230556a.d(((jz) d05.z.f207384a.a(activity).a(jz.class)).J3(), i16 == 1 ? "forward" : "tridot", true, new lf0.g());
    }

    @Override // com.tencent.mm.plugin.finder.feed.l0
    public void k0() {
        BaseFeedLoader baseFeedLoader = this.f101244s;
        if (baseFeedLoader != null) {
            baseFeedLoader.requestRefresh();
        }
    }

    @Override // com.tencent.mm.plugin.finder.feed.ji
    public void m0() {
        super.m0();
        ah0.v.V(new be(this));
    }

    @Override // com.tencent.mm.plugin.finder.feed.ji
    public void n0(BaseFinderFeedLoader model, com.tencent.mm.plugin.finder.feed.mi callback) {
        h42.c cVarO0;
        h42.c cVarO02;
        h42.c cVarO03;
        kotlin.jvm.internal.o.g(model, "model");
        kotlin.jvm.internal.o.g(callback, "callback");
        super.n0(model, callback);
        ce ceVar = new ce(this);
        com.tencent.mm.plugin.finder.feed.model.m0 m0Var = this.f104331w;
        m0Var.v0(this.f104328t, this.f101371e, ceVar);
        fz fzVar = jz.f126821y1;
        MMActivity activity = this.f101370d;
        jz jzVarF = fzVar.f(activity);
        if (jzVarF != null && (cVarO03 = pp2.k9.O0(jzVarF, 0, 1, null)) != null) {
            cVarO03.a(m0Var);
        }
        kotlin.jvm.internal.o.g(activity, "activity");
        this.f104333y = new fk2.m3(((jz) d05.z.f207384a.a(activity).a(jz.class)).J3()).f230475b;
        jz jzVarF2 = fzVar.f(activity);
        if (jzVarF2 != null && (cVarO02 = pp2.k9.O0(jzVarF2, 0, 1, null)) != null) {
            h42.d dVar = this.f104333y;
            if (dVar == null) {
                kotlin.jvm.internal.o.o("observerForExposeReport");
                throw null;
            }
            cVarO02.a(dVar);
        }
        pp2.i7 i7Var = this.f104332x;
        de deVar = new de(this);
        com.tencent.mm.plugin.finder.feed.r0 r0Var = this.f101373g;
        ((com.tencent.mm.plugin.finder.feed.model.e4) i7Var).x0(deVar, r0Var != null ? r0Var.getRecyclerView() : null);
        jz jzVarF3 = fzVar.f(activity);
        if (jzVarF3 == null || (cVarO0 = pp2.k9.O0(jzVarF3, 0, 1, null)) == null) {
            return;
        }
        com.tencent.mm.plugin.finder.feed.model.e4 e4Var = (com.tencent.mm.plugin.finder.feed.model.e4) i7Var;
        e4Var.getClass();
        cVarO0.a(e4Var);
    }

    @Override // com.tencent.mm.plugin.finder.feed.ji, com.tencent.mm.plugin.finder.feed.l0, gj2.a
    public void onDetach() {
        RefreshLoadMoreLayout refreshLoadMoreLayoutL;
        BaseFeedLoader baseFeedLoader;
        h42.c cVarO0;
        h42.c cVarO02;
        h42.c cVarO03;
        com.tencent.mm.plugin.finder.feed.model.m0 m0Var = this.f104331w;
        m0Var.onDetach();
        fz fzVar = jz.f126821y1;
        MMActivity mMActivity = this.f101370d;
        jz jzVarF = fzVar.f(mMActivity);
        if (jzVarF != null && (cVarO03 = pp2.k9.O0(jzVarF, 0, 1, null)) != null) {
            cVarO03.d(m0Var);
        }
        pp2.i7 i7Var = this.f104332x;
        ((com.tencent.mm.plugin.finder.feed.model.e4) i7Var).onDetach();
        jz jzVarF2 = fzVar.f(mMActivity);
        if (jzVarF2 != null && (cVarO02 = pp2.k9.O0(jzVarF2, 0, 1, null)) != null) {
            com.tencent.mm.plugin.finder.feed.model.e4 e4Var = (com.tencent.mm.plugin.finder.feed.model.e4) i7Var;
            e4Var.getClass();
            cVarO02.d(e4Var);
        }
        jz jzVarF3 = fzVar.f(mMActivity);
        if (jzVarF3 != null && (cVarO0 = pp2.k9.O0(jzVarF3, 0, 1, null)) != null) {
            h42.d dVar = this.f104333y;
            if (dVar == null) {
                kotlin.jvm.internal.o.o("observerForExposeReport");
                throw null;
            }
            cVarO0.d(dVar);
        }
        com.tencent.mm.plugin.finder.feed.r0 r0Var = this.f101373g;
        if (r0Var != null && (refreshLoadMoreLayoutL = r0Var.l()) != null && (baseFeedLoader = this.f101244s) != null) {
            baseFeedLoader.unregister(refreshLoadMoreLayoutL);
        }
        super.onDetach();
    }

    @Override // com.tencent.mm.plugin.finder.feed.l0
    public void onRefreshEnd(s65.q3 reason) {
        kotlin.jvm.internal.o.g(reason, "reason");
        ah0.v.V(new fe(this, reason));
        bv4.m mVarC = bv4.n0.c(pp2.qa.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        pp2.qa qaVar = (pp2.qa) mVarC;
        com.tencent.mm.plugin.finder.feed.r0 r0Var = this.f101373g;
        pp2.qa.K3(qaVar, r0Var != null ? r0Var.getRecyclerView() : null, yc2.u1.f434587g, "21", yc2.w.f434645g, 0, 0L, 0, 112, null);
    }
}
