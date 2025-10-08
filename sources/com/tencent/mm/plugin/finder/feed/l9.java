package com.tencent.mm.plugin.finder.feed;

import com.tencent.mm.plugin.finder.feed.model.BaseFinderFeedLoader;
import com.tencent.mm.plugin.finder.feed.model.internal.BaseFeedLoader;
import com.tencent.mm.ui.MMActivity;

/* loaded from: classes2.dex */
public final class l9 extends ji {

    /* renamed from: t */
    public final int f101405t;

    /* renamed from: u */
    public final boolean f101406u;

    /* renamed from: v */
    public final com.tencent.mm.plugin.finder.feed.model.m0 f101407v;

    /* renamed from: w */
    public final pp2.i7 f101408w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l9(MMActivity context, int i16, boolean z16) {
        super(context);
        kotlin.jvm.internal.o.g(context, "context");
        this.f101405t = i16;
        this.f101406u = z16;
        this.f101407v = ((com.tencent.mm.plugin.finder.viewmodel.component.a8) d05.z.f207384a.a(context).a(com.tencent.mm.plugin.finder.viewmodel.component.a8.class)).f125721d;
        this.f101408w = ((p62.b4) ((pp2.h7) d05.z.f207384a.a(context).c(pp2.h7.class))).f324651d;
    }

    @Override // com.tencent.mm.plugin.finder.feed.l0
    public void L() {
        BaseFeedLoader baseFeedLoader = this.f101244s;
        if (baseFeedLoader != null) {
            BaseFeedLoader.requestLoadMore$default(baseFeedLoader, false, 1, null);
        }
    }

    @Override // com.tencent.mm.plugin.finder.feed.l0
    public void k0() {
        BaseFeedLoader baseFeedLoader;
        if (!this.f101406u || (baseFeedLoader = this.f101244s) == null) {
            return;
        }
        baseFeedLoader.requestRefresh();
    }

    @Override // com.tencent.mm.plugin.finder.feed.ji
    public void n0(BaseFinderFeedLoader model, mi callback) {
        h42.c cVarO0;
        h42.c cVarO02;
        kotlin.jvm.internal.o.g(model, "model");
        kotlin.jvm.internal.o.g(callback, "callback");
        super.n0(model, callback);
        j9 j9Var = new j9(this);
        com.tencent.mm.plugin.finder.feed.model.m0 m0Var = this.f101407v;
        m0Var.v0(this.f101405t, this.f101371e, j9Var);
        MMActivity context = this.f101370d;
        kotlin.jvm.internal.o.g(context, "context");
        com.tencent.mm.plugin.finder.viewmodel.component.jz jzVar = (com.tencent.mm.plugin.finder.viewmodel.component.jz) d05.z.f207384a.a(context).a(com.tencent.mm.plugin.finder.viewmodel.component.jz.class);
        if (jzVar != null && (cVarO02 = pp2.k9.O0(jzVar, 0, 1, null)) != null) {
            cVarO02.a(m0Var);
        }
        pp2.i7 i7Var = this.f101408w;
        k9 k9Var = new k9(this);
        r0 r0Var = this.f101373g;
        ((com.tencent.mm.plugin.finder.feed.model.e4) i7Var).x0(k9Var, r0Var != null ? r0Var.getRecyclerView() : null);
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
        com.tencent.mm.plugin.finder.feed.model.m0 m0Var = this.f101407v;
        m0Var.onDetach();
        MMActivity context = this.f101370d;
        kotlin.jvm.internal.o.g(context, "context");
        com.tencent.mm.plugin.finder.viewmodel.component.jz jzVar = (com.tencent.mm.plugin.finder.viewmodel.component.jz) d05.z.f207384a.a(context).a(com.tencent.mm.plugin.finder.viewmodel.component.jz.class);
        if (jzVar != null && (cVarO02 = pp2.k9.O0(jzVar, 0, 1, null)) != null) {
            cVarO02.d(m0Var);
        }
        pp2.i7 i7Var = this.f101408w;
        ((com.tencent.mm.plugin.finder.feed.model.e4) i7Var).onDetach();
        kotlin.jvm.internal.o.g(context, "context");
        com.tencent.mm.plugin.finder.viewmodel.component.jz jzVar2 = (com.tencent.mm.plugin.finder.viewmodel.component.jz) d05.z.f207384a.a(context).a(com.tencent.mm.plugin.finder.viewmodel.component.jz.class);
        if (jzVar2 != null && (cVarO0 = pp2.k9.O0(jzVar2, 0, 1, null)) != null) {
            com.tencent.mm.plugin.finder.feed.model.e4 e4Var = (com.tencent.mm.plugin.finder.feed.model.e4) i7Var;
            e4Var.getClass();
            cVarO0.d(e4Var);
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
        pp2.qa.K3(qaVar, r0Var != null ? r0Var.getRecyclerView() : null, yc2.u1.f434587g, "40", yc2.w.f434645g, 0, 0L, 0, 112, null);
    }
}
