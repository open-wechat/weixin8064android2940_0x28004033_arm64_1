package com.tencent.mm.plugin.finder.feed;

import com.tencent.mm.view.RefreshLoadMoreLayout;

/* loaded from: classes2.dex */
public final class ki implements s65.q1 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ RefreshLoadMoreLayout f101337d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ mi f101338e;

    public ki(mi miVar) {
        this.f101338e = miVar;
        this.f101337d = miVar.l();
    }

    @Override // s65.m1
    public void onChanged() {
        this.f101337d.onChanged();
    }

    @Override // s65.m1
    public void onItemRangeChanged(int i16, int i17) {
        mi miVar = this.f101338e;
        RefreshLoadMoreLayout refreshLoadMoreLayoutL = miVar.l();
        miVar.getClass();
        refreshLoadMoreLayoutL.onItemRangeChanged(i16 + 0, i17);
    }

    @Override // s65.m1
    public void onItemRangeInserted(int i16, int i17) {
        mi miVar = this.f101338e;
        RefreshLoadMoreLayout refreshLoadMoreLayoutL = miVar.l();
        miVar.getClass();
        refreshLoadMoreLayoutL.onItemRangeInserted(i16 + 0, i17);
    }

    @Override // s65.m1
    public void onItemRangeMoved(int i16, int i17, int i18) {
        mi miVar = this.f101338e;
        RefreshLoadMoreLayout refreshLoadMoreLayoutL = miVar.l();
        miVar.getClass();
        miVar.getClass();
        refreshLoadMoreLayoutL.onItemRangeMoved(i16 + 0, i17 + 0, i18);
    }

    @Override // s65.m1
    public void onItemRangeRemoved(int i16, int i17) {
        mi miVar = this.f101338e;
        RefreshLoadMoreLayout refreshLoadMoreLayoutL = miVar.l();
        miVar.getClass();
        refreshLoadMoreLayoutL.onItemRangeRemoved(i16 + 0, i17);
    }

    @Override // s65.p1
    public void onPreFinishLoadMore(s65.q3 reason) {
        kotlin.jvm.internal.o.g(reason, "reason");
        this.f101338e.getClass();
    }

    @Override // s65.p1
    public void onPreFinishLoadMoreSmooth(s65.q3 reason) {
        kotlin.jvm.internal.o.g(reason, "reason");
        this.f101337d.onPreFinishLoadMoreSmooth(reason);
    }

    @Override // s65.p1
    public void onPreFinishRefresh(s65.q3 reason) {
        kotlin.jvm.internal.o.g(reason, "reason");
        this.f101338e.v(reason);
    }

    @Override // s65.m1
    public void onItemRangeChanged(int i16, int i17, Object obj) {
        mi miVar = this.f101338e;
        RefreshLoadMoreLayout refreshLoadMoreLayoutL = miVar.l();
        miVar.getClass();
        refreshLoadMoreLayoutL.onItemRangeChanged(i16 + 0, i17, obj);
    }
}
