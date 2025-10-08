package com.tencent.mm.plugin.remittance.ui;

import android.content.DialogInterface;

/* loaded from: classes10.dex */
public class l0 implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.plugin.remittance.model.q0 f148477d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ RemittanceBaseUI f148478e;

    public l0(RemittanceBaseUI remittanceBaseUI, com.tencent.mm.plugin.remittance.model.q0 q0Var) {
        this.f148478e = remittanceBaseUI;
        this.f148477d = q0Var;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        com.tencent.mm.plugin.remittance.model.q0 q0Var = this.f148477d;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RemittanceBaseUI", "goto h5: %s", q0Var.f147673z.f344969d);
        com.tencent.mm.wallet_core.ui.r1.Y(this.f148478e.getContext(), q0Var.f147673z.f344969d, false);
    }
}
