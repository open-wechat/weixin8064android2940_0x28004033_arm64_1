package com.tencent.mm.plugin.finder.feed;

import com.tencent.mm.view.RefreshLoadMoreLayout;

/* loaded from: classes2.dex */
public final class s0 implements s65.q1 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ t0 f103100d;

    public s0(t0 t0Var) {
        this.f103100d = t0Var;
    }

    @Override // s65.m1
    public void onChanged() {
        RefreshLoadMoreLayout refreshLoadMoreLayout;
        j1 j1Var = this.f103100d.f103192f;
        if (j1Var == null || (refreshLoadMoreLayout = j1Var.f101166n) == null) {
            return;
        }
        refreshLoadMoreLayout.onChanged();
    }

    @Override // s65.m1
    public void onItemRangeChanged(int i16, int i17) {
        RefreshLoadMoreLayout refreshLoadMoreLayout;
        j1 j1Var = this.f103100d.f103192f;
        if (j1Var == null || (refreshLoadMoreLayout = j1Var.f101166n) == null) {
            return;
        }
        refreshLoadMoreLayout.onItemRangeChanged(i16 + (j1Var != null ? j1Var.j().X() : 0), i17);
    }

    @Override // s65.m1
    public void onItemRangeInserted(int i16, int i17) {
        RefreshLoadMoreLayout refreshLoadMoreLayout;
        j1 j1Var = this.f103100d.f103192f;
        if (j1Var == null || (refreshLoadMoreLayout = j1Var.f101166n) == null) {
            return;
        }
        refreshLoadMoreLayout.onItemRangeInserted(i16 + (j1Var != null ? j1Var.j().X() : 0), i17);
    }

    @Override // s65.m1
    public void onItemRangeMoved(int i16, int i17, int i18) {
        RefreshLoadMoreLayout refreshLoadMoreLayout;
        t0 t0Var = this.f103100d;
        j1 j1Var = t0Var.f103192f;
        if (j1Var == null || (refreshLoadMoreLayout = j1Var.f101166n) == null) {
            return;
        }
        int iX = i16 + (j1Var != null ? j1Var.j().X() : 0);
        j1 j1Var2 = t0Var.f103192f;
        refreshLoadMoreLayout.onItemRangeMoved(iX, i17 + (j1Var2 != null ? j1Var2.j().X() : 0), i18);
    }

    @Override // s65.m1
    public void onItemRangeRemoved(int i16, int i17) {
        RefreshLoadMoreLayout refreshLoadMoreLayout;
        t0 t0Var = this.f103100d;
        j1 j1Var = t0Var.f103192f;
        if (j1Var != null && (refreshLoadMoreLayout = j1Var.f101166n) != null) {
            refreshLoadMoreLayout.onItemRangeRemoved(i16 + (j1Var != null ? j1Var.j().X() : 0), i17);
        }
        j1 j1Var2 = t0Var.f103192f;
        if (j1Var2 != null) {
            j1Var2.F();
        }
    }

    @Override // s65.p1
    public void onPreFinishLoadMore(s65.q3 reason) {
        RefreshLoadMoreLayout refreshLoadMoreLayout;
        kotlin.jvm.internal.o.g(reason, "reason");
        j1 j1Var = this.f103100d.f103192f;
        if (j1Var == null || (refreshLoadMoreLayout = j1Var.f101166n) == null) {
            return;
        }
        refreshLoadMoreLayout.O(reason);
    }

    @Override // s65.p1
    public void onPreFinishLoadMoreSmooth(s65.q3 reason) {
        RefreshLoadMoreLayout refreshLoadMoreLayout;
        kotlin.jvm.internal.o.g(reason, "reason");
        j1 j1Var = this.f103100d.f103192f;
        if (j1Var == null || (refreshLoadMoreLayout = j1Var.f101166n) == null) {
            return;
        }
        refreshLoadMoreLayout.onPreFinishLoadMoreSmooth(reason);
    }

    @Override // s65.p1
    public void onPreFinishRefresh(s65.q3 reason) {
        RefreshLoadMoreLayout refreshLoadMoreLayout;
        kotlin.jvm.internal.o.g(reason, "reason");
        j1 j1Var = this.f103100d.f103192f;
        if (j1Var == null || (refreshLoadMoreLayout = j1Var.f101166n) == null) {
            return;
        }
        refreshLoadMoreLayout.onPreFinishRefresh(reason);
    }

    @Override // s65.m1
    public void onItemRangeChanged(int i16, int i17, Object obj) {
        RefreshLoadMoreLayout refreshLoadMoreLayout;
        j1 j1Var = this.f103100d.f103192f;
        if (j1Var == null || (refreshLoadMoreLayout = j1Var.f101166n) == null) {
            return;
        }
        refreshLoadMoreLayout.onItemRangeChanged(i16 + (j1Var != null ? j1Var.j().X() : 0), i17, obj);
    }
}
