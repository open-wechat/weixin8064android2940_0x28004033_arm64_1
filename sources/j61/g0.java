package j61;

import com.tencent.mm.plugin.appbrand.jsapi.pf;
import com.tencent.mm.plugin.appbrand.page.h7;
import com.tencent.mm.plugin.appbrand.page.p5;
import com.tencent.mm.plugin.appbrand.report.quality.QualitySessionRuntime;
import com.tencent.mm.sdk.platformtools.m2;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public final class g0 extends n {
    @Override // j61.n, com.tencent.mm.plugin.appbrand.jsapi.z0
    /* renamed from: B */
    public String z(com.tencent.mm.plugin.appbrand.y env, JSONObject jSONObject) throws JSONException {
        kotlin.jvm.internal.o.g(env, "env");
        try {
            if ((env instanceof h7) && ((h7) env).m1()) {
                h21.f fVarW0 = ((h7) env).W0();
                if (kotlin.jvm.internal.o.b("manual", fVarW0 != null ? fVarW0.f258167t : null) && jSONObject != null) {
                    jSONObject.put("ignoreWebviewPreload", true);
                }
            }
            if ((env instanceof com.tencent.mm.plugin.appbrand.service.c0) && (((com.tencent.mm.plugin.appbrand.service.c0) env).l0() instanceof com.tencent.mm.plugin.appbrand.headless.n) && jSONObject != null) {
                jSONObject.put("ignoreWebviewPreload", true);
            }
        } catch (Exception unused) {
        }
        boolean zOptBoolean = jSONObject != null ? jSONObject.optBoolean("renderingCacheAccepted", false) : false;
        p5 p5VarA = pf.a(env);
        if (p5VarA != null) {
            m2.j("MicroMsg.AppBrand.JsApiPageInitReadyWC", "invoke renderingCacheAccepted[" + zOptBoolean + "] appId[" + env.getAppId() + "] url[" + p5VarA.e1() + ']', null);
            QualitySessionRuntime qualitySessionRuntimeA = com.tencent.mm.plugin.appbrand.report.quality.c.a(p5VarA.getRuntime());
            if (qualitySessionRuntimeA != null) {
                synchronized (qualitySessionRuntimeA) {
                    if (qualitySessionRuntimeA.P == null) {
                        qualitySessionRuntimeA.P = Boolean.valueOf(zOptBoolean);
                    }
                }
            }
        }
        String strZ = super.z(env, jSONObject);
        kotlin.jvm.internal.o.f(strZ, "invoke(...)");
        return strZ;
    }
}
