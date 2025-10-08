package com.tencent.mm.plugin.remittance.ui;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes10.dex */
public class z7 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ RemittanceResultOldUI f148736d;

    public z7(RemittanceResultOldUI remittanceResultOldUI) {
        this.f148736d = remittanceResultOldUI;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/remittance/ui/RemittanceResultOldUI$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        int i16 = RemittanceResultOldUI.f148274m;
        this.f148736d.N6();
        ie0.a.h(this, "com/tencent/mm/plugin/remittance/ui/RemittanceResultOldUI$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
