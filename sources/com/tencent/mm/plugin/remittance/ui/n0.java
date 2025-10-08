package com.tencent.mm.plugin.remittance.ui;

import android.content.DialogInterface;

/* loaded from: classes10.dex */
public class n0 implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.plugin.remittance.model.q0 f148523d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ RemittanceBaseUI f148524e;

    public n0(RemittanceBaseUI remittanceBaseUI, com.tencent.mm.plugin.remittance.model.q0 q0Var) {
        this.f148524e = remittanceBaseUI;
        this.f148523d = q0Var;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) throws ClassNotFoundException {
        com.tencent.mm.plugin.remittance.model.q0 q0Var = this.f148523d;
        String str = q0Var.D;
        int i17 = RemittanceBaseUI.C1;
        RemittanceBaseUI remittanceBaseUI = this.f148524e;
        remittanceBaseUI.T6(2, 3, str);
        if (remittanceBaseUI.X6(q0Var)) {
            return;
        }
        remittanceBaseUI.showLoading();
        remittanceBaseUI.Z6(q0Var.f147654d, remittanceBaseUI.f147815g, remittanceBaseUI.R, q0Var);
    }
}
