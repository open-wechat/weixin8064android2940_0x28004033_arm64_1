package com.tencent.mm.plugin.finder.feed;

import android.content.res.Resources;
import com.tencent.mm.plugin.finder.feed.model.BaseFinderFeedLoader;
import com.tencent.mm.plugin.finder.feed.model.internal.BaseFeedLoader;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import com.tencent.mm.ui.MMActivity;
import org.json.JSONException;
import wq4.al2;

/* loaded from: classes2.dex */
public final class h8 extends ji {

    /* renamed from: t, reason: collision with root package name */
    public final int f101023t;

    /* renamed from: u, reason: collision with root package name */
    public final com.tencent.mm.plugin.finder.feed.model.m0 f101024u;

    /* renamed from: v, reason: collision with root package name */
    public final pp2.i7 f101025v;

    /* renamed from: w, reason: collision with root package name */
    public h42.d f101026w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h8(MMActivity context, int i16) {
        super(context);
        kotlin.jvm.internal.o.g(context, "context");
        this.f101023t = i16;
        this.f101024u = ((com.tencent.mm.plugin.finder.viewmodel.component.a8) d05.z.f207384a.a(context).a(com.tencent.mm.plugin.finder.viewmodel.component.a8.class)).f125721d;
        this.f101025v = ((p62.b4) ((pp2.h7) d05.z.f207384a.a(context).c(pp2.h7.class))).f324651d;
    }

    @Override // com.tencent.mm.plugin.finder.feed.l0
    public void L() {
        BaseFeedLoader baseFeedLoader = this.f101244s;
        if (baseFeedLoader != null) {
            BaseFeedLoader.requestLoadMore$default(baseFeedLoader, false, 1, null);
        }
    }

    @Override // com.tencent.mm.plugin.finder.feed.l0
    public void i(BaseFinderFeed feed, tw4.g4 menu, com.tencent.mm.ui.widget.dialog.i1 sheet, int i16) throws JSONException, Resources.NotFoundException {
        kotlin.jvm.internal.o.g(feed, "feed");
        kotlin.jvm.internal.o.g(menu, "menu");
        kotlin.jvm.internal.o.g(sheet, "sheet");
        super.i(feed, menu, sheet, i16);
        if (j42.i0.a(feed.getFeedObject().getFeedObject())) {
            jm2.o oVar = jm2.o.f281160e;
            if (!jm2.o.f281160e.c(feed.getFeedObject().getFeedObject())) {
                o0("fav", false, i16);
            } else {
                o0("unfav", false, i16);
            }
        }
        MMActivity activity = this.f101370d;
        kotlin.jvm.internal.o.g(activity, "activity");
        fk2.p5.f230556a.d(((com.tencent.mm.plugin.finder.viewmodel.component.jz) d05.z.f207384a.a(activity).a(com.tencent.mm.plugin.finder.viewmodel.component.jz.class)).J3(), i16 == 1 ? "forward" : "tridot", true, new lf0.g());
    }

    @Override // com.tencent.mm.plugin.finder.feed.l0
    public void k0() {
    }

    @Override // com.tencent.mm.plugin.finder.feed.ji
    public void n0(BaseFinderFeedLoader model, mi callback) {
        h42.c cVarO0;
        h42.c cVarO02;
        h42.c cVarO03;
        kotlin.jvm.internal.o.g(model, "model");
        kotlin.jvm.internal.o.g(callback, "callback");
        super.n0(model, callback);
        f8 f8Var = new f8(this);
        com.tencent.mm.plugin.finder.feed.model.m0 m0Var = this.f101024u;
        m0Var.v0(this.f101023t, this.f101371e, f8Var);
        com.tencent.mm.plugin.finder.viewmodel.component.fz fzVar = com.tencent.mm.plugin.finder.viewmodel.component.jz.f126821y1;
        MMActivity activity = this.f101370d;
        com.tencent.mm.plugin.finder.viewmodel.component.jz jzVarF = fzVar.f(activity);
        if (jzVarF != null && (cVarO03 = pp2.k9.O0(jzVarF, 0, 1, null)) != null) {
            cVarO03.a(m0Var);
        }
        kotlin.jvm.internal.o.g(activity, "activity");
        this.f101026w = new fk2.m3(((com.tencent.mm.plugin.finder.viewmodel.component.jz) d05.z.f207384a.a(activity).a(com.tencent.mm.plugin.finder.viewmodel.component.jz.class)).J3()).f230475b;
        com.tencent.mm.plugin.finder.viewmodel.component.jz jzVarF2 = fzVar.f(activity);
        if (jzVarF2 != null && (cVarO02 = pp2.k9.O0(jzVarF2, 0, 1, null)) != null) {
            h42.d dVar = this.f101026w;
            if (dVar == null) {
                kotlin.jvm.internal.o.o("observerForExposeReport");
                throw null;
            }
            cVarO02.a(dVar);
        }
        pp2.i7 i7Var = this.f101025v;
        g8 g8Var = new g8(this);
        r0 r0Var = this.f101373g;
        ((com.tencent.mm.plugin.finder.feed.model.e4) i7Var).x0(g8Var, r0Var != null ? r0Var.getRecyclerView() : null);
        com.tencent.mm.plugin.finder.viewmodel.component.jz jzVarF3 = fzVar.f(activity);
        if (jzVarF3 == null || (cVarO0 = pp2.k9.O0(jzVarF3, 0, 1, null)) == null) {
            return;
        }
        com.tencent.mm.plugin.finder.feed.model.e4 e4Var = (com.tencent.mm.plugin.finder.feed.model.e4) i7Var;
        e4Var.getClass();
        cVarO0.a(e4Var);
    }

