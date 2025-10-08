package com.tencent.mm.plugin.finder.viewmodel.component;

import com.tencent.mm.view.RefreshLoadMoreLayout;
import com.tencent.mm.view.recyclerview.WxRecyclerAdapter;

/* loaded from: classes2.dex */
public final class um implements s65.q1 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ RefreshLoadMoreLayout f128029d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ pn f128030e;

    public um(pn pnVar) {
        this.f128030e = pnVar;
        this.f128029d = pnVar.G3();
    }

    @Override // s65.m1
    public void onChanged() {
        this.f128029d.onChanged();
    }

    @Override // s65.m1
    public void onItemRangeChanged(int i16, int i17) {
        pn pnVar = this.f128030e;
        RefreshLoadMoreLayout refreshLoadMoreLayoutG3 = pnVar.G3();
        WxRecyclerAdapter wxRecyclerAdapter = pnVar.f127438r;
        if (wxRecyclerAdapter != null) {
            refreshLoadMoreLayoutG3.onItemRangeChanged(i16 + wxRecyclerAdapter.X(), i17);
        } else {
            kotlin.jvm.internal.o.o("adapter");
            throw null;
        }
    }

    @Override // s65.m1
    public void onItemRangeInserted(int i16, int i17) {
        pn pnVar = this.f128030e;
        RefreshLoadMoreLayout refreshLoadMoreLayoutG3 = pnVar.G3();
        WxRecyclerAdapter wxRecyclerAdapter = pnVar.f127438r;
        if (wxRecyclerAdapter != null) {
            refreshLoadMoreLayoutG3.onItemRangeInserted(i16 + wxRecyclerAdapter.X(), i17);
        } else {
            kotlin.jvm.internal.o.o("adapter");
            throw null;
        }
    }

    @Override // s65.m1
    public void onItemRangeMoved(int i16, int i17, int i18) {
        pn pnVar = this.f128030e;
        RefreshLoadMoreLayout refreshLoadMoreLayoutG3 = pnVar.G3();
        WxRecyclerAdapter wxRecyclerAdapter = pnVar.f127438r;
        if (wxRecyclerAdapter != null) {
            refreshLoadMoreLayoutG3.onItemRangeMoved(i16 + wxRecyclerAdapter.X(), i17, i18);
        } else {
            kotlin.jvm.internal.o.o("adapter");
            throw null;
        }
    }

    @Override // s65.m1
    public void onItemRangeRemoved(int i16, int i17) {
        pn pnVar = this.f128030e;
        RefreshLoadMoreLayout refreshLoadMoreLayoutG3 = pnVar.G3();
        WxRecyclerAdapter wxRecyclerAdapter = pnVar.f127438r;
        if (wxRecyclerAdapter != null) {
            refreshLoadMoreLayoutG3.onItemRangeRemoved(i16 + wxRecyclerAdapter.X(), i17);
        } else {
            kotlin.jvm.internal.o.o("adapter");
            throw null;
        }
    }

    @Override // s65.p1
    public void onPreFinishLoadMore(s65.q3 reason) {
        kotlin.jvm.internal.o.g(reason, "reason");
    }

    @Override // s65.p1
    public void onPreFinishLoadMoreSmooth(s65.q3 reason) {
        kotlin.jvm.internal.o.g(reason, "reason");
        this.f128029d.onPreFinishLoadMoreSmooth(reason);
    }

    @Override // s65.p1
    public void onPreFinishRefresh(s65.q3 reason) {
        kotlin.jvm.internal.o.g(reason, "reason");
    }

    @Override // s65.m1
    public void onItemRangeChanged(int i16, int i17, Object obj) {
        pn pnVar = this.f128030e;
        RefreshLoadMoreLayout refreshLoadMoreLayoutG3 = pnVar.G3();
        WxRecyclerAdapter wxRecyclerAdapter = pnVar.f127438r;
        if (wxRecyclerAdapter != null) {
            refreshLoadMoreLayoutG3.onItemRangeChanged(i16 + wxRecyclerAdapter.X(), i17, obj);
        } else {
            kotlin.jvm.internal.o.o("adapter");
            throw null;
        }
    }
}
