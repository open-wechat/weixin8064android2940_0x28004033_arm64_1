package com.tencent.mm.plugin.finder.feed.ui;

/* loaded from: classes3.dex */
public final class on implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ OccupyFinderUI39 f104608d;

    public on(OccupyFinderUI39 occupyFinderUI39) {
        this.f104608d = occupyFinderUI39;
    }

    @Override // java.lang.Runnable
    public final void run() {
        OccupyFinderUI39 occupyFinderUI39 = this.f104608d;
        if (occupyFinderUI39.f103888x == null) {
            occupyFinderUI39.f103888x = new com.tencent.mm.ui.tools.z3(occupyFinderUI39);
            OccupyFinderUI39 occupyFinderUI392 = this.f104608d;
            com.tencent.mm.ui.tools.z3 z3Var = occupyFinderUI392.f103888x;
            if (z3Var != null) {
                z3Var.f197543b = new nn(occupyFinderUI392);
            }
        }
        com.tencent.mm.ui.tools.z3 z3Var2 = this.f104608d.f103888x;
        if (z3Var2 != null) {
            z3Var2.e();
        }
    }
}
