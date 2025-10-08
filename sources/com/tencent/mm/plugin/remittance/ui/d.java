package com.tencent.mm.plugin.remittance.ui;

import android.view.View;

/* loaded from: classes10.dex */
public class d extends com.tencent.mm.wallet_core.ui.z1 {

    /* renamed from: d */
    public final /* synthetic */ F2FAppBrandRemittanceUI f148351d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(F2FAppBrandRemittanceUI f2FAppBrandRemittanceUI) {
        super(false);
        this.f148351d = f2FAppBrandRemittanceUI;
    }

    @Override // com.tencent.mm.wallet_core.ui.z1
    public void onRealClick(View view) {
        F2FAppBrandRemittanceUI f2FAppBrandRemittanceUI = this.f148351d;
        f2FAppBrandRemittanceUI.f147773i.z();
        f2FAppBrandRemittanceUI.f147773i = null;
        f2FAppBrandRemittanceUI.K6(com.tencent.mm.ui.q2.CANCEL, "");
        com.tencent.mm.plugin.report.service.g0.INSTANCE.c(19821, 3, f2FAppBrandRemittanceUI.f147769e, 0);
    }
}
