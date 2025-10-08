package com.tencent.mm.plugin.setting.ui.setting;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes9.dex */
public final class o1 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ ColorfulSelfQRCodeUI f151863d;

    public o1(ColorfulSelfQRCodeUI colorfulSelfQRCodeUI) {
        this.f151863d = colorfulSelfQRCodeUI;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/setting/ui/setting/ColorfulSelfQRCodeUI$init$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        ColorfulSelfQRCodeUI colorfulSelfQRCodeUI = this.f151863d;
        yp3.d.a(yp3.d.f438354a, 12, ((v) colorfulSelfQRCodeUI.component(v.class)).K3(), null, null, 12, null);
        int i16 = ColorfulSelfQRCodeUI.D;
        ((i) colorfulSelfQRCodeUI.component(v.class)).B3(true);
        ie0.a.h(this, "com/tencent/mm/plugin/setting/ui/setting/ColorfulSelfQRCodeUI$init$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
