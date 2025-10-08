package com.tencent.mm.plugin.remittance.ui;

import android.content.DialogInterface;

/* loaded from: classes10.dex */
public class p0 implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.plugin.remittance.model.q0 f148559d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ RemittanceBaseUI f148560e;

    public p0(RemittanceBaseUI remittanceBaseUI, com.tencent.mm.plugin.remittance.model.q0 q0Var) {
        this.f148560e = remittanceBaseUI;
        this.f148559d = q0Var;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) throws ClassNotFoundException {
        int i17 = RemittanceBaseUI.C1;
        RemittanceBaseUI remittanceBaseUI = this.f148560e;
        com.tencent.mm.plugin.remittance.model.q0 q0Var = this.f148559d;
        if (remittanceBaseUI.X6(q0Var)) {
            return;
        }
        remittanceBaseUI.showLoading();
        remittanceBaseUI.Z6(q0Var.f147654d, remittanceBaseUI.f147815g, remittanceBaseUI.R, q0Var);
    }
}
