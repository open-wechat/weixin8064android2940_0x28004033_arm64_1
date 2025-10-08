package com.tencent.mm.plugin.address.ui;

import android.view.View;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.ArrayList;

/* loaded from: classes13.dex */
public class q implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ InvoiceEditView f70242d;

    public q(InvoiceEditView invoiceEditView) {
        this.f70242d = invoiceEditView;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/address/ui/InvoiceEditView$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        InvoiceEditView invoiceEditView = this.f70242d;
        if (invoiceEditView.f70048i.getVisibility() == 0) {
            if (!invoiceEditView.f70053q || invoiceEditView.f70052p == 2 || x8.K0(invoiceEditView.getText())) {
                invoiceEditView.getClass();
            } else {
                invoiceEditView.f70047h.setText("");
                invoiceEditView.d(invoiceEditView.f70047h.isFocused());
            }
        }
        ie0.a.h(this, "com/tencent/mm/plugin/address/ui/InvoiceEditView$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
