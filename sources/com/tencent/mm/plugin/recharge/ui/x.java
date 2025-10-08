package com.tencent.mm.plugin.recharge.ui;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes13.dex */
public class x implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ PhoneRechargeUI f146033d;

    public x(PhoneRechargeUI phoneRechargeUI) {
        this.f146033d = phoneRechargeUI;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/recharge/ui/PhoneRechargeUI$15", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        PhoneRechargeUI phoneRechargeUI = this.f146033d;
        me4.e eVar = phoneRechargeUI.E;
        if (!PhoneRechargeUI.M6(phoneRechargeUI, eVar.f304510f, eVar.f304511g, eVar.f304509e, "")) {
            PhoneRechargeUI.O6(phoneRechargeUI, PhoneRechargeUI.N6(phoneRechargeUI, phoneRechargeUI.E.f304508d), phoneRechargeUI.E.f304509e, "");
        }
        ie0.a.h(this, "com/tencent/mm/plugin/recharge/ui/PhoneRechargeUI$15", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
