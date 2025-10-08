package com.tencent.mm.plugin.finder.viewmodel.component;

import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.plugin.finder.feed.model.FinderFeedShareRelativeListLoader;
import com.tencent.mm.plugin.finder.view.manager.FinderLinearLayoutManager;

/* loaded from: classes2.dex */
public final class xm implements com.tencent.mm.plugin.finder.feed.model.internal.q0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ pn f128320a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ FinderFeedShareRelativeListLoader f128321b;

    public xm(pn pnVar, FinderFeedShareRelativeListLoader finderFeedShareRelativeListLoader) {
        this.f128320a = pnVar;
        this.f128321b = finderFeedShareRelativeListLoader;
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.internal.q0
    public void call(int i16) {
        pn pnVar = this.f128320a;
        RecyclerView recyclerView = pnVar.G3().getRecyclerView();
        RecyclerView.LayoutManager layoutManager = recyclerView.getLayoutManager();
        kotlin.jvm.internal.o.e(layoutManager, "null cannot be cast to non-null type com.tencent.mm.plugin.finder.view.manager.FinderLinearLayoutManager");
        pnVar.K3(false);
        pn.B3(pnVar, false);
        recyclerView.post(new wm(this.f128321b, (FinderLinearLayoutManager) layoutManager, pnVar));
    }
}
