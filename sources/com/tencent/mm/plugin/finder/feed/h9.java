package com.tencent.mm.plugin.finder.feed;

import com.tencent.mm.plugin.finder.feed.model.BaseFinderFeedLoader;
import com.tencent.mm.plugin.finder.feed.model.internal.BaseFeedLoader;
import com.tencent.mm.ui.MMActivity;
import com.tencent.tav.coremedia.TimeUtil;
import java.util.ArrayList;

/* loaded from: classes2.dex */
public final class h9 extends ji {

    /* renamed from: t, reason: collision with root package name */
    public final long f101027t;

    /* renamed from: u, reason: collision with root package name */
    public final int f101028u;

    /* renamed from: v, reason: collision with root package name */
    public final com.tencent.mm.plugin.finder.feed.model.m0 f101029v;

    /* renamed from: w, reason: collision with root package name */
    public final pp2.i7 f101030w;

    /* renamed from: x, reason: collision with root package name */
    public final to2.a2 f101031x;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h9(MMActivity context, long j16, int i16) {
        super(context);
        kotlin.jvm.internal.o.g(context, "context");
        this.f101027t = j16;
        this.f101028u = i16;
        d05.u uVar = d05.u.f207372a;
        this.f101029v = ((com.tencent.mm.plugin.finder.viewmodel.component.a8) uVar.c(context).a(com.tencent.mm.plugin.finder.viewmodel.component.a8.class)).f125721d;
        this.f101030w = ((p62.b4) ((pp2.h7) uVar.c(context).c(pp2.h7.class))).f324651d;
        androidx.lifecycle.c1 c1VarA = uVar.e(dz0.w6.class).a(to2.a2.class);
        kotlin.jvm.internal.o.f(c1VarA, "get(...)");
        this.f101031x = (to2.a2) c1VarA;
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
        BaseFeedLoader baseFeedLoader = this.f101244s;
        if (baseFeedLoader != null) {
            baseFeedLoader.requestRefresh();
        }
    }

    @Override // com.tencent.mm.plugin.finder.feed.ji
    public void n0(BaseFinderFeedLoader model, mi callback) {
        h42.c cVarO0;
        h42.c cVarO02;
        kotlin.jvm.internal.o.g(model, "model");
        kotlin.jvm.internal.o.g(callback, "callback");
        super.n0(model, callback);
        f9 f9Var = new f9(this);
        com.tencent.mm.plugin.finder.feed.model.m0 m0Var = this.f101029v;
        m0Var.v0(this.f101028u, this.f101371e, f9Var);
        MMActivity context = this.f101370d;
        kotlin.jvm.internal.o.g(context, "context");
        com.tencent.mm.plugin.finder.viewmodel.component.jz jzVar = (com.tencent.mm.plugin.finder.viewmodel.component.jz) d05.z.f207384a.a(context).a(com.tencent.mm.plugin.finder.viewmodel.component.jz.class);
        if (jzVar != null && (cVarO02 = pp2.k9.O0(jzVar, 0, 1, null)) != null) {
            cVarO02.a(m0Var);
        }
        pp2.i7 i7Var = this.f101030w;
        g9 g9Var = new g9(this);
        r0 r0Var = this.f101373g;
        ((com.tencent.mm.plugin.finder.feed.model.e4) i7Var).x0(g9Var, r0Var != null ? r0Var.getRecyclerView() : null);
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
        ArrayList arrayList;
        h42.c cVarO0;
        h42.c cVarO02;
        com.tencent.mm.plugin.finder.feed.model.m0 m0Var = this.f101029v;
        m0Var.onDetach();
        String key = String.valueOf(this.f101027t);
        BaseFeedLoader baseFeedLoader = this.f101244s;
        if (baseFeedLoader == null || (arrayList = baseFeedLoader.getDataListJustForAdapter()) == null) {
            arrayList = new ArrayList();
        }
        to2.a2 a2Var = this.f101031x;
        a2Var.getClass();
        kotlin.jvm.internal.o.g(key, "key");
        com.tencent.mm.sdk.platformtools.m2.j("Finder.TimelineCacheVM", "[store] key=" + key + " lastExitPosition=0 lastExitFromTopPx=0 lastDataList size=" + arrayList.size() + " current=" + qp4.m1.d(TimeUtil.YYYY2MM2DD_HH1MM1SS, System.currentTimeMillis() / 1000), null);
        to2.z1 z1Var = new to2.z1(key);
        System.currentTimeMillis();
        a2Var.f366169e.a(key, z1Var);
        MMActivity context = this.f101370d;
        kotlin.jvm.internal.o.g(context, "context");
        com.tencent.mm.plugin.finder.viewmodel.component.jz jzVar = (com.tencent.mm.plugin.finder.viewmodel.component.jz) d05.z.f207384a.a(context).a(com.tencent.mm.plugin.finder.viewmodel.component.jz.class);
        if (jzVar != null && (cVarO02 = pp2.k9.O0(jzVar, 0, 1, null)) != null) {
            cVarO02.d(m0Var);
        }
        pp2.i7 i7Var = this.f101030w;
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
}
