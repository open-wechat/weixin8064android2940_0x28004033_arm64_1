package com.tencent.mm.plugin.appbrand.ui;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes8.dex */
public class o5 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ com.tencent.mm.plugin.appbrand.k6 f84669d;

    public o5(com.tencent.mm.plugin.appbrand.k6 k6Var) {
        this.f84669d = k6Var;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/appbrand/ui/AppBrandLoadingSplashFactory$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        com.tencent.mm.plugin.appbrand.x0.g(this.f84669d.f70470m, com.tencent.mm.plugin.appbrand.w0.CLOSE);
        this.f84669d.O();
        ie0.a.h(this, "com/tencent/mm/plugin/appbrand/ui/AppBrandLoadingSplashFactory$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
