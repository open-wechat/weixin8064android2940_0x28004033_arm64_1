package com.tencent.mm.plugin.address.ui;

import android.view.MenuItem;

/* loaded from: classes4.dex */
public class o0 implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d */
    public final /* synthetic */ QrcodeInvoiceUI f70231d;

    public o0(QrcodeInvoiceUI qrcodeInvoiceUI) {
        this.f70231d = qrcodeInvoiceUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) {
        QrcodeInvoiceUI qrcodeInvoiceUI = this.f70231d;
        qrcodeInvoiceUI.setResult(0);
        qrcodeInvoiceUI.finish();
        return true;
    }
}
