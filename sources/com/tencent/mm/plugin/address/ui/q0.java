package com.tencent.mm.plugin.address.ui;

import android.view.View;
import java.util.ArrayList;
import tw4.d5;

/* loaded from: classes4.dex */
public class q0 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ QrcodeInvoiceUI f70243d;

    public q0(QrcodeInvoiceUI qrcodeInvoiceUI) {
        this.f70243d = qrcodeInvoiceUI;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/address/ui/QrcodeInvoiceUI$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        QrcodeInvoiceUI qrcodeInvoiceUI = this.f70243d;
        d5 d5Var = qrcodeInvoiceUI.f70089s;
        if (d5Var != null && d5Var.isShowing()) {
            qrcodeInvoiceUI.f70089s.dismiss();
        }
        ie0.a.h(this, "com/tencent/mm/plugin/address/ui/QrcodeInvoiceUI$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
