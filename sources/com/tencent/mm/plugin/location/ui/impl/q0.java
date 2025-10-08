package com.tencent.mm.plugin.location.ui.impl;

import android.view.View;
import android.widget.AdapterView;
import com.tencent.mm.R;
import com.tencent.mm.autogen.mmdata.rpt.FinishSelectPOIStruct;
import com.tencent.mm.plugin.location_soso.api.SoSoMapView;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.ArrayList;

/* loaded from: classes13.dex */
public class q0 implements AdapterView.OnItemClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ w1 f136212d;

    public q0(w1 w1Var) {
        this.f136212d = w1Var;
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public void onItemClick(AdapterView adapterView, View view, int i16, long j16) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(adapterView);
        arrayList.add(view);
        arrayList.add(Integer.valueOf(i16));
        arrayList.add(Long.valueOf(j16));
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/location/ui/impl/SelectPoiMapUI$10", "android/widget/AdapterView$OnItemClickListener", "onItemClick", "(Landroid/widget/AdapterView;Landroid/view/View;IJ)V", this, array);
        if (i16 >= 0) {
            w1 w1Var = this.f136212d;
            if (i16 < w1Var.f136257s.getCount()) {
                d0 item = w1Var.f136257s.getItem(i16);
                if (item.f136116m == 0) {
                    w1Var.f136263v.setSelected(false);
                } else {
                    w1Var.f136263v.setSelected(true);
                }
                w1Var.E = item.f136107d;
                w1Var.F = item.f136106c;
                w1Var.f136265w.g1(item.f136118o, item.f136119p);
                if (x8.K0(item.f136118o)) {
                    w1Var.f136239e.getIController().animateTo(item.f136107d, item.f136106c, 15);
                } else {
                    w1Var.f136239e.getIController().animateTo(item.f136107d, item.f136106c, 18);
                }
                if (w1Var.k().getBooleanExtra("key_geo_coder_four_level", false)) {
                    o20.h hVar = new o20.h(w1Var.E, w1Var.F);
                    hVar.f316078d = !x8.K0(item.f136118o) ? 1 : 0;
                    hVar.f316079e = item.f136119p;
                    hVar.f316081g = true;
                    ((ru0.g) ((n20.e) ((o20.g) bv4.n0.c(o20.g.class))).aa()).b(hVar, new p0(this, item));
                }
                c0 c0Var = w1Var.f136257s;
                c0Var.f136091f = i16;
                c0Var.notifyDataSetChanged();
                w1Var.Z = false;
                ((SoSoMapView) w1Var.f136239e).announceForAccessibility(w1Var.f136238d.getString(R.string.ggv));
                FinishSelectPOIStruct finishSelectPOIStruct = w1Var.f136268x0;
                finishSelectPOIStruct.f55273g = i16 + 1;
                finishSelectPOIStruct.f55272f = 4;
                ie0.a.h(this, "com/tencent/mm/plugin/location/ui/impl/SelectPoiMapUI$10", "android/widget/AdapterView$OnItemClickListener", "onItemClick", "(Landroid/widget/AdapterView;Landroid/view/View;IJ)V");
                return;
            }
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MMPoiMapUI", "wrong position", null);
        ie0.a.h(this, "com/tencent/mm/plugin/location/ui/impl/SelectPoiMapUI$10", "android/widget/AdapterView$OnItemClickListener", "onItemClick", "(Landroid/widget/AdapterView;Landroid/view/View;IJ)V");
    }
}
