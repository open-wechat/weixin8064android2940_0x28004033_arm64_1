package com.tencent.mm.plugin.appbrand.jsapi.nfc;

import com.tencent.mm.plugin.appbrand.jsapi.j0;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.Map;

/* loaded from: classes8.dex */
public abstract class v {
    public static final String a(j0 j0Var, int i16, String errMsg, Map map) {
        kotlin.jvm.internal.o.g(j0Var, "<this>");
        kotlin.jvm.internal.o.g(errMsg, "errMsg");
        Map map2 = u.f77565a;
        f51.d dVar = (f51.d) u.f77565a.get(Integer.valueOf(i16));
        if (dVar != null) {
            String strP = j0Var.p(errMsg, dVar, map);
            kotlin.jvm.internal.o.f(strP, "makeReturnJson(...)");
            return strP;
        }
        m2.e("MicroMsg.AppBrand.NFCErrnoMigrationLogic", "makeReturnJson, errCode: " + i16 + ", errInfo is null", null);
        String strR = j0Var.r(errMsg, map);
        kotlin.jvm.internal.o.f(strR, "makeReturnJson(...)");
        return strR;
    }
}
