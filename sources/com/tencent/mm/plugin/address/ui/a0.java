package com.tencent.mm.plugin.address.ui;

import android.content.DialogInterface;

/* loaded from: classes6.dex */
public class a0 implements DialogInterface.OnClickListener {
    public a0(InvoiceListUI invoiceListUI) {
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.InvoiceListUI", "dismiss DisclaimerDailog...", null);
        dialogInterface.dismiss();
    }
}
