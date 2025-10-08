package com.tencent.mm.plugin.finder.feed;

import androidx.recyclerview.widget.RecyclerView;

/* loaded from: classes2.dex */
public final class q9 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ s9 f102950d;

    public q9(s9 s9Var) {
        this.f102950d = s9Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        RecyclerView recyclerView;
        androidx.recyclerview.widget.c2 adapter;
        androidx.recyclerview.widget.c2 adapter2;
        RecyclerView recyclerView2;
        androidx.recyclerview.widget.c2 adapter3;
        s9 s9Var = this.f102950d;
        int itemCount = 0;
        if (s9Var.f102773d - 1 >= 0 && (recyclerView2 = s9Var.f102776g) != null && (adapter3 = recyclerView2.getAdapter()) != null) {
            adapter3.notifyItemRangeChanged(0, s9Var.f102773d, new oh5.l(25, 1));
        }
        RecyclerView recyclerView3 = s9Var.f102776g;
        if (recyclerView3 != null && (adapter2 = recyclerView3.getAdapter()) != null) {
            itemCount = adapter2.getItemCount();
        }
        int i16 = itemCount - (s9Var.f102773d + 1);
        if (i16 <= 0 || (recyclerView = s9Var.f102776g) == null || (adapter = recyclerView.getAdapter()) == null) {
            return;
        }
        adapter.notifyItemRangeChanged(s9Var.f102773d + 1, i16, new oh5.l(25, 1));
    }
}
