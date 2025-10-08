package com.tencent.mm.plugin.location.ui.impl;

import android.view.View;
import com.tencent.mm.repairer.config.global.RepairerConfigLocationPoiDrawer;
import java.util.ArrayList;

/* loaded from: classes13.dex */
public class o1 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ w1 f136194d;

    public o1(w1 w1Var) {
        this.f136194d = w1Var;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/location/ui/impl/SelectPoiMapUI$5", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        w1 w1Var = this.f136194d;
        w1Var.getClass();
        RepairerConfigLocationPoiDrawer repairerConfigLocationPoiDrawer = new RepairerConfigLocationPoiDrawer();
        boolean z16 = true;
        if (qy1.d.g().c(repairerConfigLocationPoiDrawer) != 1 && v55.c1.f378898a.g(repairerConfigLocationPoiDrawer) != 1) {
            z16 = false;
        }
        if (w1Var.f136244J) {
            c0 c0Var = w1Var.f136259t;
            int i16 = c0Var.f136091f;
            if (i16 >= 0 && i16 < c0Var.getCount()) {
                d0 item = w1Var.f136259t.getItem(i16);
                if (z16) {
                    w1Var.v(item);
                } else {
                    w1Var.A(item, null, false);
                }
            }
        } else {
            c0 c0Var2 = w1Var.f136257s;
            int i17 = c0Var2.f136091f;
            if (i17 >= 0 && i17 < c0Var2.getCount()) {
                d0 item2 = w1Var.f136257s.getItem(i17);
                if (i17 == 0 || !z16) {
                    w1Var.A(item2, null, false);
                } else {
                    w1Var.v(item2);
                }
            }
        }
        ie0.a.h(this, "com/tencent/mm/plugin/location/ui/impl/SelectPoiMapUI$5", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
