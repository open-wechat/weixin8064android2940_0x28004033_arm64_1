package com.tencent.mm.plugin.appbrand.ad.ui;

import android.view.View;
import com.tencent.mm.plugin.appbrand.k6;
import com.tencent.mm.plugin.appbrand.page.h7;
import com.tencent.mm.plugin.appbrand.page.p5;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes6.dex */
public class h implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ AppBrandAdUI f70629d;

    public h(AppBrandAdUI appBrandAdUI) {
        this.f70629d = appBrandAdUI;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        p5 pageView;
        List listT0;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/appbrand/ad/ui/AppBrandAdUI$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        AppBrandAdUI appBrandAdUI = this.f70629d;
        k6 k6Var = appBrandAdUI.f70607f;
        if (k6Var != null && k6Var.d0() != null && appBrandAdUI.f70607f.d0().getPageView() != null && (listT0 = (pageView = appBrandAdUI.f70607f.d0().getPageView()).T0()) != null && !listT0.isEmpty() && (pageView instanceof h7)) {
            appBrandAdUI.f70609h = new e(appBrandAdUI, pageView, listT0);
            e eVar = appBrandAdUI.f70609h;
            eVar.getClass();
            try {
                eVar.f70624b.u();
            } catch (Exception e16) {
                m2.e("MicroMsg.AppBrandAdActionSheet", "show exception = %s", e16);
            }
        }
        ie0.a.h(this, "com/tencent/mm/plugin/appbrand/ad/ui/AppBrandAdUI$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
