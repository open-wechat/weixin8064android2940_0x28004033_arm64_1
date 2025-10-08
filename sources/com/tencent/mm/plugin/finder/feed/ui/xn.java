package com.tencent.mm.plugin.finder.feed.ui;

/* loaded from: classes3.dex */
public final class xn implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ OccupyFinderUI40 f104904d;

    public xn(OccupyFinderUI40 occupyFinderUI40) {
        this.f104904d = occupyFinderUI40;
    }

    @Override // java.lang.Runnable
    public final void run() {
        OccupyFinderUI40 occupyFinderUI40 = this.f104904d;
        if (occupyFinderUI40.B == null) {
            occupyFinderUI40.B = new com.tencent.mm.ui.tools.z3(occupyFinderUI40);
            OccupyFinderUI40 occupyFinderUI402 = this.f104904d;
            com.tencent.mm.ui.tools.z3 z3Var = occupyFinderUI402.B;
            if (z3Var != null) {
                z3Var.f197543b = new wn(occupyFinderUI402);
            }
        }
        com.tencent.mm.ui.tools.z3 z3Var2 = this.f104904d.B;
        if (z3Var2 != null) {
            z3Var2.e();
        }
    }
}
