package com.tencent.mm.plugin.remittance.ui;

import android.content.DialogInterface;

/* loaded from: classes10.dex */
public class d7 implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.plugin.remittance.model.j1 f148361d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ RemittanceOSUI f148362e;

    public d7(RemittanceOSUI remittanceOSUI, com.tencent.mm.plugin.remittance.model.j1 j1Var) {
        this.f148362e = remittanceOSUI;
        this.f148361d = j1Var;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        this.f148362e.f7(this.f148361d.f147557g);
    }
}
