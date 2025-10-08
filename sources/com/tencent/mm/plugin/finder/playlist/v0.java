package com.tencent.mm.plugin.finder.playlist;

import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.plugin.finder.feed.g10;
import com.tencent.mm.plugin.finder.feed.ui.FinderTopicTimelineUI;
import com.tencent.mm.plugin.finder.ui.i6;
import com.tencent.mm.plugin.finder.view.manager.FinderLinearLayoutManager;

/* loaded from: classes2.dex */
public final class v0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ t1 f115570d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ RecyclerView f115571e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ FinderLinearLayoutManager f115572f;

    public v0(t1 t1Var, RecyclerView recyclerView, FinderLinearLayoutManager finderLinearLayoutManager) {
        this.f115570d = t1Var;
        this.f115571e = recyclerView;
        this.f115572f = finderLinearLayoutManager;
    }

    @Override // java.lang.Runnable
    public final void run() {
        g10 g10Var = ((FinderTopicTimelineUI) this.f115570d.f115524a).B;
        if (g10Var == null) {
            kotlin.jvm.internal.o.o("viewCallback");
            throw null;
        }
        i6 i6Var = g10Var.f103038o;
        if (i6Var != null) {
            i6Var.o(this.f115571e, this.f115572f, 1, true);
        }
    }
}
