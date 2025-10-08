package com.tencent.mm.plugin.finder.viewmodel.component;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.RecyclerView;

/* loaded from: classes2.dex */
public final class p70 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ u70 f127358d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p70(u70 u70Var) {
        super(0);
        this.f127358d = u70Var;
    }

    @Override // di5.a
    public Object invoke() {
        androidx.recyclerview.widget.c2 adapter;
        com.tencent.mm.plugin.finder.storage.a20 a20Var = com.tencent.mm.plugin.finder.storage.a20.f118939a;
        boolean z16 = false;
        boolean z17 = ((Number) ((o32.g) ((oh5.n) com.tencent.mm.plugin.finder.storage.a20.f119304y5).getValue()).p()).intValue() == 1;
        u70 u70Var = this.f127358d;
        AppCompatActivity activity = u70Var.getActivity();
        kotlin.jvm.internal.o.g(activity, "activity");
        FinderHomeUIC finderHomeUIC = (FinderHomeUIC) d05.z.f207384a.a(activity).e(FinderHomeUIC.class);
        if (finderHomeUIC != null && finderHomeUIC.C3() != u70Var.G3()) {
            z16 = true;
        }
        com.tencent.mm.sdk.platformtools.m2.j("Finder.TimelineUIC", "FinderNextTabPreloadEvent: tabType=" + u70Var.G3() + ", showPreloadResultWhenSwitchTab=" + z17 + ", isFragmentUnFocus=" + z16, null);
        if (z17 && z16) {
            com.tencent.mm.plugin.finder.feed.nr nrVar = u70Var.f127986d;
            if (nrVar == null) {
                kotlin.jvm.internal.o.o("presenter");
                throw null;
            }
            ((com.tencent.mm.plugin.finder.feed.yx) nrVar).C.getDataListJustForAdapter().clear();
            com.tencent.mm.plugin.finder.feed.or orVar = u70Var.f127987e;
            if (orVar == null) {
                kotlin.jvm.internal.o.o("viewCallback");
                throw null;
            }
            RecyclerView recyclerView = ((com.tencent.mm.plugin.finder.feed.gz) orVar).getRecyclerView();
            if (recyclerView != null && (adapter = recyclerView.getAdapter()) != null) {
                adapter.notifyDataSetChanged();
            }
        }
        return oh5.f0.f319900a;
    }
}
