package com.tencent.mm.plugin.remittance.ui;

import android.content.DialogInterface;

/* loaded from: classes10.dex */
public class a8 implements DialogInterface.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ RemittanceResultOldUI f148316d;

    public a8(RemittanceResultOldUI remittanceResultOldUI) {
        this.f148316d = remittanceResultOldUI;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        int i17 = RemittanceResultOldUI.f148274m;
        RemittanceResultOldUI remittanceResultOldUI = this.f148316d;
        remittanceResultOldUI.getProcess().f(remittanceResultOldUI, remittanceResultOldUI.getInput());
        new com.tencent.mm.sdk.platformtools.q3().postDelayed(new b8(remittanceResultOldUI), 100L);
    }
}
