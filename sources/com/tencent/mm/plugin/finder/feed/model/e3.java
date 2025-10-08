package com.tencent.mm.plugin.finder.feed.model;

import java.util.LinkedList;

/* loaded from: classes2.dex */
public final class e3 extends com.tencent.mm.plugin.finder.feed.model.internal.p0 {

    /* renamed from: d */
    public pj0.t f101951d;

    /* renamed from: e */
    public h32.b0 f101952e;

    /* renamed from: f */
    public final /* synthetic */ FinderLbsLoader f101953f;

    public e3(FinderLbsLoader finderLbsLoader) {
        this.f101953f = finderLbsLoader;
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.internal.p0
    public void alive() {
        super.alive();
        FinderLbsLoader finderLbsLoader = this.f101953f;
        this.f101952e = new h32.b0(2, finderLbsLoader.getContextObj());
        pj0.t tVar = new pj0.t("FinderFollowTlSingleExecutor");
        tVar.e();
        this.f101951d = tVar;
        finderLbsLoader.getContextObj();
        t52.a aVar = t52.a.f361578d;
        t52.a aVar2 = t52.a.f361578d;
        t52.a aVar3 = t52.a.f361578d;
        t52.a aVar4 = t52.a.f361578d;
        new h32.w(2);
        new c65.c();
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.internal.p0
    public void dead() {
        c65.c cVar;
        super.dead();
        h32.b0 b0Var = this.f101952e;
        if (b0Var != null && (cVar = b0Var.f258701m) != null) {
            cVar.dead();
        }
        pj0.t tVar = this.f101951d;
        if (tVar != null) {
            tVar.reset();
        }
        this.f101951d = null;
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.internal.p0
    public void fetch(Object obj, com.tencent.mm.plugin.finder.feed.model.internal.n0 callback, boolean z16) {
        pj0.t tVar;
        kotlin.jvm.internal.o.g(callback, "callback");
        if (!(obj instanceof a3) || (tVar = this.f101951d) == null) {
            return;
        }
        tVar.b(new pj0.r(new d3(this, obj, this.f101953f, callback), null, 2, null));
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.internal.p0
    public void fetchInit(com.tencent.mm.plugin.finder.feed.model.internal.n0 callback) {
        h32.w wVar;
        com.tencent.mm.protobuf.g gVar;
        kotlin.jvm.internal.o.g(callback, "callback");
        LinkedList linkedList = new LinkedList();
        try {
            linkedList.addAll(cl2.e0.f24667a.k(9));
            Object objM = rg0.j1.u().d().m(com.tencent.mm.storage.y2.USERINFO_FINDER_TIMELINE_LBS_SECTION_LASTBUF_STRING_SYNC, "");
            kotlin.jvm.internal.o.e(objM, "null cannot be cast to non-null type kotlin.String");
            byte[] bArrH = com.tencent.mm.sdk.platformtools.x8.h((String) objM);
            h32.b0 b0Var = this.f101952e;
            h32.w wVar2 = b0Var != null ? b0Var.f258700i : null;
            if (wVar2 != null) {
                wVar2.f258831b = com.tencent.mm.protobuf.g.b(bArrH);
            }
            String tag = getTAG();
            StringBuilder sb6 = new StringBuilder("FinderLbsLoader load init data from FirstPage, size:");
            sb6.append(linkedList.size());
            sb6.append(", lastBuffer:");
            h32.b0 b0Var2 = this.f101952e;
            sb6.append(com.tencent.mm.sdk.platformtools.x8.l((b0Var2 == null || (wVar = b0Var2.f258700i) == null || (gVar = wVar.f258831b) == null) ? null : gVar.g()));
            com.tencent.mm.sdk.platformtools.m2.j(tag, sb6.toString(), null);
        } catch (Throwable th6) {
            com.tencent.mm.sdk.platformtools.m2.n(getTAG(), th6, "lxl FinderLbsLoader load init data exception", new Object[0]);
        }
        z2 z2Var = new z2(0, 0, "");
        z2Var.setPullType(1000);
        z2Var.setIncrementList(linkedList);
        callback.onFetchDone(z2Var);
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.internal.p0
    public void fetchLoadMore(com.tencent.mm.plugin.finder.feed.model.internal.n0 callback, boolean z16) {
        kotlin.jvm.internal.o.g(callback, "callback");
        com.tencent.mm.plugin.finder.feed.model.internal.p0.fetch$default(this, new a3(2), callback, false, 4, null);
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.internal.p0
    public void fetchRefresh(com.tencent.mm.plugin.finder.feed.model.internal.n0 callback) {
        kotlin.jvm.internal.o.g(callback, "callback");
        com.tencent.mm.plugin.finder.feed.model.internal.p0.fetch$default(this, new a3(4), callback, false, 4, null);
    }
}
