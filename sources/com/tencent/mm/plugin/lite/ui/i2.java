package com.tencent.mm.plugin.lite.ui;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes12.dex */
public final class i2 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ WxaLiteAppSheetUI f135766d;

    public i2(WxaLiteAppSheetUI wxaLiteAppSheetUI) {
        this.f135766d = wxaLiteAppSheetUI;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/lite/ui/WxaLiteAppSheetUI$onCreate$7", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        int i16 = WxaLiteAppSheetUI.f135703t;
        this.f135766d.G6();
        ie0.a.h(this, "com/tencent/mm/plugin/lite/ui/WxaLiteAppSheetUI$onCreate$7", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
