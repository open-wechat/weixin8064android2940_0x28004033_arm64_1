package com.tencent.mm.plugin.finder.viewmodel.component;

import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.plugin.finder.view.manager.FinderLinearLayoutManager;

/* loaded from: classes2.dex */
public final class zm extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ pn f128506d;

    /* renamed from: e */
    public final /* synthetic */ sf2.r1 f128507e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zm(pn pnVar, sf2.r1 r1Var) {
        super(0);
        this.f128506d = pnVar;
        this.f128507e = r1Var;
    }

    @Override // di5.a
    public Object invoke() {
        pn pnVar = this.f128506d;
        pnVar.C3(this.f128507e);
        com.tencent.mm.plugin.finder.feed.dc dcVar = pnVar.f127432i;
        if (dcVar == null) {
            kotlin.jvm.internal.o.o("viewCallback");
            throw null;
        }
        RecyclerView recyclerView = dcVar.getRecyclerView();
        RecyclerView.LayoutManager layoutManager = recyclerView.getLayoutManager();
        FinderLinearLayoutManager finderLinearLayoutManager = layoutManager instanceof FinderLinearLayoutManager ? (FinderLinearLayoutManager) layoutManager : null;
        if (finderLinearLayoutManager != null) {
            recyclerView.post(new bn(pnVar, finderLinearLayoutManager, recyclerView));
        }
        return oh5.f0.f319900a;
    }
}
