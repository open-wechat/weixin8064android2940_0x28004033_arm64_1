package com.tencent.mm.plugin.finder.ui;

import androidx.recyclerview.widget.RecyclerView;

/* loaded from: classes2.dex */
public final class hb implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ FinderPostAtUI f121639d;

    public hb(FinderPostAtUI finderPostAtUI) {
        this.f121639d = finderPostAtUI;
    }

    @Override // java.lang.Runnable
    public final void run() {
        RecyclerView recyclerView = this.f121639d.f120997z;
        if (recyclerView == null) {
            kotlin.jvm.internal.o.o("recyclerView");
            throw null;
        }
        androidx.recyclerview.widget.c2 adapter = recyclerView.getAdapter();
        kotlin.jvm.internal.o.e(adapter, "null cannot be cast to non-null type com.tencent.mm.plugin.finder.ui.FinderPostAtUI.SelectAtContactAdapter");
        ((ab) adapter).notifyDataSetChanged();
    }
}
