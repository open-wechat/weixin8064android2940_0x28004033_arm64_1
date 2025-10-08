package com.tencent.mm.plugin.address.ui;

import android.content.Intent;
import android.view.View;
import android.widget.AdapterView;
import java.util.ArrayList;

/* loaded from: classes13.dex */
public class v implements AdapterView.OnItemClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ InvoiceListUI f70260d;

    public v(InvoiceListUI invoiceListUI) {
        this.f70260d = invoiceListUI;
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public void onItemClick(AdapterView adapterView, View view, int i16, long j16) {
        ry2.b bVar;
        ArrayList arrayList = new ArrayList();
        arrayList.add(adapterView);
        arrayList.add(view);
        arrayList.add(Integer.valueOf(i16));
        arrayList.add(Long.valueOf(j16));
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/address/ui/InvoiceListUI$2", "android/widget/AdapterView$OnItemClickListener", "onItemClick", "(Landroid/widget/AdapterView;Landroid/view/View;IJ)V", this, array);
        synchronized (this.f70260d.f70061h) {
            if (i16 < this.f70260d.f70063m.size()) {
                InvoiceListUI invoiceListUI = this.f70260d;
                invoiceListUI.f70058e = (ry2.b) invoiceListUI.f70063m.get(i16);
                InvoiceListUI invoiceListUI2 = this.f70260d;
                if (invoiceListUI2.f70064n || (bVar = invoiceListUI2.f70058e) == null) {
                    ry2.b bVar2 = invoiceListUI2.f70058e;
                    if (bVar2 != null && bVar2.f350663d != 0) {
                        Intent intent = new Intent();
                        intent.putExtra("choose_invoice_title_info", r01.b.a(this.f70260d.f70058e));
                        this.f70260d.setResult(-1, intent);
                        this.f70260d.finish();
                    }
                } else {
                    invoiceListUI2.K6(bVar.f350663d);
                }
            }
        }
        this.f70260d.f70059f.notifyDataSetChanged();
        ie0.a.h(this, "com/tencent/mm/plugin/address/ui/InvoiceListUI$2", "android/widget/AdapterView$OnItemClickListener", "onItemClick", "(Landroid/widget/AdapterView;Landroid/view/View;IJ)V");
    }
}
