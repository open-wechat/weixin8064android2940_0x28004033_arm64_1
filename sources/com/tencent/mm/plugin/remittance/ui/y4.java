package com.tencent.mm.plugin.remittance.ui;

import wq4.kt3;

/* loaded from: classes10.dex */
public class y4 implements com.tencent.mm.plugin.wallet_core.utils.j0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ RemittanceDetailUI f148720a;

    public y4(RemittanceDetailUI remittanceDetailUI) {
        this.f148720a = remittanceDetailUI;
    }

    @Override // com.tencent.mm.plugin.wallet_core.utils.j0
    public void a(kt3 kt3Var) {
        int i16 = kt3Var.f403434e;
        RemittanceDetailUI remittanceDetailUI = this.f148720a;
        if (i16 == 2) {
            remittanceDetailUI.R6(remittanceDetailUI.f148054r1.f147603g, "");
        } else if (i16 == 1) {
            remittanceDetailUI.finish();
        }
    }
}
