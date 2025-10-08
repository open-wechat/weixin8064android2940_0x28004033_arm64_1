package com.tencent.mm.plugin.finder.ui;

import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.plugin.finder.feed.model.FinderFeedShareRelativeListLoader;
import com.tencent.mm.plugin.finder.view.manager.FinderLinearLayoutManager;

/* loaded from: classes2.dex */
public final class wh implements com.tencent.mm.plugin.finder.feed.model.internal.q0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ FinderShareFeedRelUI f122224a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ FinderFeedShareRelativeListLoader f122225b;

    public wh(FinderShareFeedRelUI finderShareFeedRelUI, FinderFeedShareRelativeListLoader finderFeedShareRelativeListLoader) {
        this.f122224a = finderShareFeedRelUI;
        this.f122225b = finderFeedShareRelativeListLoader;
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.internal.q0
    public void call(int i16) {
        FinderShareFeedRelUI finderShareFeedRelUI = this.f122224a;
        com.tencent.mm.plugin.finder.feed.v8 v8Var = finderShareFeedRelUI.B;
        if (v8Var == null) {
            kotlin.jvm.internal.o.o("viewCallback");
            throw null;
        }
        RecyclerView recyclerView = v8Var.getRecyclerView();
        RecyclerView.LayoutManager layoutManager = recyclerView.getLayoutManager();
        kotlin.jvm.internal.o.e(layoutManager, "null cannot be cast to non-null type com.tencent.mm.plugin.finder.view.manager.FinderLinearLayoutManager");
        finderShareFeedRelUI.E7(false);
        finderShareFeedRelUI.F7(false);
        recyclerView.post(new vh((FinderLinearLayoutManager) layoutManager, this.f122225b, finderShareFeedRelUI));
        zk zkVar = finderShareFeedRelUI.A;
        if (zkVar != null) {
            zkVar.x0();
        } else {
            kotlin.jvm.internal.o.o("presenter");
            throw null;
        }
    }
}
