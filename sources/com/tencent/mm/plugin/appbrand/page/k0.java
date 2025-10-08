package com.tencent.mm.plugin.appbrand.page;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.view.View;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Map;

/* loaded from: classes6.dex */
public class k0 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ h7 f81698d;

    public k0(AppBrandMenuHeader appBrandMenuHeader, h7 h7Var) {
        this.f81698d = h7Var;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/appbrand/page/AppBrandMenuHeader$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        h7 h7Var = this.f81698d;
        f3 f3Var = h7Var.P1;
        if (f3Var != null) {
            f3Var.d();
        }
        Map map = g11.j.f235055a;
        try {
            Context f139119d = h7Var.getF139119d() != null ? h7Var.getF139119d() : com.tencent.mm.sdk.platformtools.a3.f181960a;
            Intent intentPutExtra = new Intent(f139119d, (Class<?>) g11.j.f235055a.get(com.tencent.mm.app.z.f51272c.replaceFirst(com.tencent.mm.sdk.platformtools.a3.f181961b, ""))).putExtra("appId", h7Var.getAppId());
            if (!(f139119d instanceof Activity)) {
                intentPutExtra.addFlags(268435456);
            }
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(intentPutExtra);
            Collections.reverse(arrayList2);
            ie0.a.d(f139119d, arrayList2.toArray(), "com/tencent/mm/plugin/appbrand/ad/AppBrandAdUtils", "openAdUIFromMenu", "(Lcom/tencent/mm/plugin/appbrand/page/AppBrandPageView;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            f139119d.startActivity((Intent) arrayList2.get(0));
            ie0.a.f(f139119d, "com/tencent/mm/plugin/appbrand/ad/AppBrandAdUtils", "openAdUIFromMenu", "(Lcom/tencent/mm/plugin/appbrand/page/AppBrandPageView;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.AppBrandAdUtils[AppBrandSplashAd]", e16, "openAdUIFromMenu fail", new Object[0]);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/appbrand/page/AppBrandMenuHeader$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
