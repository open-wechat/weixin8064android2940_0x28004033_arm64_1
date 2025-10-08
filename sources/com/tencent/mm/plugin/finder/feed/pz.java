package com.tencent.mm.plugin.finder.feed;

import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.view.RefreshLoadMoreLayout;

/* loaded from: classes2.dex */
public final class pz implements s65.q1 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ c00 f102913d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ MMActivity f102914e;

    public pz(c00 c00Var, MMActivity mMActivity) {
        this.f102913d = c00Var;
        this.f102914e = mMActivity;
    }

    @Override // s65.m1
    public void onChanged() {
        RefreshLoadMoreLayout refreshLoadMoreLayout;
        c00 c00Var = this.f102913d;
        String str = c00Var.f100569i;
        StringBuilder sb6 = new StringBuilder("onChanged ");
        j1 j1Var = c00Var.f103192f;
        RefreshLoadMoreLayout refreshLoadMoreLayout2 = j1Var != null ? j1Var.f101166n : null;
        if (!(refreshLoadMoreLayout2 instanceof RefreshLoadMoreLayout)) {
            refreshLoadMoreLayout2 = null;
        }
        sb6.append(refreshLoadMoreLayout2 != null ? Integer.valueOf(refreshLoadMoreLayout2.getVisibility()) : null);
        com.tencent.mm.sdk.platformtools.m2.j(str, sb6.toString(), null);
        j1 j1Var2 = c00Var.f103192f;
        if (j1Var2 == null || (refreshLoadMoreLayout = j1Var2.f101166n) == null) {
            return;
        }
        refreshLoadMoreLayout.onChanged();
    }

    @Override // s65.m1
    public void onItemRangeChanged(int i16, int i17) {
        RefreshLoadMoreLayout refreshLoadMoreLayout;
        j1 j1Var = this.f102913d.f103192f;
        if (j1Var == null || (refreshLoadMoreLayout = j1Var.f101166n) == null) {
            return;
        }
        refreshLoadMoreLayout.onItemRangeChanged(i16 + (j1Var != null ? j1Var.j().X() : 0), i17);
    }

    @Override // s65.m1
    public void onItemRangeInserted(int i16, int i17) {
        RefreshLoadMoreLayout refreshLoadMoreLayout;
        j1 j1Var = this.f102913d.f103192f;
        if (j1Var == null || (refreshLoadMoreLayout = j1Var.f101166n) == null) {
            return;
        }
        refreshLoadMoreLayout.onItemRangeInserted(i16 + (j1Var != null ? j1Var.j().X() : 0), i17);
    }

    @Override // s65.m1
    public void onItemRangeMoved(int i16, int i17, int i18) {
        RefreshLoadMoreLayout refreshLoadMoreLayout;
        c00 c00Var = this.f102913d;
        j1 j1Var = c00Var.f103192f;
        if (j1Var == null || (refreshLoadMoreLayout = j1Var.f101166n) == null) {
            return;
        }
        int iX = i16 + (j1Var != null ? j1Var.j().X() : 0);
        j1 j1Var2 = c00Var.f103192f;
        refreshLoadMoreLayout.onItemRangeMoved(iX, i17 + (j1Var2 != null ? j1Var2.j().X() : 0), i18);
    }

    @Override // s65.m1
    public void onItemRangeRemoved(int i16, int i17) {
        RefreshLoadMoreLayout refreshLoadMoreLayout;
        c00 c00Var = this.f102913d;
        j1 j1Var = c00Var.f103192f;
        if (j1Var != null && (refreshLoadMoreLayout = j1Var.f101166n) != null) {
            refreshLoadMoreLayout.onItemRangeRemoved(i16 + (j1Var != null ? j1Var.j().X() : 0), i17);
        }
        j1 j1Var2 = c00Var.f103192f;
        if (j1Var2 != null) {
            j1Var2.F();
        }
    }

    @Override // s65.p1
    public void onPreFinishLoadMore(s65.q3 reason) {
        RefreshLoadMoreLayout refreshLoadMoreLayout;
        kotlin.jvm.internal.o.g(reason, "reason");
        c00 c00Var = this.f102913d;
        j1 j1Var = c00Var.f103192f;
        if (j1Var != null && (refreshLoadMoreLayout = j1Var.f101166n) != null) {
            refreshLoadMoreLayout.O(reason);
        }
        ah0.v.V(new mz(c00Var, reason));
    }

    @Override // s65.p1
    public void onPreFinishLoadMoreSmooth(s65.q3 reason) {
        RefreshLoadMoreLayout refreshLoadMoreLayout;
        kotlin.jvm.internal.o.g(reason, "reason");
        c00 c00Var = this.f102913d;
        j1 j1Var = c00Var.f103192f;
        if (j1Var != null && (refreshLoadMoreLayout = j1Var.f101166n) != null) {
            refreshLoadMoreLayout.onPreFinishLoadMoreSmooth(reason);
        }
        ah0.v.V(new nz(c00Var, reason));
    }

    @Override // s65.p1
    public void onPreFinishRefresh(s65.q3 reason) {
        kotlin.jvm.internal.o.g(reason, "reason");
        ah0.v.V(new oz(reason, this.f102913d, this.f102914e));
    }

    @Override // s65.m1
    public void onItemRangeChanged(int i16, int i17, Object obj) {
        RefreshLoadMoreLayout refreshLoadMoreLayout;
        j1 j1Var = this.f102913d.f103192f;
        if (j1Var == null || (refreshLoadMoreLayout = j1Var.f101166n) == null) {
            return;
        }
        refreshLoadMoreLayout.onItemRangeChanged(i16 + (j1Var != null ? j1Var.j().X() : 0), i17, obj);
    }
}
