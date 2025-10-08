package com.tencent.mm.plugin.appbrand.page;

import com.tencent.mm.plugin.appbrand.appcache.ModulePkgInfo;
import com.tencent.mm.plugin.appbrand.appstorage.ICommLibReader;

/* loaded from: classes8.dex */
public final class n5 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ o5 f81815d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n5(o5 o5Var) {
        super(0);
        this.f81815d = o5Var;
    }

    @Override // di5.a
    public Object invoke() {
        o5 o5Var = this.f81815d;
        ICommLibReader iCommLibReader = o5Var.f81845d;
        boolean z16 = true;
        if (iCommLibReader != null) {
            String[] strArr = {"lazyCodeLoading", "lazyCodeLoading2"};
            int i16 = 0;
            while (true) {
                if (i16 >= 2) {
                    z16 = false;
                    break;
                }
                String strUc = iCommLibReader.Uc(strArr[i16]);
                if (!(strUc == null || strUc.length() == 0)) {
                    break;
                }
                i16++;
            }
        }
        if (!z16) {
            StringBuilder sb6 = new StringBuilder("useLazyCodeLoadingMode return false, lib.version=[");
            ICommLibReader iCommLibReader2 = o5Var.f81845d;
            sb6.append(iCommLibReader2 != null ? iCommLibReader2.c1() : null);
            sb6.append(']');
            com.tencent.mm.sdk.platformtools.m2.j("Luggage.WXA.FULL.AppBrandPageScriptInjectConfig", sb6.toString(), null);
            return Boolean.FALSE;
        }
        com.tencent.mm.plugin.appbrand.appcache.y3 y3Var = o5Var.f81846e;
        if (y3Var.d("common.app.js")) {
            com.tencent.mm.sdk.platformtools.m2.j("Luggage.WXA.FULL.AppBrandPageScriptInjectConfig", "useLazyCodeLoadingMode return true, by common.app.js", null);
            return Boolean.TRUE;
        }
        for (ModulePkgInfo modulePkgInfo : y3Var.a()) {
            if (modulePkgInfo.independent) {
                StringBuilder sb7 = new StringBuilder();
                sb7.append(modulePkgInfo.name);
                String name = modulePkgInfo.name;
                kotlin.jvm.internal.o.f(name, "name");
                sb7.append(wk5.i0.l(name, "/", false) ? "" : "/");
                sb7.append("common.app.js");
                String string = sb7.toString();
                if (y3Var.d(string)) {
                    com.tencent.mm.sdk.platformtools.m2.j("Luggage.WXA.FULL.AppBrandPageScriptInjectConfig", "useLazyCodeLoadingMode return true, by independent " + string, null);
                    return Boolean.TRUE;
                }
            }
        }
        com.tencent.mm.sdk.platformtools.m2.j("Luggage.WXA.FULL.AppBrandPageScriptInjectConfig", "useLazyCodeLoadingMode return false", null);
        return Boolean.FALSE;
    }
}
