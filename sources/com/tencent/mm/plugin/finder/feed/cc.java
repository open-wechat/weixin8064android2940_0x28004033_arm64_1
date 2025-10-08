package com.tencent.mm.plugin.finder.feed;

import com.tencent.mm.plugin.finder.feed.model.BaseFinderFeedLoader;
import com.tencent.mm.ui.MMActivity;

/* loaded from: classes2.dex */
public final class cc extends ji {

    /* renamed from: t */
    public final oh5.g f100604t;

    /* renamed from: u */
    public final pp2.i7 f100605u;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cc(MMActivity context) {
        super(context);
        kotlin.jvm.internal.o.g(context, "context");
        this.f100604t = oh5.h.a(new zb(context));
        this.f100605u = ((p62.b4) ((pp2.h7) d05.z.f207384a.a(context).c(pp2.h7.class))).f324651d;
    }

    @Override // com.tencent.mm.plugin.finder.feed.l0
    public void L() {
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
        oh5.g gVar = this.f100604t;
        ((com.tencent.mm.plugin.finder.feed.model.m0) ((oh5.n) gVar).getValue()).v0(2, this.f101371e, new ac(this));
        MMActivity context = this.f101370d;
        kotlin.jvm.internal.o.g(context, "context");
        d05.z zVar = d05.z.f207384a;
        com.tencent.mm.plugin.finder.viewmodel.component.jz jzVar = (com.tencent.mm.plugin.finder.viewmodel.component.jz) zVar.a(context).a(com.tencent.mm.plugin.finder.viewmodel.component.jz.class);
        if (jzVar != null && (cVarO02 = pp2.k9.O0(jzVar, 0, 1, null)) != null) {
            cVarO02.a((com.tencent.mm.plugin.finder.feed.model.m0) ((oh5.n) gVar).getValue());
        }
        pp2.i7 i7Var = this.f100605u;
        bc bcVar = new bc(this);
        r0 r0Var = this.f101373g;
        com.tencent.mm.plugin.finder.feed.model.e4 e4Var = (com.tencent.mm.plugin.finder.feed.model.e4) i7Var;
        e4Var.x0(bcVar, r0Var != null ? r0Var.getRecyclerView() : null);
        com.tencent.mm.plugin.finder.viewmodel.component.jz jzVar2 = (com.tencent.mm.plugin.finder.viewmodel.component.jz) zVar.a(context).a(com.tencent.mm.plugin.finder.viewmodel.component.jz.class);
        if (jzVar2 == null || (cVarO0 = pp2.k9.O0(jzVar2, 0, 1, null)) == null) {
            return;
        }
        e4Var.getClass();
        cVarO0.a(e4Var);
    }

    @Override // com.tencent.mm.plugin.finder.feed.ji, com.tencent.mm.plugin.finder.feed.l0, gj2.a
    public void onDetach() {
        h42.c cVarO0;
        h42.c cVarO02;
        oh5.g gVar = this.f100604t;
        ((com.tencent.mm.plugin.finder.feed.model.m0) ((oh5.n) gVar).getValue()).onDetach();
        MMActivity context = this.f101370d;
        kotlin.jvm.internal.o.g(context, "context");
        d05.z zVar = d05.z.f207384a;
        com.tencent.mm.plugin.finder.viewmodel.component.jz jzVar = (com.tencent.mm.plugin.finder.viewmodel.component.jz) zVar.a(context).a(com.tencent.mm.plugin.finder.viewmodel.component.jz.class);
        if (jzVar != null && (cVarO02 = pp2.k9.O0(jzVar, 0, 1, null)) != null) {
            cVarO02.d((com.tencent.mm.plugin.finder.feed.model.m0) ((oh5.n) gVar).getValue());
        }
        com.tencent.mm.plugin.finder.feed.model.e4 e4Var = (com.tencent.mm.plugin.finder.feed.model.e4) this.f100605u;
        e4Var.onDetach();
        com.tencent.mm.plugin.finder.viewmodel.component.jz jzVar2 = (com.tencent.mm.plugin.finder.viewmodel.component.jz) zVar.a(context).a(com.tencent.mm.plugin.finder.viewmodel.component.jz.class);
        if (jzVar2 != null && (cVarO0 = pp2.k9.O0(jzVar2, 0, 1, null)) != null) {
            e4Var.getClass();
            cVarO0.d(e4Var);
        }
        super.onDetach();
    }
}
