package com.tencent.mm.plugin.address.ui;

import android.view.MenuItem;

/* loaded from: classes6.dex */
public class z implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ InvoiceListUI f70278d;

    public z(InvoiceListUI invoiceListUI) {
        this.f70278d = invoiceListUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) {
        int i16 = InvoiceListUI.f70057p;
        InvoiceListUI invoiceListUI = this.f70278d;
        invoiceListUI.getClass();
        com.tencent.mm.plugin.report.service.g0.INSTANCE.c(14199, 2);
        invoiceListUI.K6(0);
        return true;
    }
}
