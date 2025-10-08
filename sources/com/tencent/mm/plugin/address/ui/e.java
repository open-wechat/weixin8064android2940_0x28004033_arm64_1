package com.tencent.mm.plugin.address.ui;

import android.content.DialogInterface;

/* loaded from: classes13.dex */
public class e implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ AddInvoiceUI f70164d;

    public e(AddInvoiceUI addInvoiceUI) {
        this.f70164d = addInvoiceUI;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        AddInvoiceUI addInvoiceUI = this.f70164d;
        addInvoiceUI.setResult(0);
        addInvoiceUI.finish();
    }
}
