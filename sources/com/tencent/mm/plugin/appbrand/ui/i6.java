package com.tencent.mm.plugin.appbrand.ui;

import android.content.ComponentName;
import android.content.Intent;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes8.dex */
public final class i6 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ AppBrandPreLoadingUI f84554d;

    /* renamed from: e */
    public final /* synthetic */ String f84555e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i6(AppBrandPreLoadingUI appBrandPreLoadingUI, String str) {
        super(0);
        this.f84554d = appBrandPreLoadingUI;
        this.f84555e = str;
    }

    @Override // di5.a
    public Object invoke() {
        AppBrandPreLoadingUI appBrandPreLoadingUI = this.f84554d;
        if (!appBrandPreLoadingUI.isDestroyed() && !appBrandPreLoadingUI.isFinishing()) {
            l91.j jVarB = l91.h.f296797a.b(appBrandPreLoadingUI.f84161o);
            Intent intent = jVarB != null ? jVarB.f296803b : null;
            if (intent == null) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrand.AppBrandPreLoadingUI", "attach[" + this.f84555e + "]: onProgressLoadSuccess and get a null intent", null);
            } else {
                ComponentName component = intent.getComponent();
                String className = component != null ? component.getClassName() : null;
                if (className == null) {
                    className = "null";
                }
                appBrandPreLoadingUI.f84169w = className;
                StringBuilder sb6 = new StringBuilder("onProgressLoadSuccess targetUiName:");
                sb6.append(appBrandPreLoadingUI.f84169w);
                sb6.append(", isForeground:");
                gi5.d dVar = appBrandPreLoadingUI.f84160n;
                ki5.v[] vVarArr = AppBrandPreLoadingUI.B;
                sb6.append(((Boolean) ((gi5.b) dVar).a(appBrandPreLoadingUI, vVarArr[0])).booleanValue());
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrand.AppBrandPreLoadingUI", sb6.toString(), null);
                if (((Boolean) ((gi5.b) dVar).a(appBrandPreLoadingUI, vVarArr[0])).booleanValue()) {
                    AppBrandPreLoadingUI appBrandPreLoadingUI2 = this.f84554d;
                    Object objClone = intent.clone();
                    kotlin.jvm.internal.o.e(objClone, "null cannot be cast to non-null type android.content.Intent");
                    Intent intent2 = (Intent) objClone;
                    intent2.setFlags(intent2.getFlags() & (-268435457));
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(intent2);
                    Collections.reverse(arrayList);
                    ie0.a.d(appBrandPreLoadingUI2, arrayList.toArray(), "com/tencent/mm/plugin/appbrand/ui/AppBrandPreLoadingUI$attach$4", "invoke", "()V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
                    appBrandPreLoadingUI2.startActivity((Intent) arrayList.get(0));
                    ie0.a.f(appBrandPreLoadingUI2, "com/tencent/mm/plugin/appbrand/ui/AppBrandPreLoadingUI$attach$4", "invoke", "()V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
                } else {
                    appBrandPreLoadingUI.f84162p = intent;
                }
            }
        }
        return oh5.f0.f319900a;
    }
}
