package com.tencent.mm.plugin.address.ui;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes6.dex */
public class u implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ InvoiceListUI f70257d;

    public u(InvoiceListUI invoiceListUI) {
        this.f70257d = invoiceListUI;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/address/ui/InvoiceListUI$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        int i16 = InvoiceListUI.f70057p;
        InvoiceListUI invoiceListUI = this.f70257d;
        invoiceListUI.getClass();
        com.tencent.mm.plugin.report.service.g0.INSTANCE.c(14199, 2);
        invoiceListUI.K6(0);
        ie0.a.h(this, "com/tencent/mm/plugin/address/ui/InvoiceListUI$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
