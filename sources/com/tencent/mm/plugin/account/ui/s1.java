package com.tencent.mm.plugin.account.ui;

/* loaded from: classes4.dex */
public final class s1 implements com.tencent.mm.ui.widget.dialog.l3 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ GateWayMobileUI f69811a;

    public s1(GateWayMobileUI gateWayMobileUI) {
        this.f69811a = gateWayMobileUI;
    }

    @Override // com.tencent.mm.ui.widget.dialog.l3
    public final void a() {
        GateWayMobileUI gateWayMobileUI = this.f69811a;
        com.tencent.mm.ui.widget.dialog.o3 o3Var = gateWayMobileUI.f69039n;
        if (o3Var != null) {
            o3Var.z();
        }
        gateWayMobileUI.f69039n = null;
    }
}
