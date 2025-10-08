package com.tencent.mm.plugin.finder.feed.ui;

import androidx.appcompat.app.AppCompatActivity;

/* loaded from: classes3.dex */
public final class b8 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderLiveAnchorUI f103962d;

    public b8(FinderLiveAnchorUI finderLiveAnchorUI) {
        this.f103962d = finderLiveAnchorUI;
    }

    @Override // java.lang.Runnable
    public final void run() {
        FinderLiveAnchorUI finderLiveAnchorUI = this.f103962d;
        if (finderLiveAnchorUI.f103532v == null) {
            AppCompatActivity context = finderLiveAnchorUI.getContext();
            kotlin.jvm.internal.o.e(context, "null cannot be cast to non-null type android.app.Activity");
            finderLiveAnchorUI.f103532v = new com.tencent.mm.ui.tools.z3(context);
            FinderLiveAnchorUI finderLiveAnchorUI2 = this.f103962d;
            com.tencent.mm.ui.tools.z3 z3Var = finderLiveAnchorUI2.f103532v;
            if (z3Var != null) {
                z3Var.f197543b = new a8(finderLiveAnchorUI2);
            }
        }
        com.tencent.mm.ui.tools.z3 z3Var2 = this.f103962d.f103532v;
        if (z3Var2 != null) {
            z3Var2.e();
        }
    }
}
