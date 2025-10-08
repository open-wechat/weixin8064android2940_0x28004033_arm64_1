package com.tencent.mm.plugin.appbrand.page;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes6.dex */
public class i0 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ n1 f81634d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ h7 f81635e;

    public i0(AppBrandMenuHeader appBrandMenuHeader, n1 n1Var, h7 h7Var) {
        this.f81634d = n1Var;
        this.f81635e = h7Var;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/appbrand/page/AppBrandMenuHeader$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        n1 n1Var = this.f81634d;
        n1Var.getClass();
        new h1(n1Var, this.f81635e).run();
        ie0.a.h(this, "com/tencent/mm/plugin/appbrand/page/AppBrandMenuHeader$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
