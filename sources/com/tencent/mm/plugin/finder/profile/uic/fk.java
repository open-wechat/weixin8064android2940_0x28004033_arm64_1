package com.tencent.mm.plugin.finder.profile.uic;

import android.content.res.Resources;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import wq4.c61;

/* loaded from: classes2.dex */
public final class fk implements s65.q1 {

    /* renamed from: d */
    public final /* synthetic */ il f116778d;

    public fk(il ilVar) {
        this.f116778d = ilVar;
    }

    @Override // s65.m1
    public void onChanged() {
        onItemRangeInserted(0, this.f116778d.getFeedLoader().getDataList().size());
    }

    @Override // s65.m1
    public void onItemRangeChanged(int i16, int i17, Object obj) {
    }

    @Override // s65.m1
    public void onItemRangeInserted(int i16, int i17) {
        int i18;
        androidx.recyclerview.widget.c2 adapter;
        il ilVar = this.f116778d;
        if (!ilVar.f116950t || ((i18 = ilVar.f116951u) != 98 && i18 != 2)) {
            ilVar.D3(true);
            return;
        }
        ilVar.B3().clear();
        ilVar.B3().addAll(ilVar.getFeedLoader().getDataList());
        RecyclerView recyclerView = ilVar.C3().getRecyclerView();
        if (recyclerView == null || (adapter = recyclerView.getAdapter()) == null) {
            return;
        }
        adapter.notifyDataSetChanged();
    }

    @Override // s65.m1
    public void onItemRangeMoved(int i16, int i17, int i18) {
    }

    @Override // s65.m1
    public void onItemRangeRemoved(int i16, int i17) {
    }

    @Override // s65.p1
    public void onPreFinishLoadMore(s65.q3 reason) {
        kotlin.jvm.internal.o.g(reason, "reason");
        this.f116778d.C3().f(true);
    }

    @Override // s65.p1
    public void onPreFinishLoadMoreSmooth(s65.q3 reason) {
        kotlin.jvm.internal.o.g(reason, "reason");
        this.f116778d.C3().f(true);
    }

    @Override // s65.p1
    public void onPreFinishRefresh(s65.q3 reason) {
        kotlin.jvm.internal.o.g(reason, "reason");
        this.f116778d.C3().k(true);
    }

    @Override // s65.m1
    public void onItemRangeChanged(int i16, int i17) throws Resources.NotFoundException {
        androidx.recyclerview.widget.c2 adapter;
        androidx.recyclerview.widget.c2 adapter2;
        il ilVar = this.f116778d;
        if (ilVar.f116950t) {
            int size = ilVar.B3().size();
            ilVar.B3().clear();
            ilVar.B3().addAll(ilVar.getFeedLoader().getDataList());
            RecyclerView recyclerView = ilVar.C3().getRecyclerView();
            if (recyclerView != null && (adapter2 = recyclerView.getAdapter()) != null) {
                adapter2.notifyItemRangeChanged(i16, i17);
            }
            RecyclerView recyclerView2 = ilVar.C3().getRecyclerView();
            if (recyclerView2 != null) {
                recyclerView2.getViewTreeObserver().addOnPreDrawListener(new dk(recyclerView2, recyclerView2, ilVar, size));
                return;
            }
            return;
        }
        RecyclerView recyclerView3 = ilVar.C3().getRecyclerView();
        if (recyclerView3 != null) {
            ArrayList arrayListB3 = ilVar.B3();
            RecyclerView.LayoutManager layoutManager = recyclerView3.getLayoutManager();
            GridLayoutManager gridLayoutManager = layoutManager instanceof GridLayoutManager ? (GridLayoutManager) layoutManager : null;
            sf2.j5 j5Var = (sf2.j5) ph5.n0.Y(arrayListB3, gridLayoutManager != null ? gridLayoutManager.x() : -1);
            ilVar.f116952v = j5Var != null ? j5Var.getItemId() : -1L;
        }
        AppCompatActivity activity = ilVar.getActivity();
        kotlin.jvm.internal.o.g(activity, "activity");
        FinderProfileAllLayoutUIC finderProfileAllLayoutUIC = (FinderProfileAllLayoutUIC) d05.z.f207384a.a(activity).a(FinderProfileAllLayoutUIC.class);
        c61 c61Var = finderProfileAllLayoutUIC.f116505s;
        if (c61Var != null) {
            finderProfileAllLayoutUIC.G3().clear();
            finderProfileAllLayoutUIC.N3(c61Var);
        }
        ilVar.D3(false);
        if (recyclerView3 != null && (adapter = recyclerView3.getAdapter()) != null) {
            adapter.notifyDataSetChanged();
        }
        if (recyclerView3 != null) {
            recyclerView3.getViewTreeObserver().addOnPreDrawListener(new ek(recyclerView3, recyclerView3, ilVar));
        }
    }
}
