package com.tencent.mm.plugin.location.ui.impl;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes13.dex */
public class n0 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ o0 f136179d;

    public n0(o0 o0Var) {
        this.f136179d = o0Var;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/location/ui/impl/RealTimeLocationUI$9", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        com.tencent.mm.plugin.report.service.g0.INSTANCE.c(10997, "11", 0, 0, 0);
        this.f136179d.Z.a();
        ie0.a.h(this, "com/tencent/mm/plugin/location/ui/impl/RealTimeLocationUI$9", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
