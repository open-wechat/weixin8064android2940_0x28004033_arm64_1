package com.tencent.mm.plugin.appbrand.jsapi.file;

import com.tencent.mm.plugin.appbrand.AppBrandRuntime;
import com.tencent.mm.plugin.appbrand.page.p5;
import java.io.IOException;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public final class r0 extends com.tencent.mm.plugin.appbrand.jsapi.f {
    public static final int CTRL_INDEX = -2;
    public static final String NAME = "loadJsFiles";

    /* renamed from: g, reason: collision with root package name */
    public static final o0 f76338g = new o0(null);

    @Override // com.tencent.mm.plugin.appbrand.jsapi.f
    public void A(com.tencent.mm.plugin.appbrand.jsapi.l lVar, JSONObject jSONObject, int i16) throws IOException {
        p5 p5Var = (p5) lVar;
        if (p5Var == null || jSONObject == null) {
            return;
        }
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("paths");
        String strOptString = jSONObject.optString("key");
        o0 o0Var = f76338g;
        AppBrandRuntime runtime = p5Var.getRuntime();
        kotlin.jvm.internal.o.f(runtime, "getRuntime(...)");
        o0Var.a(runtime, jSONArrayOptJSONArray, p5Var.getF139120e(), p5Var.d0(), strOptString, new q0(p5Var, jSONArrayOptJSONArray, i16, this));
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.f
    public boolean z() {
        return true;
    }
}
