package com.tencent.mm.plugin.appbrand.widget.input;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes12.dex */
public class k3 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ t3 f86265d;

    public k3(t3 t3Var) {
        this.f86265d = t3Var;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/appbrand/widget/input/AppBrandSoftKeyboardPanel$6", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        boolean zIsSelected = view.isSelected();
        t3 t3Var = this.f86265d;
        if (zIsSelected) {
            int i16 = t3.C;
            t3Var.f86421y.showVKB();
            t3Var.A();
            view.setSelected(false);
        } else {
            int i17 = t3.C;
            t3Var.f86421y.hideVKB();
            t3.w(t3Var);
            t3Var.d(k2.c(t3Var.f86420x));
            view.setSelected(true);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/appbrand/widget/input/AppBrandSoftKeyboardPanel$6", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
