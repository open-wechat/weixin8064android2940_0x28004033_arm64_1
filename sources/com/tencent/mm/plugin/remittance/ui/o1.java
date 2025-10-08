package com.tencent.mm.plugin.remittance.ui;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes10.dex */
public class o1 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ RemittanceBaseUI f148543d;

    public o1(RemittanceBaseUI remittanceBaseUI) {
        this.f148543d = remittanceBaseUI;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/remittance/ui/RemittanceBaseUI$9", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        RemittanceBaseUI remittanceBaseUI = this.f148543d;
        remittanceBaseUI.hideTenpayKB();
        int i16 = RemittanceBaseUI.C1;
        remittanceBaseUI.getClass();
        ie0.a.h(this, "com/tencent/mm/plugin/remittance/ui/RemittanceBaseUI$9", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
