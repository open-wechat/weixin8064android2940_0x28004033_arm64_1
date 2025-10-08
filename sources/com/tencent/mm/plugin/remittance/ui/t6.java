package com.tencent.mm.plugin.remittance.ui;

import android.view.View;

/* loaded from: classes10.dex */
public class t6 extends com.tencent.mm.wallet_core.ui.z1 {

    /* renamed from: d */
    public final /* synthetic */ RemittanceHKUI f148652d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t6(RemittanceHKUI remittanceHKUI) {
        super(false);
        this.f148652d = remittanceHKUI;
    }

    @Override // com.tencent.mm.wallet_core.ui.z1
    public void onRealClick(View view) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RemittanceHKUI", "hy: on click banner", null);
        RemittanceHKUI remittanceHKUI = this.f148652d;
        if (com.tencent.mm.sdk.platformtools.x8.K0(remittanceHKUI.G1)) {
            return;
        }
        com.tencent.mm.wallet_core.ui.r1.Y(remittanceHKUI.getContext(), remittanceHKUI.G1, true);
    }
}
