package com.tencent.mm.plugin.finder.playlist;

import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.plugin.finder.ui.FinderShareFeedRelUI;
import com.tencent.mm.plugin.finder.ui.i6;
import com.tencent.mm.plugin.finder.view.manager.FinderLinearLayoutManager;

/* loaded from: classes2.dex */
public final class u0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ t1 f115559d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ RecyclerView f115560e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ FinderLinearLayoutManager f115561f;

    public u0(t1 t1Var, RecyclerView recyclerView, FinderLinearLayoutManager finderLinearLayoutManager) {
        this.f115559d = t1Var;
        this.f115560e = recyclerView;
        this.f115561f = finderLinearLayoutManager;
    }

    @Override // java.lang.Runnable
    public final void run() {
        i6 i6Var = ((FinderShareFeedRelUI) this.f115559d.f115524a).g7().f103038o;
        if (i6Var != null) {
            i6Var.o(this.f115560e, this.f115561f, 1, true);
        }
    }
}
