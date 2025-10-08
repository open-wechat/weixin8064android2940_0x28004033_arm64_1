package com.tencent.mm.plugin.setting.ui.setting;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes6.dex */
public class u3 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ SelfQRCodeUI f152056d;

    public u3(SelfQRCodeUI selfQRCodeUI) {
        this.f152056d = selfQRCodeUI;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/setting/ui/setting/SelfQRCodeUI$18", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        SelfQRCodeUI.L6(this.f152056d);
        ie0.a.h(this, "com/tencent/mm/plugin/setting/ui/setting/SelfQRCodeUI$18", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
