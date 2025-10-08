package com.tencent.mm.plugin.appbrand.ad.ui;

import android.view.View;
import com.tencent.mm.plugin.appbrand.service.c0;
import com.tencent.mm.ui.nc;
import java.util.ArrayList;

/* loaded from: classes8.dex */
public class f implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ AppBrandAdUI f70627d;

    public f(AppBrandAdUI appBrandAdUI) {
        this.f70627d = appBrandAdUI;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/appbrand/ad/ui/AppBrandAdUI$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        if (this.f70627d.f70607f != null) {
            com.tencent.mm.plugin.appbrand.ad.jsapi.g gVar = new com.tencent.mm.plugin.appbrand.ad.jsapi.g();
            gVar.f70586i = "menu";
            gVar.f70587m = "back";
            gVar.x((c0) this.f70627d.f70607f.f70473p);
        }
        this.f70627d.finish();
        this.f70627d.overridePendingTransition(nc.f196247c, nc.f196248d);
        ie0.a.h(this, "com/tencent/mm/plugin/appbrand/ad/ui/AppBrandAdUI$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
