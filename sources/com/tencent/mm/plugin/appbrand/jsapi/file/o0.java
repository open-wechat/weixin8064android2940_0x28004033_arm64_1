package com.tencent.mm.plugin.appbrand.jsapi.file;

import com.tencent.mm.plugin.appbrand.AppBrandRuntime;
import com.tencent.mm.plugin.appbrand.appcache.x3;
import com.tencent.mm.plugin.appbrand.appcache.y3;
import com.tencent.mm.sdk.platformtools.x8;
import java.io.IOException;
import java.io.InputStream;
import org.json.JSONArray;

/* loaded from: classes8.dex */
public final class o0 {
    public o0(kotlin.jvm.internal.i iVar) {
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v3 */
    /* JADX WARN: Type inference failed for: r1v4, types: [java.lang.Object[], java.net.URL] */
    /* JADX WARN: Type inference failed for: r1v5 */
    public final void a(AppBrandRuntime runtime, JSONArray jSONArray, com.tencent.mm.plugin.appbrand.jsruntime.t tVar, y3 y3Var, String str, p0 p0Var) throws IOException {
        String str2;
        ?? r16;
        int i16;
        int i17;
        boolean[] zArr;
        Object[] objArr;
        int i18;
        boolean[] zArr2;
        JSONArray jSONArray2 = jSONArray;
        kotlin.jvm.internal.o.g(runtime, "runtime");
        if (jSONArray2 == null || jSONArray.length() <= 0) {
            if (p0Var != null) {
                boolean z16 = x8.f182599a;
                p0Var.m(str, new com.tencent.luggage.sdk.jsapi.component.n[0], new boolean[0], new Object[0], System.currentTimeMillis(), System.currentTimeMillis());
                return;
            }
            return;
        }
        if (tVar == null || y3Var == null) {
            return;
        }
        String str3 = runtime.f70470m;
        boolean z17 = x8.f182599a;
        long jCurrentTimeMillis = System.currentTimeMillis();
        com.tencent.luggage.sdk.jsapi.component.n[] nVarArr = new com.tencent.luggage.sdk.jsapi.component.n[jSONArray.length()];
        int length = jSONArray.length();
        boolean[] zArr3 = new boolean[length];
        for (int i19 = 0; i19 < length; i19++) {
            zArr3[i19] = false;
        }
        Object[] objArr2 = new Object[jSONArray.length()];
        int length2 = jSONArray.length();
        int i26 = 0;
        while (i26 < length2) {
            n0 n0Var = null;
            String strOptString = jSONArray2.optString(i26, null);
            if (strOptString == null) {
                i18 = i26;
                i17 = length2;
                zArr2 = zArr3;
                objArr = objArr2;
            } else {
                if (i26 == jSONArray.length() - 1) {
                    str2 = strOptString;
                    r16 = 0;
                    i16 = i26;
                    i17 = length2;
                    zArr = zArr3;
                    objArr = objArr2;
                    n0Var = new n0(p0Var, str, nVarArr, zArr3, objArr2, jCurrentTimeMillis);
                } else {
                    str2 = strOptString;
                    r16 = 0;
                    i16 = i26;
                    i17 = length2;
                    zArr = zArr3;
                    objArr = objArr2;
                }
                x3 x3VarOpenReadPartialInfo = y3Var.openReadPartialInfo(str2);
                if (x3VarOpenReadPartialInfo == null) {
                    com.tencent.mm.sdk.platformtools.m2.e("Luggage.WXA.JsApiLoadJsFiles", "loadJsFiles appId[" + str3 + "] path[" + str2 + "] EMPTY", r16);
                    if (n0Var != null) {
                        n0Var.onReceiveValue("404");
                    }
                    i18 = i16;
                    nVarArr[i18] = r16;
                    zArr2 = zArr;
                    zArr2[i18] = false;
                    objArr[i18] = r16;
                } else {
                    i18 = i16;
                    zArr2 = zArr;
                    com.tencent.luggage.sdk.jsapi.component.n nVar = new com.tencent.luggage.sdk.jsapi.component.n();
                    nVar.f71636a = x3VarOpenReadPartialInfo.f71636a;
                    nVar.f71637b = x3VarOpenReadPartialInfo.f71637b;
                    nVar.f71638c = x3VarOpenReadPartialInfo.f71638c;
                    nVar.f71639d = x3VarOpenReadPartialInfo.f71639d;
                    nVar.f71640e = x3VarOpenReadPartialInfo.f71640e;
                    nVar.f71641f = x3VarOpenReadPartialInfo.f71641f;
                    nVar.f71642g = x3VarOpenReadPartialInfo.f71642g;
                    nVar.f71643h = x3VarOpenReadPartialInfo.f71643h;
                    nVar.f28884k = x3VarOpenReadPartialInfo.f71643h;
                    nVar.f28882i = str2;
                    nVarArr[i18] = nVar;
                    InputStream inputStreamI = y3Var.i(str2);
                    kotlin.jvm.internal.o.d(inputStreamI);
                    String strD = wm5.d.d(inputStreamI, wk5.c.f393260a);
                    if (strD == null) {
                        strD = "";
                    }
                    nVar.f28883j = strD;
                    nVar.f28884k = strD.length();
                    com.tencent.mm.plugin.appbrand.utils.d3.b(tVar, r16, strD, new m0(zArr2, i18, n0Var));
                }
            }
            i26 = i18 + 1;
            jSONArray2 = jSONArray;
            zArr3 = zArr2;
            length2 = i17;
            objArr2 = objArr;
        }
    }
}
