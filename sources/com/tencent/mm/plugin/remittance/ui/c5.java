package com.tencent.mm.plugin.remittance.ui;

import wq4.kt3;

/* loaded from: classes10.dex */
public class c5 implements com.tencent.mm.plugin.wallet_core.utils.j0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ RemittanceDetailUI f148344a;

    public c5(RemittanceDetailUI remittanceDetailUI) {
        this.f148344a = remittanceDetailUI;
    }

    @Override // com.tencent.mm.plugin.wallet_core.utils.j0
    public void a(kt3 kt3Var) {
        int i16 = kt3Var.f403434e;
        RemittanceDetailUI remittanceDetailUI = this.f148344a;
        if (i16 == 2) {
            remittanceDetailUI.R6(remittanceDetailUI.f148056s1.f147566r.f406826g, "");
        } else if (i16 == 1) {
            remittanceDetailUI.finish();
        } else if (i16 == 6) {
            remittanceDetailUI.R6(remittanceDetailUI.f148056s1.f147566r.f406826g, kt3Var.f403438i);
        }
    }
}
