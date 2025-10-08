package com.tencent.mm.plugin.appbrand.jsapi.file;

import android.text.TextUtils;
import com.tencent.mm.plugin.appbrand.page.p5;
import java.util.Arrays;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public final class q0 implements p0 {

    /* renamed from: d */
    public final /* synthetic */ p5 f76334d;

    /* renamed from: e */
    public final /* synthetic */ JSONArray f76335e;

    /* renamed from: f */
    public final /* synthetic */ int f76336f;

    /* renamed from: g */
    public final /* synthetic */ r0 f76337g;

    public q0(p5 p5Var, JSONArray jSONArray, int i16, r0 r0Var) {
        this.f76334d = p5Var;
        this.f76335e = jSONArray;
        this.f76336f = i16;
        this.f76337g = r0Var;
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.file.p0
    public void m(String str, com.tencent.luggage.sdk.jsapi.component.n[] scripts, boolean[] results, Object[] extras, long j16, long j17) throws JSONException {
        kotlin.jvm.internal.o.g(scripts, "scripts");
        kotlin.jvm.internal.o.g(results, "results");
        kotlin.jvm.internal.o.g(extras, "extras");
        StringBuilder sb6 = new StringBuilder("invoke with appId:");
        p5 p5Var = this.f76334d;
        sb6.append(p5Var.getAppId());
        sb6.append(" paths:");
        sb6.append(this.f76335e);
        sb6.append(" key:");
        sb6.append(str);
        sb6.append(", results:");
        String string = Arrays.toString(results);
        kotlin.jvm.internal.o.f(string, "toString(...)");
        sb6.append(string);
        com.tencent.mm.sdk.platformtools.m2.j("Luggage.WXA.JsApiLoadJsFiles", sb6.toString(), null);
        r0 r0Var = this.f76337g;
        r0Var.getClass();
        String str2 = TextUtils.isEmpty(null) ? "ok" : null;
        if (str2 == null) {
            str2 = "";
        }
        String str3 = com.tencent.mm.sdk.platformtools.z.f182616a;
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("errno", 0);
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppBrandJsApi", "makeReturnJson with JSONObject, put errno, e=%s", e16);
        }
        p5Var.a(this.f76336f, r0Var.u(str2, jSONObject));
        p0 p0Var = (p0) p5Var.P0(p0.class);
        if (p0Var != null) {
            p0Var.m(str, scripts, results, extras, j16, j17);
        }
    }
}
