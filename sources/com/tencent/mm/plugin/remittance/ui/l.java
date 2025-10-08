package com.tencent.mm.plugin.remittance.ui;

import android.view.View;

/* loaded from: classes10.dex */
public class l extends com.tencent.mm.wallet_core.ui.z1 {

    /* renamed from: d */
    public final /* synthetic */ PersonalPayRemittanceUI f148476d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l(PersonalPayRemittanceUI personalPayRemittanceUI) {
        super(false);
        this.f148476d = personalPayRemittanceUI;
    }

    @Override // com.tencent.mm.wallet_core.ui.z1
    public void onRealClick(View view) {
        PersonalPayRemittanceUI personalPayRemittanceUI = this.f148476d;
        personalPayRemittanceUI.f147791q.z();
        personalPayRemittanceUI.f147791q = null;
        personalPayRemittanceUI.f147793s = true;
        personalPayRemittanceUI.M6(com.tencent.mm.ui.u2.CANCEL, "");
    }
}
