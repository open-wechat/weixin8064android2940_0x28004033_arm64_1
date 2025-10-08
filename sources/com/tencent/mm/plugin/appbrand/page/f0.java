package com.tencent.mm.plugin.appbrand.page;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes4.dex */
public class f0 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ g0 f81514d;

    public f0(g0 g0Var) {
        this.f81514d = g0Var;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/appbrand/page/AppBrandMenuHeader$14$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        g0 g0Var = this.f81514d;
        g0Var.f81540e.invoke();
        com.tencent.mm.plugin.appbrand.report.s0.k(g0Var.f81541f, 2, 4, 1);
        ie0.a.h(this, "com/tencent/mm/plugin/appbrand/page/AppBrandMenuHeader$14$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
