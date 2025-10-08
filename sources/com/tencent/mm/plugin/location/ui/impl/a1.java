package com.tencent.mm.plugin.location.ui.impl;

import android.view.View;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes13.dex */
public class a1 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ w1 f136078d;

    public a1(w1 w1Var) {
        this.f136078d = w1Var;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/location/ui/impl/SelectPoiMapUI$19", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        w1 w1Var = this.f136078d;
        if (!w1Var.f136244J) {
            w1Var.f136244J = true;
            w1Var.f136247m.setVisibility(8);
            w1Var.K1 = false;
            if (w1Var.S) {
                w1Var.C();
            }
            w1Var.y(v1.OPENED);
            w1Var.D();
            w1Var.f136262u1.setText("");
            w1Var.f136264v1.setVisibility(8);
            w1Var.f136250p.b();
            w1Var.f136250p.removeFooterView(w1Var.f136253q);
            w1Var.f136259t.c();
            w1Var.f136259t.notifyDataSetChanged();
            w1Var.f136250p.setVisibility(0);
            w1Var.f136249o.setVisibility(8);
            View view2 = w1Var.f136261u;
            ArrayList arrayList2 = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList2.add(8);
            Collections.reverse(arrayList2);
            ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/location/ui/impl/SelectPoiMapUI", "enterSearchMode", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(view2, "com/tencent/mm/plugin/location/ui/impl/SelectPoiMapUI", "enterSearchMode", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            w1Var.B.setVisibility(8);
            w1Var.f136245i.setVisibility(8);
            w1Var.s(false);
            w1Var.G1 = w1Var.f136263v.isSelected();
            w1Var.f136263v.setSelected(false);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/location/ui/impl/SelectPoiMapUI$19", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
