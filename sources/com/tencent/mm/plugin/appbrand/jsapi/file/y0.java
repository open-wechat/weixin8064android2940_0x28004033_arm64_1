package com.tencent.mm.plugin.appbrand.jsapi.file;

import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.util.Map;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public final class y0 extends com.tencent.mm.plugin.appbrand.jsapi.f {
    private static final int CTRL_INDEX = 908;
    private static final String NAME = "loadWAFile";

    @Override // com.tencent.mm.plugin.appbrand.jsapi.f
    public void A(com.tencent.mm.plugin.appbrand.jsapi.l lVar, JSONObject jSONObject, int i16) throws IllegalAccessException, IOException, IllegalArgumentException, InvocationTargetException {
        com.tencent.mm.plugin.appbrand.y env = (com.tencent.mm.plugin.appbrand.y) lVar;
        kotlin.jvm.internal.o.g(env, "env");
        com.tencent.mm.plugin.appbrand.jsapi.i0 i0VarA = a1.f76254g.a(env, "Luggage.JsApiLoadWAFile", jSONObject);
        String str = i0VarA.f76511b;
        boolean zB = kotlin.jvm.internal.o.b(str, "ok");
        Map map = i0VarA.f76510a;
        env.a(i16, zB ? x(env, str, map) : r(str, map));
    }
}
