package com.tencent.mm.plugin.appbrand.widget.input;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes12.dex */
public class l2 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ n2 f86273d;

    public l2(n2 n2Var) {
        this.f86273d = n2Var;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        m2 m2Var;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/appbrand/widget/input/AppBrandNumberKeyboardPanel$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        n2 n2Var = this.f86273d;
        if (!n2Var.f86291e && (m2Var = n2Var.f86292f) != null) {
            n2Var.f86291e = true;
            m2Var.onDone();
            n2Var.f86291e = false;
        }
        n2Var.setVisibility(8);
        ie0.a.h(this, "com/tencent/mm/plugin/appbrand/widget/input/AppBrandNumberKeyboardPanel$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
