package com.tencent.mm.plugin.address.ui;

import android.view.View;
import com.tencent.mm.R;
import java.util.ArrayList;
import tw4.d5;

/* loaded from: classes4.dex */
public class s0 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ QrcodeInvoiceUI f70249d;

    public s0(QrcodeInvoiceUI qrcodeInvoiceUI) {
        this.f70249d = qrcodeInvoiceUI;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        QrcodeInvoiceUI qrcodeInvoiceUI;
        d5 d5Var;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/address/ui/QrcodeInvoiceUI$5", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        if (view.getId() == R.id.hfp && (d5Var = (qrcodeInvoiceUI = this.f70249d).f70089s) != null && d5Var.isShowing()) {
            qrcodeInvoiceUI.f70089s.dismiss();
        }
        ie0.a.h(this, "com/tencent/mm/plugin/address/ui/QrcodeInvoiceUI$5", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
