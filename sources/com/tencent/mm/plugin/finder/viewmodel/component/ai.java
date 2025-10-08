package com.tencent.mm.plugin.finder.viewmodel.component;

import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.view.recyclerview.WxRecyclerAdapter;

/* loaded from: classes2.dex */
public final class ai implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ RecyclerView f125756d;

    public ai(RecyclerView recyclerView) {
        this.f125756d = recyclerView;
    }

    @Override // java.lang.Runnable
    public final void run() {
        androidx.recyclerview.widget.c2 adapter = this.f125756d.getAdapter();
        WxRecyclerAdapter wxRecyclerAdapter = adapter instanceof WxRecyclerAdapter ? (WxRecyclerAdapter) adapter : null;
        if (wxRecyclerAdapter == null || wxRecyclerAdapter.getItemCount() <= 0) {
            return;
        }
        wxRecyclerAdapter.notifyItemRangeChanged(0, wxRecyclerAdapter.getItemCount(), new oh5.l(30, 1));
    }
}
