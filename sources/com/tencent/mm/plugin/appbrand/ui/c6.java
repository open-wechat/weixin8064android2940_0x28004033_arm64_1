package com.tencent.mm.plugin.appbrand.ui;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes8.dex */
public class c6 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ e6 f84391d;

    public c6(e6 e6Var) {
        this.f84391d = e6Var;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/appbrand/ui/AppBrandPluginLoadingSplash$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        e6 e6Var = this.f84391d;
        com.tencent.mm.plugin.appbrand.k6 k6Var = e6Var.f84451x;
        if (k6Var != null) {
            com.tencent.mm.plugin.appbrand.x0.g(k6Var.f70470m, com.tencent.mm.plugin.appbrand.w0.CLOSE);
            this.f84391d.f84451x.O();
        } else {
            di5.a aVar = e6Var.f84453z;
            if (aVar != null) {
                aVar.invoke();
            }
        }
        ie0.a.h(this, "com/tencent/mm/plugin/appbrand/ui/AppBrandPluginLoadingSplash$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
