package com.tencent.mm.plugin.address.ui;

import android.content.Intent;
import android.view.MenuItem;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes4.dex */
public class p0 implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d */
    public final /* synthetic */ QrcodeInvoiceUI f70239d;

    public p0(QrcodeInvoiceUI qrcodeInvoiceUI) {
        this.f70239d = qrcodeInvoiceUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) {
        Intent intent = new Intent();
        QrcodeInvoiceUI qrcodeInvoiceUI = this.f70239d;
        intent.setClass(qrcodeInvoiceUI, AddInvoiceUI.class);
        intent.putExtra("invoice_id", qrcodeInvoiceUI.f70078e);
        QrcodeInvoiceUI qrcodeInvoiceUI2 = this.f70239d;
        ArrayList arrayList = new ArrayList();
        arrayList.add(intent);
        Collections.reverse(arrayList);
        ie0.a.d(qrcodeInvoiceUI2, arrayList.toArray(), "com/tencent/mm/plugin/address/ui/QrcodeInvoiceUI$2", "onMenuItemClick", "(Landroid/view/MenuItem;)Z", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        qrcodeInvoiceUI2.startActivity((Intent) arrayList.get(0));
        ie0.a.f(qrcodeInvoiceUI2, "com/tencent/mm/plugin/address/ui/QrcodeInvoiceUI$2", "onMenuItemClick", "(Landroid/view/MenuItem;)Z", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        return true;
    }
}
