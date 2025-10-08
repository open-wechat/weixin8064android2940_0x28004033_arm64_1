package com.tencent.mm.plugin.location.ui.impl;

import android.view.View;
import android.widget.AdapterView;
import com.tencent.mm.autogen.mmdata.rpt.FinishSelectPOIStruct;
import com.tencent.mm.plugin.location.ui.PoiPoint;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes13.dex */
public class u0 implements AdapterView.OnItemClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ w1 f136230d;

    public u0(w1 w1Var) {
        this.f136230d = w1Var;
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
        ie0.a.b("com/tencent/mm/plugin/location/ui/impl/SelectPoiMapUI$13", "android/widget/AdapterView$OnItemClickListener", "onItemClick", "(Landroid/widget/AdapterView;Landroid/view/View;IJ)V", this, array);
        w1 w1Var = this.f136230d;
        if (-1 == w1Var.f136259t.f136091f) {
            w1Var.s(true);
            w1Var.y(v1.COLLAPSED);
        }
        c0 c0Var = w1Var.f136259t;
        c0Var.f136091f = i16;
        c0Var.notifyDataSetChanged();
        if (i16 >= 0 && i16 < w1Var.f136259t.getCount()) {
            w1Var.Z = true;
            PoiPoint poiPoint = w1Var.f136274z1;
            if (poiPoint != null && b13.o.STAND == poiPoint.B) {
                poiPoint.B = b13.o.SIT;
                poiPoint.f135969q.reverse();
                poiPoint.f135970r.reverse();
                poiPoint.f135971s.reverse();
            }
            d0 item = w1Var.f136259t.getItem(i16);
            if (item.f136107d == w1Var.G && item.f136106c == w1Var.H) {
                w1Var.f136263v.setSelected(true);
            } else {
                w1Var.f136263v.setSelected(false);
            }
            w1Var.f136265w.g1(item.f136118o, item.f136119p);
            if (x8.K0(item.f136118o)) {
                w1Var.f136239e.getIController().animateTo(item.f136107d, item.f136106c, 15);
            } else {
                w1Var.f136239e.getIController().animateTo(item.f136107d, item.f136106c, 18);
            }
            if (w1Var.k().getBooleanExtra("key_geo_coder_four_level", false)) {
                o20.h hVar = new o20.h(item.f136107d, item.f136106c);
                hVar.f316078d = !x8.K0(item.f136118o) ? 1 : 0;
                hVar.f316079e = item.f136119p;
                hVar.f316081g = true;
                ((ru0.g) ((n20.e) ((o20.g) bv4.n0.c(o20.g.class))).aa()).b(hVar, new t0(this, item));
            }
            Map map = w1Var.A1;
            PoiPoint poiPoint2 = (PoiPoint) ((HashMap) map).get(item.f136107d + "" + item.f136106c);
            if (poiPoint2 == null) {
                poiPoint2 = new PoiPoint(w1Var.f136238d, w1Var.f136239e);
                poiPoint2.setPosition(i16);
                poiPoint2.setOnPointClick(w1Var.f136272y1);
                ((HashMap) map).put(item.f136107d + "" + item.f136106c, poiPoint2);
                poiPoint2.b(item.f136107d, item.f136106c, true);
            } else {
                poiPoint2.c();
            }
            w1Var.f136274z1 = poiPoint2;
            FinishSelectPOIStruct finishSelectPOIStruct = w1Var.f136268x0;
            finishSelectPOIStruct.f55273g = i16 + 1;
            finishSelectPOIStruct.f55272f = 1;
        }
        ie0.a.h(this, "com/tencent/mm/plugin/location/ui/impl/SelectPoiMapUI$13", "android/widget/AdapterView$OnItemClickListener", "onItemClick", "(Landroid/widget/AdapterView;Landroid/view/View;IJ)V");
    }
}
