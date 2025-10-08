package com.tencent.mm.plugin.remittance.mobile.ui;

import android.content.DialogInterface;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes.dex */
public class h implements DialogInterface.OnClickListener {
    public h(BankMobileRemittanceChooseUI bankMobileRemittanceChooseUI) {
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        m2.j("MicroMsg.BankMobile.BankMobileRemittanceChooseUI", "click AlertDialog", null);
    }
}
