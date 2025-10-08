package com.tencent.mm.plugin.appbrand.page;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes4.dex */
public class d0 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ e0 f81468d;

    public d0(e0 e0Var) {
        this.f81468d = e0Var;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/appbrand/page/AppBrandMenuHeader$13$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        e0 e0Var = this.f81468d;
        AppBrandMenuHeader appBrandMenuHeader = e0Var.f81498f;
        wq4.a9 a9Var = e0Var.f81496d.f397232g;
        String str = a9Var.f394543f;
        String str2 = a9Var.f394544g;
        String str3 = a9Var.f394545h;
        wt0.o0 o0Var = AppBrandMenuHeader.G;
        appBrandMenuHeader.b(str, str2, str3);
        com.tencent.mm.plugin.appbrand.report.s0.k(e0Var.f81497e, 2, 7, 1);
        ie0.a.h(this, "com/tencent/mm/plugin/appbrand/page/AppBrandMenuHeader$13$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
