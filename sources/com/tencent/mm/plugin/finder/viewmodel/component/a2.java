package com.tencent.mm.plugin.finder.viewmodel.component;

import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.plugin.finder.view.manager.FinderLinearLayoutManager;

/* loaded from: classes.dex */
public final class a2 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ n2 f125688d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a2(n2 n2Var) {
        super(0);
        this.f125688d = n2Var;
    }

    @Override // di5.a
    public Object invoke() {
        RecyclerView recyclerViewE3 = this.f125688d.E3();
        if (recyclerViewE3 != null) {
            RecyclerView.LayoutManager layoutManager = recyclerViewE3.getLayoutManager();
            kotlin.jvm.internal.o.e(layoutManager, "null cannot be cast to non-null type com.tencent.mm.plugin.finder.view.manager.FinderLinearLayoutManager");
            int iW = ((FinderLinearLayoutManager) layoutManager).w() + 1;
            com.tencent.mm.sdk.platformtools.m2.j("FinderAddHistoryUIC", "[smoothScrollToNextPosition] nextPosition=" + iW, null);
            recyclerViewE3.post(new m2(recyclerViewE3, iW));
        }
        return oh5.f0.f319900a;
    }
}
