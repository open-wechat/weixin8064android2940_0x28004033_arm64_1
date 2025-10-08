package com.tencent.mm.plugin.remittance.ui;

/* loaded from: classes10.dex */
public class m6 implements com.tencent.mm.sdk.platformtools.d4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ RemittanceF2fDynamicCodeUI f148516d;

    public m6(RemittanceF2fDynamicCodeUI remittanceF2fDynamicCodeUI, f6 f6Var) {
        this.f148516d = remittanceF2fDynamicCodeUI;
    }

    @Override // com.tencent.mm.sdk.platformtools.d4
    public boolean onTimerExpired() {
        RemittanceF2fDynamicCodeUI remittanceF2fDynamicCodeUI = this.f148516d;
        if (remittanceF2fDynamicCodeUI.E) {
            return true;
        }
        remittanceF2fDynamicCodeUI.F = System.currentTimeMillis();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RemittanceF2fDynamicCodeUI", "do get dynamic code %s", remittanceF2fDynamicCodeUI.f148086o);
        remittanceF2fDynamicCodeUI.E = true;
        remittanceF2fDynamicCodeUI.doSceneProgress(new com.tencent.mm.plugin.remittance.model.v(remittanceF2fDynamicCodeUI.f148080f, remittanceF2fDynamicCodeUI.f148081g, remittanceF2fDynamicCodeUI.f148082h, remittanceF2fDynamicCodeUI.f148083i, remittanceF2fDynamicCodeUI.f148084m, remittanceF2fDynamicCodeUI.f148085n, remittanceF2fDynamicCodeUI.f148086o, remittanceF2fDynamicCodeUI.f148087p, remittanceF2fDynamicCodeUI.f148088q), false);
        return true;
    }
}
