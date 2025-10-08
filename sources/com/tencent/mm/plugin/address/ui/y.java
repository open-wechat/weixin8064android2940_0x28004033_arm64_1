package com.tencent.mm.plugin.address.ui;

import android.view.MenuItem;

/* loaded from: classes6.dex */
public class y implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ InvoiceListUI f70272d;

    public y(InvoiceListUI invoiceListUI) {
        this.f70272d = invoiceListUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) {
        InvoiceListUI invoiceListUI = this.f70272d;
        invoiceListUI.setResult(0);
        invoiceListUI.finish();
        return true;
    }
}
