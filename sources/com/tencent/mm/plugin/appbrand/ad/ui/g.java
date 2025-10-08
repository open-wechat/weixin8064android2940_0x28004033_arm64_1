package com.tencent.mm.plugin.appbrand.ad.ui;

import android.view.View;
import com.tencent.mm.plugin.appbrand.service.c0;
import com.tencent.mm.plugin.appbrand.ui.bd;
import com.tencent.mm.plugin.appbrand.ui.t8;
import com.tencent.mm.plugin.appbrand.w0;
import com.tencent.mm.plugin.appbrand.x0;
import java.util.ArrayList;

/* loaded from: classes8.dex */
public class g implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ AppBrandAdUI f70628d;

    public g(AppBrandAdUI appBrandAdUI) {
        this.f70628d = appBrandAdUI;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/appbrand/ad/ui/AppBrandAdUI$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        if (this.f70628d.f70607f != null) {
            com.tencent.mm.plugin.appbrand.ad.jsapi.g gVar = new com.tencent.mm.plugin.appbrand.ad.jsapi.g();
            gVar.f70586i = "menu";
            gVar.f70587m = "close";
            gVar.x((c0) this.f70628d.f70607f.f70473p);
            x0.g(this.f70628d.f70607f.f70470m, w0.CLOSE);
            this.f70628d.f70607f.n();
            com.tencent.mm.plugin.appbrand.ad.jsapi.i iVar = new com.tencent.mm.plugin.appbrand.ad.jsapi.i();
            iVar.f70591i = "menu";
            iVar.x((c0) this.f70628d.f70607f.f70473p);
        }
        this.f70628d.finish();
        ((t8) ((bd) uc.f.a(bd.class))).j(this.f70628d, null);
        ie0.a.h(this, "com/tencent/mm/plugin/appbrand/ad/ui/AppBrandAdUI$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
