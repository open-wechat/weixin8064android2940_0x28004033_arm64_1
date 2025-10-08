package com.tencent.mm.plugin.appbrand.ui;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes8.dex */
public class c implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ g f84384d;

    public c(g gVar) {
        this.f84384d = gVar;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/appbrand/ui/AppBrandAdLoadingSplash$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        g11.l0 l0Var = this.f84384d.f84498g;
        if (l0Var != null) {
            g11.b0 b0Var = (g11.b0) l0Var;
            b0Var.getClass();
            com.tencent.mm.plugin.appbrand.ad.jsapi.g gVar = new com.tencent.mm.plugin.appbrand.ad.jsapi.g();
            gVar.f70586i = "launch";
            gVar.f70587m = "close";
            gVar.x(b0Var.g());
            b0Var.c(true, "launch", 10, null);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/appbrand/ui/AppBrandAdLoadingSplash$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
