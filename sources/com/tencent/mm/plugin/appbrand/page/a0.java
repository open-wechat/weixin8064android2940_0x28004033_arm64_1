package com.tencent.mm.plugin.appbrand.page;

import android.view.View;
import java.util.ArrayList;
import wq4.oq3;

/* loaded from: classes8.dex */
public class a0 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ oq3 f81332d;

    /* renamed from: e */
    public final /* synthetic */ String f81333e;

    /* renamed from: f */
    public final /* synthetic */ AppBrandMenuHeader f81334f;

    public a0(AppBrandMenuHeader appBrandMenuHeader, oq3 oq3Var, String str) {
        this.f81334f = appBrandMenuHeader;
        this.f81332d = oq3Var;
        this.f81333e = str;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/appbrand/page/AppBrandMenuHeader$10", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        oq3 oq3Var = this.f81332d;
        String str = oq3Var.f406737h;
        String str2 = oq3Var.f406735f;
        String str3 = oq3Var.f406736g;
        wt0.o0 o0Var = AppBrandMenuHeader.G;
        this.f81334f.b(str, str2, str3);
        com.tencent.mm.plugin.appbrand.report.s0.k(this.f81333e, 2, 3, 1);
        ie0.a.h(this, "com/tencent/mm/plugin/appbrand/page/AppBrandMenuHeader$10", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
