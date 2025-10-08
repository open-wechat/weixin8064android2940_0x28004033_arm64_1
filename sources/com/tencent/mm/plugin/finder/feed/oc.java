package com.tencent.mm.plugin.finder.feed;

import android.content.res.Resources;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.feed.model.BaseFinderFeedLoader;
import com.tencent.mm.plugin.finder.feed.model.internal.BaseFeedLoader;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import com.tencent.mm.ui.MMActivity;
import org.json.JSONException;

/* loaded from: classes2.dex */
public final class oc extends ji {

    /* renamed from: t, reason: collision with root package name */
    public final int f102779t;

    /* renamed from: u, reason: collision with root package name */
    public final com.tencent.mm.plugin.finder.feed.model.m0 f102780u;

    /* renamed from: v, reason: collision with root package name */
    public final pp2.i7 f102781v;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public oc(MMActivity context, int i16, int i17, int i18, kotlin.jvm.internal.i iVar) {
        super(context);
        i17 = (i18 & 4) != 0 ? 0 : i17;
        kotlin.jvm.internal.o.g(context, "context");
        this.f102779t = i16;
        this.f101376m = i17;
        d05.z zVar = d05.z.f207384a;
        this.f102780u = ((com.tencent.mm.plugin.finder.viewmodel.component.a8) zVar.a(context).a(com.tencent.mm.plugin.finder.viewmodel.component.a8.class)).f125721d;
        this.f102781v = ((p62.b4) ((pp2.h7) zVar.a(context).c(pp2.h7.class))).f324651d;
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
        fk2.p1.o(fk2.p1.f230543a, 2, false, null, false, 0L, false, 60, null);
    }

    @Override // com.tencent.mm.plugin.finder.feed.l0
    public void k(BaseFinderFeed feed, tw4.g4 menu, com.tencent.mm.ui.widget.dialog.i1 sheet, c75.s0 holder) throws JSONException, Resources.NotFoundException {
        kotlin.jvm.internal.o.g(feed, "feed");
        kotlin.jvm.internal.o.g(menu, "menu");
        kotlin.jvm.internal.o.g(sheet, "sheet");
        kotlin.jvm.internal.o.g(holder, "holder");
        super.k(feed, menu, sheet, holder);
        if (j42.w.i(feed)) {
            return;
        }
        menu.g(99, this.f101370d.getString(R.string.gyz), md2.j4.f304079a.C(feed) ? R.raw.finder_live_dislike : R.raw.finder_feed_dislike_new);
    }

    @Override // com.tencent.mm.plugin.finder.feed.l0
    public void k0() {
    }

    @Override // com.tencent.mm.plugin.finder.feed.ji
    public void n0(BaseFinderFeedLoader model, mi callback) {
        h42.c cVarO0;
        h42.c cVarO02;
        kotlin.jvm.internal.o.g(model, "model");
        kotlin.jvm.internal.o.g(callback, "callback");
        super.n0(model, callback);
        mc mcVar = new mc(this);
        com.tencent.mm.plugin.finder.feed.model.m0 m0Var = this.f102780u;
        m0Var.v0(this.f102779t, this.f101371e, mcVar);
        MMActivity context = this.f101370d;
        kotlin.jvm.internal.o.g(context, "context");
        com.tencent.mm.plugin.finder.viewmodel.component.jz jzVar = (com.tencent.mm.plugin.finder.viewmodel.component.jz) d05.z.f207384a.a(context).a(com.tencent.mm.plugin.finder.viewmodel.component.jz.class);
        if (jzVar != null && (cVarO02 = pp2.k9.O0(jzVar, 0, 1, null)) != null) {
            cVarO02.a(m0Var);
        }
        pp2.i7 i7Var = this.f102781v;
        nc ncVar = new nc(this);
        r0 r0Var = this.f101373g;
        ((com.tencent.mm.plugin.finder.feed.model.e4) i7Var).x0(ncVar, r0Var != null ? r0Var.getRecyclerView() : null);
        kotlin.jvm.internal.o.g(context, "context");
        com.tencent.mm.plugin.finder.viewmodel.component.jz jzVar2 = (com.tencent.mm.plugin.finder.viewmodel.component.jz) d05.z.f207384a.a(context).a(com.tencent.mm.plugin.finder.viewmodel.component.jz.class);
        if (jzVar2 == null || (cVarO0 = pp2.k9.O0(jzVar2, 0, 1, null)) == null) {
            return;
        }
        com.tencent.mm.plugin.finder.feed.model.e4 e4Var = (com.tencent.mm.plugin.finder.feed.model.e4) i7Var;
        e4Var.getClass();
        cVarO0.a(e4Var);
    }

    @Override // com.tencent.mm.plugin.finder.feed.ji, com.tencent.mm.plugin.finder.feed.l0, gj2.a
    public void onDetach() {
        h42.c cVarO0;
        h42.c cVarO02;
        com.tencent.mm.plugin.finder.feed.model.m0 m0Var = this.f102780u;
        m0Var.onDetach();
        com.tencent.mm.plugin.finder.viewmodel.component.fz fzVar = com.tencent.mm.plugin.finder.viewmodel.component.jz.f126821y1;
        MMActivity mMActivity = this.f101370d;
        com.tencent.mm.plugin.finder.viewmodel.component.jz jzVarF = fzVar.f(mMActivity);
        if (jzVarF != null && (cVarO02 = pp2.k9.O0(jzVarF, 0, 1, null)) != null) {
            cVarO02.d(m0Var);
        }
        pp2.i7 i7Var = this.f102781v;
        ((com.tencent.mm.plugin.finder.feed.model.e4) i7Var).onDetach();
        com.tencent.mm.plugin.finder.viewmodel.component.jz jzVarF2 = fzVar.f(mMActivity);
        if (jzVarF2 != null && (cVarO0 = pp2.k9.O0(jzVarF2, 0, 1, null)) != null) {
            com.tencent.mm.plugin.finder.feed.model.e4 e4Var = (com.tencent.mm.plugin.finder.feed.model.e4) i7Var;
            e4Var.getClass();
            cVarO0.d(e4Var);
        }
        fk2.p1 p1Var = fk2.p1.f230543a;
        com.tencent.mm.plugin.finder.viewmodel.component.jz jzVarF3 = fzVar.f(mMActivity);
        p1Var.x(2, jzVarF3 != null ? jzVarF3.J3() : null);
        super.onDetach();
    }

    @Override // com.tencent.mm.plugin.finder.feed.l0
    public void onRefreshEnd(s65.q3 reason) {
        kotlin.jvm.internal.o.g(reason, "reason");
        fk2.p1 p1Var = fk2.p1.f230543a;
        MMActivity activity = this.f101370d;
        kotlin.jvm.internal.o.g(activity, "activity");
        fk2.p1.o(p1Var, 2, false, ((com.tencent.mm.plugin.finder.viewmodel.component.jz) d05.z.f207384a.a(activity).a(com.tencent.mm.plugin.finder.viewmodel.component.jz.class)).J3(), false, 0L, false, 56, null);
        bv4.m mVarC = bv4.n0.c(pp2.qa.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        pp2.qa.K3((pp2.qa) mVarC, null, yc2.u1.f434586f, "16", yc2.w.f434645g, 0, 0L, 0, 112, null);
    }
}
