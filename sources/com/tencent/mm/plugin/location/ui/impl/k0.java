package com.tencent.mm.plugin.location.ui.impl;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes13.dex */
public class k0 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ o0 f136161d;

    public k0(o0 o0Var) {
        this.f136161d = o0Var;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/location/ui/impl/RealTimeLocationUI$6", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        o0 o0Var = this.f136161d;
        o0Var.T.setSelected(true);
        b13.a1 a1Var = o0Var.X;
        a1Var.f10970n = true;
        a1Var.a(o0Var.f136063i.f136134f);
        o0Var.X.d(false);
        com.tencent.mm.plugin.report.service.g0.INSTANCE.c(10997, "6", "", 0, 0);
        ie0.a.h(this, "com/tencent/mm/plugin/location/ui/impl/RealTimeLocationUI$6", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
