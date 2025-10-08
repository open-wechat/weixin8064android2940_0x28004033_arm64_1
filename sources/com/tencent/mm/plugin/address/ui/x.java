package com.tencent.mm.plugin.address.ui;

import android.content.res.Resources;
import android.view.View;
import android.widget.AdapterView;
import com.tencent.mm.R;

/* loaded from: classes13.dex */
public class x implements AdapterView.OnItemLongClickListener {

    /* renamed from: d */
    public final /* synthetic */ InvoiceListUI f70268d;

    public x(InvoiceListUI invoiceListUI) {
        this.f70268d = invoiceListUI;
    }

    @Override // android.widget.AdapterView.OnItemLongClickListener
    public boolean onItemLongClick(AdapterView adapterView, View view, int i16, long j16) throws Resources.NotFoundException {
        InvoiceListUI invoiceListUI = this.f70268d;
        tw4.e1.g(invoiceListUI.getContext(), null, invoiceListUI.getResources().getStringArray(R.array.u), null, new w(this, i16));
        return true;
    }
}
