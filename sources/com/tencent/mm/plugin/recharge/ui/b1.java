package com.tencent.mm.plugin.recharge.ui;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public class b1 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ RechargeUI f145927d;

    public b1(RechargeUI rechargeUI) {
        this.f145927d = rechargeUI;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        g1 g1Var;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/recharge/ui/RechargeUI$5", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        RechargeUI rechargeUI = this.f145927d;
        g1 g1Var2 = rechargeUI.f145913p;
        if ((g1Var2 != null && g1Var2.getCount() > 0) || ((g1Var = rechargeUI.f145914q) != null && g1Var.getCount() > 0)) {
            rechargeUI.showDialog(1);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/recharge/ui/RechargeUI$5", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
