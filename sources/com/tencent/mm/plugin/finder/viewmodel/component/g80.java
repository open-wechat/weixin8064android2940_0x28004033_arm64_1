package com.tencent.mm.plugin.finder.viewmodel.component;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.RecyclerView;

/* loaded from: classes2.dex */
public final class g80 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ k80 f126434d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g80(k80 k80Var) {
        super(0);
        this.f126434d = k80Var;
    }

    @Override // di5.a
    public Object invoke() {
        androidx.recyclerview.widget.c2 adapter;
        com.tencent.mm.plugin.finder.storage.a20 a20Var = com.tencent.mm.plugin.finder.storage.a20.f118939a;
        boolean z16 = false;
        boolean z17 = ((Number) ((o32.g) ((oh5.n) com.tencent.mm.plugin.finder.storage.a20.f119304y5).getValue()).p()).intValue() == 1;
        k80 k80Var = this.f126434d;
        AppCompatActivity activity = k80Var.getActivity();
        kotlin.jvm.internal.o.g(activity, "activity");
        FinderHomeUIC finderHomeUIC = (FinderHomeUIC) d05.z.f207384a.a(activity).e(FinderHomeUIC.class);
        if (finderHomeUIC != null && finderHomeUIC.C3() != k80Var.B3()) {
            z16 = true;
        }
        com.tencent.mm.sdk.platformtools.m2.j("FinderTwoFlowTimelineUIC", "FinderNextTabPreloadEvent: showPreloadResultWhenSwitchTab=" + z17 + ", isFragmentUnFocus=" + z16, null);
        if (z17 && z16) {
            com.tencent.mm.plugin.finder.feed.la laVar = k80Var.f126884e;
            if (laVar == null) {
                kotlin.jvm.internal.o.o("presenter");
                throw null;
            }
            laVar.f103191e.getDataListJustForAdapter().clear();
            com.tencent.mm.plugin.finder.feed.ua uaVar = k80Var.f126885f;
            if (uaVar == null) {
                kotlin.jvm.internal.o.o("viewCallback");
                throw null;
            }
            RecyclerView recyclerView = uaVar.getRecyclerView();
            if (recyclerView != null && (adapter = recyclerView.getAdapter()) != null) {
                adapter.notifyDataSetChanged();
            }
        }
        return oh5.f0.f319900a;
    }
}
