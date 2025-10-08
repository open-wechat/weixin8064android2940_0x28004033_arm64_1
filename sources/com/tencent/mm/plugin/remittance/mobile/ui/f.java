package com.tencent.mm.plugin.remittance.mobile.ui;

import android.content.Intent;

/* loaded from: classes.dex */
public class f implements mq4.i {

    /* renamed from: a */
    public final /* synthetic */ BankMobileRemittanceChooseUI f147356a;

    public f(BankMobileRemittanceChooseUI bankMobileRemittanceChooseUI) {
        this.f147356a = bankMobileRemittanceChooseUI;
    }

    @Override // mq4.i
    public void onKindaBusinessCallback(Intent intent) {
        if (intent.getIntExtra("pay_success", 0) != 1) {
            return;
        }
        rd5.u0 u0Var = rd5.t0.f344539d;
        e eVar = new e(this);
        rd5.t0 t0Var = (rd5.t0) u0Var;
        t0Var.getClass();
        t0Var.z(eVar, 200L, false);
    }
}
