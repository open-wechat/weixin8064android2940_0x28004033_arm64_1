package com.tencent.mm.plugin.finder.feed;

import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.view.RefreshLoadMoreLayout;
import com.tencent.mm.view.recyclerview.WxRecyclerAdapter;

/* loaded from: classes2.dex */
public final class kt implements s65.q1 {

    /* renamed from: d */
    public final /* synthetic */ lt f101358d;

    public kt(lt ltVar) {
        this.f101358d = ltVar;
    }

    public final WxRecyclerAdapter a() {
        RecyclerView recyclerView = this.f101358d.f().getRecyclerView();
        androidx.recyclerview.widget.c2 adapter = recyclerView != null ? recyclerView.getAdapter() : null;
        if (adapter instanceof WxRecyclerAdapter) {
            return (WxRecyclerAdapter) adapter;
        }
        return null;
    }

    @Override // s65.m1
    public void onChanged() {
        RefreshLoadMoreLayout refreshLoadMoreLayoutC = this.f101358d.f().c();
        if (refreshLoadMoreLayoutC != null) {
            refreshLoadMoreLayoutC.onChanged();
        }
    }

    @Override // s65.m1
    public void onItemRangeChanged(int i16, int i17) {
        RefreshLoadMoreLayout refreshLoadMoreLayoutC = this.f101358d.f().c();
        if (refreshLoadMoreLayoutC != null) {
            WxRecyclerAdapter wxRecyclerAdapterA = a();
            refreshLoadMoreLayoutC.onItemRangeChanged(i16 + (wxRecyclerAdapterA != null ? wxRecyclerAdapterA.X() : 0), i17);
        }
    }

    @Override // s65.m1
    public void onItemRangeInserted(int i16, int i17) {
        RefreshLoadMoreLayout refreshLoadMoreLayoutC = this.f101358d.f().c();
        if (refreshLoadMoreLayoutC != null) {
            WxRecyclerAdapter wxRecyclerAdapterA = a();
            refreshLoadMoreLayoutC.onItemRangeInserted(i16 + (wxRecyclerAdapterA != null ? wxRecyclerAdapterA.X() : 0), i17);
        }
    }

    @Override // s65.m1
    public void onItemRangeMoved(int i16, int i17, int i18) {
        RefreshLoadMoreLayout refreshLoadMoreLayoutC = this.f101358d.f().c();
        if (refreshLoadMoreLayoutC != null) {
            WxRecyclerAdapter wxRecyclerAdapterA = a();
            int iX = i16 + (wxRecyclerAdapterA != null ? wxRecyclerAdapterA.X() : 0);
            WxRecyclerAdapter wxRecyclerAdapterA2 = a();
            refreshLoadMoreLayoutC.onItemRangeMoved(iX, i17 + (wxRecyclerAdapterA2 != null ? wxRecyclerAdapterA2.X() : 0), i18);
        }
    }

    @Override // s65.m1
    public void onItemRangeRemoved(int i16, int i17) {
        RefreshLoadMoreLayout refreshLoadMoreLayoutC = this.f101358d.f().c();
        if (refreshLoadMoreLayoutC != null) {
            WxRecyclerAdapter wxRecyclerAdapterA = a();
            refreshLoadMoreLayoutC.onItemRangeRemoved(i16 + (wxRecyclerAdapterA != null ? wxRecyclerAdapterA.X() : 0), i17);
        }
    }

    @Override // s65.p1
    public void onPreFinishLoadMore(s65.q3 reason) {
        kotlin.jvm.internal.o.g(reason, "reason");
        RefreshLoadMoreLayout refreshLoadMoreLayoutC = this.f101358d.f().c();
        if (refreshLoadMoreLayoutC != null) {
            refreshLoadMoreLayoutC.O(reason);
        }
    }

    @Override // s65.p1
    public void onPreFinishLoadMoreSmooth(s65.q3 reason) {
        kotlin.jvm.internal.o.g(reason, "reason");
        RefreshLoadMoreLayout refreshLoadMoreLayoutC = this.f101358d.f().c();
        if (refreshLoadMoreLayoutC != null) {
            refreshLoadMoreLayoutC.onPreFinishLoadMoreSmooth(reason);
        }
    }

    @Override // s65.p1
    public void onPreFinishRefresh(s65.q3 reason) {
        kotlin.jvm.internal.o.g(reason, "reason");
        RefreshLoadMoreLayout refreshLoadMoreLayoutC = this.f101358d.f().c();
        if (refreshLoadMoreLayoutC != null) {
            refreshLoadMoreLayoutC.onPreFinishRefresh(reason);
        }
    }

    @Override // s65.m1
    public void onItemRangeChanged(int i16, int i17, Object obj) {
        RefreshLoadMoreLayout refreshLoadMoreLayoutC = this.f101358d.f().c();
        if (refreshLoadMoreLayoutC != null) {
            WxRecyclerAdapter wxRecyclerAdapterA = a();
            refreshLoadMoreLayoutC.onItemRangeChanged(i16 + (wxRecyclerAdapterA != null ? wxRecyclerAdapterA.X() : 0), i17, obj);
        }
    }
}
