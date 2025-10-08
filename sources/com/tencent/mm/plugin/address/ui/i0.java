package com.tencent.mm.plugin.address.ui;

import android.view.View;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.ArrayList;

/* loaded from: classes6.dex */
public class i0 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ InvoiceQrcodeTextView f70186d;

    public i0(InvoiceQrcodeTextView invoiceQrcodeTextView) {
        this.f70186d = invoiceQrcodeTextView;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/address/ui/InvoiceQrcodeTextView$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        InvoiceQrcodeTextView invoiceQrcodeTextView = this.f70186d;
        if (invoiceQrcodeTextView.f70069g.getVisibility() == 0) {
            if (!invoiceQrcodeTextView.f70073n || invoiceQrcodeTextView.f70072m == 2 || x8.K0(invoiceQrcodeTextView.getText())) {
                invoiceQrcodeTextView.getClass();
            } else {
                invoiceQrcodeTextView.f70068f.setText("");
                invoiceQrcodeTextView.c(invoiceQrcodeTextView.f70068f.isFocused());
            }
        }
        ie0.a.h(this, "com/tencent/mm/plugin/address/ui/InvoiceQrcodeTextView$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
