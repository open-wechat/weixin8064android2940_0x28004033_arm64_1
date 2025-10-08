package com.tencent.mm.plugin.remittance.ui;

import android.content.DialogInterface;

/* loaded from: classes10.dex */
public class c7 implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.plugin.remittance.model.j1 f148347d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ RemittanceOSUI f148348e;

    public c7(RemittanceOSUI remittanceOSUI, com.tencent.mm.plugin.remittance.model.j1 j1Var) {
        this.f148348e = remittanceOSUI;
        this.f148347d = j1Var;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        this.f148348e.g7(this.f148347d.f147556f);
    }
}
