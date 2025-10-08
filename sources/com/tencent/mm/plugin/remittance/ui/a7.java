package com.tencent.mm.plugin.remittance.ui;

import android.content.DialogInterface;

/* loaded from: classes10.dex */
public class a7 implements DialogInterface.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ com.tencent.mm.plugin.remittance.model.j1 f148314d;

    /* renamed from: e */
    public final /* synthetic */ RemittanceOSUI f148315e;

    public a7(RemittanceOSUI remittanceOSUI, com.tencent.mm.plugin.remittance.model.j1 j1Var) {
        this.f148315e = remittanceOSUI;
        this.f148314d = j1Var;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        this.f148315e.g7(this.f148314d.f147556f);
    }
}
