package com.tencent.mm.plugin.finder.feed.ui;

/* loaded from: classes6.dex */
public final class g9 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ FinderLiveCreateVisitorModeUI f104322d;

    public g9(FinderLiveCreateVisitorModeUI finderLiveCreateVisitorModeUI) {
        this.f104322d = finderLiveCreateVisitorModeUI;
    }

    @Override // java.lang.Runnable
    public final void run() {
        FinderLiveCreateVisitorModeUI finderLiveCreateVisitorModeUI = this.f104322d;
        if (finderLiveCreateVisitorModeUI.L == null) {
            finderLiveCreateVisitorModeUI.L = new com.tencent.mm.ui.tools.z3(finderLiveCreateVisitorModeUI);
            FinderLiveCreateVisitorModeUI finderLiveCreateVisitorModeUI2 = this.f104322d;
            com.tencent.mm.ui.tools.z3 z3Var = finderLiveCreateVisitorModeUI2.L;
            if (z3Var != null) {
                z3Var.f197543b = new f9(finderLiveCreateVisitorModeUI2);
            }
        }
        com.tencent.mm.ui.tools.z3 z3Var2 = this.f104322d.L;
        if (z3Var2 != null) {
            z3Var2.e();
        }
    }
}
