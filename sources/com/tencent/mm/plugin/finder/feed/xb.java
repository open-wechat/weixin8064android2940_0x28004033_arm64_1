package com.tencent.mm.plugin.finder.feed;

import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.plugin.finder.feed.model.BaseFinderFeedLoader;
import com.tencent.mm.plugin.finder.feed.model.internal.BaseFeedLoader;
import com.tencent.mm.plugin.finder.feed.model.internal.DataBuffer;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import com.tencent.mm.plugin.finder.storage.a20;
import com.tencent.mm.plugin.finder.storage.ad0;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.view.RefreshLoadMoreLayout;

/* loaded from: classes2.dex */
public final class xb extends ji {
    public int A;
    public final oh5.g B;
    public boolean C;
    public final oh5.g D;

    /* renamed from: t, reason: collision with root package name */
    public final String f105201t;

    /* renamed from: u, reason: collision with root package name */
    public long f105202u;

    /* renamed from: v, reason: collision with root package name */
    public String f105203v;

    /* renamed from: w, reason: collision with root package name */
    public String f105204w;

    /* renamed from: x, reason: collision with root package name */
    public di5.p f105205x;

    /* renamed from: y, reason: collision with root package name */
    public di5.l f105206y;

    /* renamed from: z, reason: collision with root package name */
    public BaseFinderFeed f105207z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xb(MMActivity context) {
        super(context);
        kotlin.jvm.internal.o.g(context, "context");
        this.f105201t = "FinderHalfScreenContract";
        this.f105203v = "";
        this.f105204w = "";
        this.A = 31;
        this.B = oh5.h.a(new pb(context));
        this.D = oh5.h.a(tb.f103212d);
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
        o0();
    }

    @Override // com.tencent.mm.plugin.finder.feed.ji, com.tencent.mm.plugin.finder.feed.l0
    public c75.s f() {
        return new c75.s() { // from class: com.tencent.mm.plugin.finder.feed.FinderHalfScreenContract$Presenter$buildItemCoverts$1
            @Override // c75.s
            public c75.r getItemConvert(int type) {
                if (type == 4) {
                    xb xbVar = this.this$0;
                    return new com.tencent.mm.plugin.finder.convert.lm(xbVar.f101378o, xbVar);
                }
                if (type == sf2.h3.class.getName().hashCode()) {
                    return new com.tencent.mm.plugin.finder.convert.pn(false);
                }
                j42.k.a(this.this$0.f105201t, type);
                return new com.tencent.mm.plugin.finder.convert.l2();
            }
        };
    }

    @Override // com.tencent.mm.plugin.finder.feed.l0
    public void k0() {
        wb wbVar = new wb(this);
        if (((ad0) ((pp2.ia) bv4.n0.c(pp2.ia.class))).da() && ((Number) a20.f118939a.y().p()).intValue() == 1) {
            ah0.v.V(new qb(this));
            return;
        }
        long j16 = this.f105202u;
        String str = this.f105203v;
        int i16 = this.f101371e;
        String str2 = this.f105204w;
        MMActivity context = this.f101370d;
        kotlin.jvm.internal.o.g(context, "context");
        com.tencent.mm.plugin.finder.viewmodel.component.jz jzVar = (com.tencent.mm.plugin.finder.viewmodel.component.jz) d05.z.f207384a.a(context).a(com.tencent.mm.plugin.finder.viewmodel.component.jz.class);
        g32.w3 w3Var = new g32.w3(j16, str, i16, 2, "", true, null, null, 0L, null, false, false, str2, jzVar != null ? jzVar.J3() : null, 0, null, false, null, null, null, null, null, 0, 0, null, null, 67096512, null);
        fk2.p1.f230543a.l(this.f101376m, true, this.f105202u != 0, this.f105204w.length() > 0);
        ma5.g gVarJ = w3Var.j();
        gVarJ.m(context);
        gVarJ.s(new sb(this, wbVar));
    }

    @Override // com.tencent.mm.plugin.finder.feed.ji
    public void n0(BaseFinderFeedLoader model, mi callback) {
        h42.c cVarO0;
        kotlin.jvm.internal.o.g(model, "model");
        kotlin.jvm.internal.o.g(callback, "callback");
        model.setInitDone(new ub(this));
        super.n0(model, callback);
        r0().v0(2, this.f101371e, new vb(this));
        MMActivity context = this.f101370d;
        kotlin.jvm.internal.o.g(context, "context");
        com.tencent.mm.plugin.finder.viewmodel.component.jz jzVar = (com.tencent.mm.plugin.finder.viewmodel.component.jz) d05.z.f207384a.a(context).a(com.tencent.mm.plugin.finder.viewmodel.component.jz.class);
        if (jzVar != null && (cVarO0 = pp2.k9.O0(jzVar, 0, 1, null)) != null) {
            cVarO0.a(r0());
        }
        RecyclerView recyclerView = callback.l().getRecyclerView();
        RefreshLoadMoreLayout refreshLoadMoreLayoutL = callback.l();
        a20 a20Var = a20.f118939a;
        recyclerView.f(new t42.a8(this.f105201t, refreshLoadMoreLayoutL, ((Number) ((o32.g) ((oh5.n) a20.U3).getValue()).p()).intValue()));
    }

    public final void o0() {
        BaseFeedLoader baseFeedLoader;
        DataBuffer<T> dataListJustForAdapter;
        RecyclerView recyclerView;
        androidx.recyclerview.widget.c2 adapter;
        if (this.C) {
            return;
        }
        this.C = true;
        if (this.A == 35 || (baseFeedLoader = this.f101244s) == null || (dataListJustForAdapter = baseFeedLoader.getDataListJustForAdapter()) == 0 || dataListJustForAdapter.size() <= 1) {
            return;
        }
        dataListJustForAdapter.add(1, (sf2.h3) ((oh5.n) this.D).getValue());
        r0 r0Var = this.f101373g;
        if (r0Var == null || (recyclerView = r0Var.getRecyclerView()) == null || (adapter = recyclerView.getAdapter()) == null) {
            return;
        }
        adapter.notifyItemInserted(1);
    }

    @Override // com.tencent.mm.plugin.finder.feed.ji, com.tencent.mm.plugin.finder.feed.l0, gj2.a
    public void onDetach() {
        h42.c cVarO0;
        r0().onDetach();
        MMActivity context = this.f101370d;
        kotlin.jvm.internal.o.g(context, "context");
        com.tencent.mm.plugin.finder.viewmodel.component.jz jzVar = (com.tencent.mm.plugin.finder.viewmodel.component.jz) d05.z.f207384a.a(context).a(com.tencent.mm.plugin.finder.viewmodel.component.jz.class);
        if (jzVar != null && (cVarO0 = pp2.k9.O0(jzVar, 0, 1, null)) != null) {
            cVarO0.d(r0());
        }
        super.onDetach();
    }

    public final com.tencent.mm.plugin.finder.feed.model.m0 r0() {
        return (com.tencent.mm.plugin.finder.feed.model.m0) ((oh5.n) this.B).getValue();
    }

    @Override // com.tencent.mm.plugin.finder.feed.ji, com.tencent.mm.plugin.finder.feed.l0
    public String s() {
        return this.f105201t;
    }
}
