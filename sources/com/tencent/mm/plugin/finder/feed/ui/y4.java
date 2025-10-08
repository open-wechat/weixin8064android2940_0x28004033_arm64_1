package com.tencent.mm.plugin.finder.feed.ui;

/* loaded from: classes.dex */
public final class y4 implements androidx.lifecycle.k0 {

    /* renamed from: d */
    public final /* synthetic */ FinderGameLivePostUI f104910d;

    public y4(FinderGameLivePostUI finderGameLivePostUI) {
        this.f104910d = finderGameLivePostUI;
    }

    @Override // androidx.lifecycle.k0
    public void onChanged(Object obj) {
        cc2.l8 l8Var;
        com.tencent.mm.plugin.finder.live.widget.w3 w3Var;
        com.tencent.mm.plugin.finder.live.viewmodel.o3 o3Var = (com.tencent.mm.plugin.finder.live.viewmodel.o3) obj;
        FinderGameLivePostUI activity = this.f104910d;
        kotlin.jvm.internal.o.g(activity, "activity");
        com.tencent.mm.plugin.finder.live.viewmodel.t5 t5Var = (com.tencent.mm.plugin.finder.live.viewmodel.t5) d05.z.f207384a.a(activity).a(com.tencent.mm.plugin.finder.live.viewmodel.t5.class);
        int i16 = o3Var.f110839b;
        cc2.p8 p8Var = t5Var.f110961e;
        if (p8Var == null || (l8Var = p8Var.f22527g) == null || (w3Var = l8Var.f22422b) == null) {
            return;
        }
        w3Var.a(i16, o3Var.f110838a);
    }
}
