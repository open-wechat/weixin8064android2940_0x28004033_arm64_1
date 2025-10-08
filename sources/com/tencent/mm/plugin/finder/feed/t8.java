package com.tencent.mm.plugin.finder.feed;

import com.tencent.mm.view.RefreshLoadMoreLayout;

/* loaded from: classes2.dex */
public final class t8 implements s65.q1 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ RefreshLoadMoreLayout f103207d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ v8 f103208e;

    public t8(v8 v8Var) {
        this.f103208e = v8Var;
        this.f103207d = v8Var.l();
    }

    @Override // s65.m1
    public void onChanged() {
        v8 v8Var = this.f103208e;
        if (v8Var.f105022r) {
            v8Var.l().onChanged();
        }
    }

    @Override // s65.m1
    public void onItemRangeChanged(int i16, int i17) {
        v8 v8Var = this.f103208e;
        RefreshLoadMoreLayout refreshLoadMoreLayoutL = v8Var.l();
        v8Var.getClass();
        refreshLoadMoreLayoutL.onItemRangeChanged(i16 + 0, i17);
    }

    @Override // s65.m1
    public void onItemRangeInserted(int i16, int i17) {
        v8 v8Var = this.f103208e;
        RefreshLoadMoreLayout refreshLoadMoreLayoutL = v8Var.l();
        v8Var.getClass();
        refreshLoadMoreLayoutL.onItemRangeInserted(i16 + 0, i17);
    }

    @Override // s65.m1
    public void onItemRangeMoved(int i16, int i17, int i18) {
        v8 v8Var = this.f103208e;
        RefreshLoadMoreLayout refreshLoadMoreLayoutL = v8Var.l();
        v8Var.getClass();
        v8Var.getClass();
        refreshLoadMoreLayoutL.onItemRangeMoved(i16 + 0, i17 + 0, i18);
    }

    @Override // s65.m1
    public void onItemRangeRemoved(int i16, int i17) {
        v8 v8Var = this.f103208e;
        RefreshLoadMoreLayout refreshLoadMoreLayoutL = v8Var.l();
        v8Var.getClass();
        refreshLoadMoreLayoutL.onItemRangeRemoved(i16 + 0, i17);
    }

    @Override // s65.p1
    public void onPreFinishLoadMore(s65.q3 reason) {
        kotlin.jvm.internal.o.g(reason, "reason");
        RefreshLoadMoreLayout refreshLoadMoreLayout = this.f103207d;
        refreshLoadMoreLayout.getClass();
        refreshLoadMoreLayout.O(reason);
    }

    @Override // s65.p1
    public void onPreFinishLoadMoreSmooth(s65.q3 reason) {
        kotlin.jvm.internal.o.g(reason, "reason");
        this.f103207d.onPreFinishLoadMoreSmooth(reason);
    }

    @Override // s65.p1
    public void onPreFinishRefresh(s65.q3 reason) {
        kotlin.jvm.internal.o.g(reason, "reason");
        this.f103207d.onPreFinishRefresh(reason);
    }

    @Override // s65.m1
    public void onItemRangeChanged(int i16, int i17, Object obj) {
        v8 v8Var = this.f103208e;
        RefreshLoadMoreLayout refreshLoadMoreLayoutL = v8Var.l();
        v8Var.getClass();
        refreshLoadMoreLayoutL.onItemRangeChanged(i16 + 0, i17, obj);
    }
}
