package com.tencent.mm.plugin.location.ui.impl;

import android.view.View;
import com.tencent.mm.autogen.mmdata.rpt.FinishSelectPOIStruct;
import java.util.ArrayList;

/* loaded from: classes13.dex */
public class n1 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ w1 f136180d;

    public n1(w1 w1Var) {
        this.f136180d = w1Var;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/location/ui/impl/SelectPoiMapUI$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        w1 w1Var = this.f136180d;
        FinishSelectPOIStruct finishSelectPOIStruct = w1Var.f136268x0;
        finishSelectPOIStruct.f55270d = 2;
        finishSelectPOIStruct.f55274h = w1Var.f136265w.getShowTimes();
        finishSelectPOIStruct.f55275i = w1Var.f136265w.getClickTimes();
        finishSelectPOIStruct.k();
        w1Var.r(12, w1Var.f136257s.f136091f, false);
        w1.p(w1Var);
        w1Var.f136238d.finish();
        ie0.a.h(this, "com/tencent/mm/plugin/location/ui/impl/SelectPoiMapUI$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
