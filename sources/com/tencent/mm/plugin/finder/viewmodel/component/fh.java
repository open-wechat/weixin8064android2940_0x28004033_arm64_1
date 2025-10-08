package com.tencent.mm.plugin.finder.viewmodel.component;

import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import com.tencent.mm.view.recyclerview.WxRecyclerAdapter;

/* loaded from: classes2.dex */
public final class fh implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ hh f126361d;

    public fh(hh hhVar) {
        this.f126361d = hhVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        RecyclerView recyclerView;
        androidx.recyclerview.widget.c2 adapter;
        hh hhVar = this.f126361d;
        RecyclerView recyclerView2 = hhVar.f126561d;
        int itemCount = (recyclerView2 == null || (adapter = recyclerView2.getAdapter()) == null) ? 0 : adapter.getItemCount();
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FullFeedGuideUIC", "[videoComplete] count=" + itemCount, null);
        if (itemCount < 1 || (recyclerView = hhVar.f126561d) == null) {
            return;
        }
        RecyclerView.LayoutManager layoutManager = recyclerView.getLayoutManager();
        LinearLayoutManager linearLayoutManager = layoutManager instanceof LinearLayoutManager ? (LinearLayoutManager) layoutManager : null;
        if (linearLayoutManager != null) {
            int iT = linearLayoutManager.t();
            androidx.recyclerview.widget.c2 adapter2 = recyclerView.getAdapter();
            if (iT < 0 || !(adapter2 instanceof WxRecyclerAdapter) || hhVar.f126567m == null) {
                return;
            }
            c75.c cVar = (c75.c) ph5.n0.Y(((WxRecyclerAdapter) adapter2).getData(), iT + 1);
            Long lValueOf = cVar != null ? Long.valueOf(cVar.getItemId()) : null;
            BaseFinderFeed baseFinderFeed = hhVar.f126567m;
            if (kotlin.jvm.internal.o.b(lValueOf, baseFinderFeed != null ? Long.valueOf(baseFinderFeed.getItemId()) : null)) {
                recyclerView.smoothScrollBy(0, (int) recyclerView.getContext().getResources().getDimension(R.dimen.c0));
            }
        }
    }
}
