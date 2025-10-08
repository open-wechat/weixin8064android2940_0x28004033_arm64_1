package com.tencent.mm.plugin.location.ui.impl;

import android.view.View;
import com.tencent.mm.autogen.mmdata.rpt.FinishSelectPOIStruct;
import java.util.ArrayList;

/* loaded from: classes13.dex */
public class p1 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ w1 f136198d;

    public p1(w1 w1Var) {
        this.f136198d = w1Var;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/location/ui/impl/SelectPoiMapUI$6", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        w1 w1Var = this.f136198d;
        double d16 = w1Var.G;
        double d17 = w1Var.H;
        if (w1Var.G == -85.0d || w1Var.H == -1000.0d) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MMPoiMapUI", "invalid lat lng", null);
            ie0.a.h(this, "com/tencent/mm/plugin/location/ui/impl/SelectPoiMapUI$6", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
            return;
        }
        if (w1Var.f136244J) {
            w1Var.f136239e.getIController().animateTo(w1Var.G, w1Var.H);
            w1Var.f136263v.setSelected(true);
            w1Var.y(v1.COLLAPSED);
        } else {
            w1Var.f136239e.getIController().animateTo(w1Var.G, w1Var.H);
            double d18 = w1Var.G;
            w1Var.E = d18;
            double d19 = w1Var.H;
            w1Var.F = d19;
            PickPoi pickPoi = w1Var.f136248n;
            boolean booleanExtra = w1Var.k().getBooleanExtra("key_geo_coder_four_level", false);
            CustomIndoorPicker customIndoorPicker = w1Var.f136265w;
            pickPoi.b(d18, d19, booleanExtra, customIndoorPicker.f136026f2, customIndoorPicker.f136027g2, customIndoorPicker.f136028h2);
            w1Var.f136263v.setSelected(true);
            w1Var.Z = false;
            w1Var.f136257s.f136091f = 0;
            w1Var.f136249o.setSelection(0);
            FinishSelectPOIStruct finishSelectPOIStruct = w1Var.f136268x0;
            finishSelectPOIStruct.f55273g = 0L;
            finishSelectPOIStruct.f55272f = 5;
            w1Var.w(false);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/location/ui/impl/SelectPoiMapUI$6", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
