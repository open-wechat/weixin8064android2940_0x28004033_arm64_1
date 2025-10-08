package com.tencent.mm.plugin.setting.ui.setting;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes9.dex */
public final class g2 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ ColorfulSelfQRCodeUI f151592d;

    public g2(ColorfulSelfQRCodeUI colorfulSelfQRCodeUI) {
        this.f151592d = colorfulSelfQRCodeUI;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/setting/ui/setting/ColorfulSelfQRCodeUI$showRevokeBanner$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        int i16 = ColorfulSelfQRCodeUI.D;
        ColorfulSelfQRCodeUI colorfulSelfQRCodeUI = this.f151592d;
        tw4.d5 d5Var = colorfulSelfQRCodeUI.C;
        if (d5Var != null) {
            d5Var.dismiss();
        }
        colorfulSelfQRCodeUI.C = null;
        ColorfulSelfQRCodeUI.L6(colorfulSelfQRCodeUI);
        ie0.a.h(this, "com/tencent/mm/plugin/setting/ui/setting/ColorfulSelfQRCodeUI$showRevokeBanner$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
