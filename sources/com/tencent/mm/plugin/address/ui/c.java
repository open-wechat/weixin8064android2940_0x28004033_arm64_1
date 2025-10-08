package com.tencent.mm.plugin.address.ui;

import android.view.MenuItem;

/* loaded from: classes13.dex */
public class c implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ AddInvoiceUI f70153d;

    public c(AddInvoiceUI addInvoiceUI) {
        this.f70153d = addInvoiceUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) {
        int i16 = AddInvoiceUI.A;
        this.f70153d.L6();
        return true;
    }
}