    public final void o0(String str, boolean z16, int i16) throws JSONException {
        MMActivity activity = this.f101370d;
        kotlin.jvm.internal.o.g(activity, "activity");
        al2 al2VarJ3 = ((com.tencent.mm.plugin.finder.viewmodel.component.jz) d05.z.f207384a.a(activity).a(com.tencent.mm.plugin.finder.viewmodel.component.jz.class)).J3();
        lf0.g gVar = new lf0.g();
        gVar.h("ref_eid", i16 == 1 ? "forward" : "tridot");
        fk2.p5.f230556a.d(al2VarJ3, str, z16, gVar);
    }

    @Override // com.tencent.mm.plugin.finder.feed.ji, com.tencent.mm.plugin.finder.feed.l0, gj2.a
    public void onDetach() {
        h42.c cVarO0;
        h42.c cVarO02;
        h42.c cVarO03;
        com.tencent.mm.plugin.finder.feed.model.m0 m0Var = this.f101024u;
        m0Var.onDetach();
        com.tencent.mm.plugin.finder.viewmodel.component.fz fzVar = com.tencent.mm.plugin.finder.viewmodel.component.jz.f126821y1;
        MMActivity mMActivity = this.f101370d;
        com.tencent.mm.plugin.finder.viewmodel.component.jz jzVarF = fzVar.f(mMActivity);
        if (jzVarF != null && (cVarO03 = pp2.k9.O0(jzVarF, 0, 1, null)) != null) {
            cVarO03.d(m0Var);
        }
        pp2.i7 i7Var = this.f101025v;
        ((com.tencent.mm.plugin.finder.feed.model.e4) i7Var).onDetach();
        com.tencent.mm.plugin.finder.viewmodel.component.jz jzVarF2 = fzVar.f(mMActivity);
        if (jzVarF2 != null && (cVarO02 = pp2.k9.O0(jzVarF2, 0, 1, null)) != null) {
            com.tencent.mm.plugin.finder.feed.model.e4 e4Var = (com.tencent.mm.plugin.finder.feed.model.e4) i7Var;
            e4Var.getClass();
            cVarO02.d(e4Var);
        }
        com.tencent.mm.plugin.finder.viewmodel.component.jz jzVarF3 = fzVar.f(mMActivity);
        if (jzVarF3 != null && (cVarO0 = pp2.k9.O0(jzVarF3, 0, 1, null)) != null) {
            h42.d dVar = this.f101026w;
            if (dVar == null) {
                kotlin.jvm.internal.o.o("observerForExposeReport");
                throw null;
            }
            cVarO0.d(dVar);
        }
        super.onDetach();
    }

    @Override // com.tencent.mm.plugin.finder.feed.l0
    public void onRefreshEnd(s65.q3 reason) {
        kotlin.jvm.internal.o.g(reason, "reason");
        bv4.m mVarC = bv4.n0.c(pp2.qa.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        pp2.qa qaVar = (pp2.qa) mVarC;
        r0 r0Var = this.f101373g;
        pp2.qa.K3(qaVar, r0Var != null ? r0Var.getRecyclerView() : null, yc2.u1.f434587g, "21", yc2.w.f434645g, 0, 0L, 0, 112, null);
    }
}
