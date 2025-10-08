package com.tencent.mm.plugin.remittance.ui;

import android.content.DialogInterface;

/* loaded from: classes10.dex */
public class h1 implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f148427d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.plugin.remittance.model.q0 f148428e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ RemittanceBaseUI f148429f;

    public h1(RemittanceBaseUI remittanceBaseUI, String str, com.tencent.mm.plugin.remittance.model.q0 q0Var) {
        this.f148429f = remittanceBaseUI;
        this.f148427d = str;
        this.f148428e = q0Var;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) throws ClassNotFoundException {
        RemittanceBaseUI remittanceBaseUI = this.f148429f;
        remittanceBaseUI.showLoading();
        remittanceBaseUI.Z6(this.f148427d, remittanceBaseUI.f147815g, remittanceBaseUI.R, this.f148428e);
    }
}
