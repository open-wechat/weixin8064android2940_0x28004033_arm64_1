package com.tencent.mm.plugin.appbrand.jsapi;

import android.view.View;
import android.view.animation.AlphaAnimation;
import com.tencent.mm.plugin.appbrand.config.AppBrandInitConfigWC;
import java.util.ArrayList;
import java.util.Collections;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public final class n6 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.plugin.appbrand.page.h7 f77499d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ JSONObject f77500e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n6(com.tencent.mm.plugin.appbrand.page.h7 h7Var, JSONObject jSONObject, String str) {
        super(0);
        this.f77499d = h7Var;
        this.f77500e = jSONObject;
    }

    @Override // di5.a
    public Object invoke() throws JSONException {
        com.tencent.mm.plugin.appbrand.k6 k6VarT1 = this.f77499d.T1();
        if (this.f77500e.optBoolean("shouldHighlight")) {
            com.tencent.mm.plugin.appbrand.page.a9 a9Var = this.f77499d.Q1;
            String iconUrl = k6VarT1.a0().f72850f;
            kotlin.jvm.internal.o.f(iconUrl, "iconUrl");
            String brandName = k6VarT1.a0().f72849e;
            kotlin.jvm.internal.o.f(brandName, "brandName");
            String strA = com.tencent.mm.plugin.appbrand.appcache.p.a(k6VarT1.i0().f258277r.f71036d);
            kotlin.jvm.internal.o.f(strA, "getTipNameByDebugType(...)");
            AppBrandInitConfigWC appBrandInitConfigWCA0 = k6VarT1.a0();
            kotlin.jvm.internal.o.f(appBrandInitConfigWCA0, "getInitConfig(...)");
            a9Var.getClass();
            m21.b bVar = a9Var.f81352e;
            if (bVar.f302033e.getVisibility() == 0) {
                View view = bVar.f302035g;
                ArrayList arrayList = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList.add(0);
                Collections.reverse(arrayList);
                ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/appbrand/page/AppBrandSinglePageModeFooter", "doFlicker", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view.setVisibility(((Integer) arrayList.get(0)).intValue());
                ie0.a.f(view, "com/tencent/mm/plugin/appbrand/page/AppBrandSinglePageModeFooter", "doFlicker", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                AlphaAnimation alphaAnimation = new AlphaAnimation(0.0f, 0.2f);
                alphaAnimation.setRepeatCount(1);
                alphaAnimation.setDuration(300L);
                alphaAnimation.setRepeatMode(2);
                alphaAnimation.setAnimationListener(new com.tencent.mm.plugin.appbrand.page.x8(a9Var));
                bVar.f302035g.startAnimation(alphaAnimation);
            } else {
                a9Var.b(false, iconUrl, brandName, strA, appBrandInitConfigWCA0);
            }
        } else {
            com.tencent.mm.plugin.appbrand.page.a9 a9Var2 = this.f77499d.Q1;
            String iconUrl2 = k6VarT1.a0().f72850f;
            kotlin.jvm.internal.o.f(iconUrl2, "iconUrl");
            String brandName2 = k6VarT1.a0().f72849e;
            kotlin.jvm.internal.o.f(brandName2, "brandName");
            String strA2 = com.tencent.mm.plugin.appbrand.appcache.p.a(k6VarT1.i0().f258277r.f71036d);
            kotlin.jvm.internal.o.f(strA2, "getTipNameByDebugType(...)");
            AppBrandInitConfigWC appBrandInitConfigWCA02 = k6VarT1.a0();
            kotlin.jvm.internal.o.f(appBrandInitConfigWCA02, "getInitConfig(...)");
            a9Var2.c(iconUrl2, brandName2, strA2, appBrandInitConfigWCA02);
        }
        return oh5.f0.f319900a;
    }
}
