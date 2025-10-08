package com.tencent.mm.plugin.appbrand.jsapi.file;

import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.util.Map;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public final class a1 extends com.tencent.mm.plugin.appbrand.jsapi.z0 {
    private static final int CTRL_INDEX = 909;
    private static final String NAME = "loadWAFileSync";

    /* renamed from: g, reason: collision with root package name */
    public static final z0 f76254g = new z0(null);

    @Override // com.tencent.mm.plugin.appbrand.jsapi.z0
    public String z(com.tencent.mm.plugin.appbrand.jsapi.l lVar, JSONObject jSONObject) throws IllegalAccessException, IOException, IllegalArgumentException, InvocationTargetException {
        com.tencent.mm.plugin.appbrand.y env = (com.tencent.mm.plugin.appbrand.y) lVar;
        kotlin.jvm.internal.o.g(env, "env");
        com.tencent.mm.plugin.appbrand.jsapi.i0 i0VarA = f76254g.a(env, "Luggage.JsApiLoadWAFileSync", jSONObject);
        String str = i0VarA.f76511b;
        boolean zB = kotlin.jvm.internal.o.b(str, "ok");
        Map map = i0VarA.f76510a;
        if (zB) {
            String strX = x(env, str, map);
            kotlin.jvm.internal.o.d(strX);
            return strX;
        }
        String strR = r(str, map);
        kotlin.jvm.internal.o.d(strR);
        return strR;
    }
}
