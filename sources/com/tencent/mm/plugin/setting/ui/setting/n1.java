package com.tencent.mm.plugin.setting.ui.setting;

import android.content.Intent;
import android.view.View;
import java.util.ArrayList;

/* loaded from: classes9.dex */
public final class n1 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ ColorfulSelfQRCodeUI f151835d;

    public n1(ColorfulSelfQRCodeUI colorfulSelfQRCodeUI) {
        this.f151835d = colorfulSelfQRCodeUI;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/setting/ui/setting/ColorfulSelfQRCodeUI$init$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        ColorfulSelfQRCodeUI colorfulSelfQRCodeUI = this.f151835d;
        yp3.d.a(yp3.d.f438354a, 11, ((v) colorfulSelfQRCodeUI.component(v.class)).K3(), null, null, 12, null);
        int i16 = ColorfulSelfQRCodeUI.D;
        if (!gp.b.g(colorfulSelfQRCodeUI.getContext()) && !gp.b.x(colorfulSelfQRCodeUI.getContext()) && !gp.b.c(colorfulSelfQRCodeUI.getContext(), true)) {
            Intent intent = new Intent();
            intent.putExtra("key_is_hide_right_btn", true);
            intent.putExtra("key_scan_report_enter_scene", 4);
            intent.putExtra("key_is_hide_right_btn", true);
            intent.putExtra("BaseScanUI_only_scan_qrcode_with_zbar", true);
            oq4.l.j(colorfulSelfQRCodeUI.getContext(), "scanner", ".ui.BaseScanUI", intent, null);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/setting/ui/setting/ColorfulSelfQRCodeUI$init$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
