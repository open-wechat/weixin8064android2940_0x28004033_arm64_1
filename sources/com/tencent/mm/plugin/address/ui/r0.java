package com.tencent.mm.plugin.address.ui;

import android.view.WindowManager;
import android.widget.PopupWindow;

/* loaded from: classes13.dex */
public class r0 implements PopupWindow.OnDismissListener {

    /* renamed from: d */
    public final /* synthetic */ QrcodeInvoiceUI f70246d;

    public r0(QrcodeInvoiceUI qrcodeInvoiceUI) {
        this.f70246d = qrcodeInvoiceUI;
    }

    @Override // android.widget.PopupWindow.OnDismissListener
    public void onDismiss() {
        int i16 = QrcodeInvoiceUI.f70077y;
        QrcodeInvoiceUI qrcodeInvoiceUI = this.f70246d;
        WindowManager.LayoutParams attributes = qrcodeInvoiceUI.getWindow().getAttributes();
        float f16 = attributes.screenBrightness;
        float f17 = qrcodeInvoiceUI.f70092v;
        if (f16 > f17) {
            attributes.screenBrightness = f17;
            qrcodeInvoiceUI.getWindow().setAttributes(attributes);
        }
    }
}
