package com.tencent.mm.plugin.account.ui;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes4.dex */
public final class q1 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ GateWayMobileUI f69770d;

    public q1(GateWayMobileUI gateWayMobileUI) {
        this.f69770d = gateWayMobileUI;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/account/ui/GateWayMobileUI$onCreate$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        l1 l1Var = GateWayMobileUI.f69032o;
        this.f69770d.M6("");
        ie0.a.h(this, "com/tencent/mm/plugin/account/ui/GateWayMobileUI$onCreate$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
