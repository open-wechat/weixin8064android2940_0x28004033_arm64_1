package com.tencent.mm.plugin.remittance.ui;

import android.content.DialogInterface;

/* loaded from: classes10.dex */
public class o0 implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.plugin.remittance.model.q0 f148541d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ RemittanceBaseUI f148542e;

    public o0(RemittanceBaseUI remittanceBaseUI, com.tencent.mm.plugin.remittance.model.q0 q0Var) {
        this.f148542e = remittanceBaseUI;
        this.f148541d = q0Var;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        String str = this.f148541d.D;
        int i17 = RemittanceBaseUI.C1;
        this.f148542e.T6(2, 2, str);
    }
}
