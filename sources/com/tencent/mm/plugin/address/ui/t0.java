package com.tencent.mm.plugin.address.ui;

import android.view.View;
import android.view.WindowManager;
import com.tencent.mm.R;
import java.util.ArrayList;

/* loaded from: classes13.dex */
public class t0 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ QrcodeInvoiceUI f70253d;

    public t0(QrcodeInvoiceUI qrcodeInvoiceUI) {
        this.f70253d = qrcodeInvoiceUI;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/address/ui/QrcodeInvoiceUI$6", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        if (view.getId() == R.id.hfr) {
            QrcodeInvoiceUI qrcodeInvoiceUI = this.f70253d;
            if (qrcodeInvoiceUI.f70089s != null) {
                qrcodeInvoiceUI.showPopupWindow(view);
                WindowManager.LayoutParams attributes = qrcodeInvoiceUI.getWindow().getAttributes();
                float f16 = attributes.screenBrightness;
                if (f16 < 0.85f) {
                    qrcodeInvoiceUI.f70092v = f16;
                    attributes.screenBrightness = 0.85f;
                    qrcodeInvoiceUI.getWindow().setAttributes(attributes);
                }
            }
        }
        ie0.a.h(this, "com/tencent/mm/plugin/address/ui/QrcodeInvoiceUI$6", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
