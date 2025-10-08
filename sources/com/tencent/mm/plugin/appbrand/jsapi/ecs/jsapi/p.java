package com.tencent.mm.plugin.appbrand.jsapi.ecs.jsapi;

import android.text.TextUtils;
import bv4.n0;
import com.tencent.mm.plugin.appbrand.jsapi.z0;
import com.tencent.mm.plugin.appbrand.service.c0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.z;
import java.util.Map;
import nx.u0;
import org.json.JSONException;
import org.json.JSONObject;
import ox.b2;

/* loaded from: classes.dex */
public final class p extends z0 {
    public static final int CTRL_INDEX = 1526;
    public static final String NAME = "handleEcsActionSync";

    @Override // com.tencent.mm.plugin.appbrand.jsapi.z0
    public String z(com.tencent.mm.plugin.appbrand.jsapi.l lVar, JSONObject jSONObject) throws JSONException {
        String str;
        String str2;
        c0 c0Var = (c0) lVar;
        if (c0Var == null) {
            int i16 = uk.b.f373543a;
            m2.e("MicroMsg.SurfaceApp.JsApiHandleEcsAction", "JsApiHandleEcsAction env null", null);
            str = TextUtils.isEmpty(null) ? "fail:internal error" : null;
            str2 = str != null ? str : "";
            String str3 = z.f182616a;
            JSONObject jSONObject2 = new JSONObject();
            try {
                jSONObject2.put("errno", 4);
            } catch (Exception e16) {
                m2.e("MicroMsg.AppBrandJsApi", "makeReturnJson with JSONObject, put errno, e=%s", e16);
            }
            String strU = u(str2, jSONObject2);
            kotlin.jvm.internal.o.f(strU, "makeReturnJson(...)");
            return strU;
        }
        if (jSONObject == null) {
            m2.s("MicroMsg.EcsActionHandlerDispatcher", "dispatchSync data null", null);
            str = TextUtils.isEmpty(null) ? "fail:jsapi invalid request data" : null;
            str2 = str != null ? str : "";
            String str4 = z.f182616a;
            JSONObject jSONObject3 = new JSONObject();
            try {
                jSONObject3.put("errno", 101);
            } catch (Exception e17) {
                m2.e("MicroMsg.AppBrandJsApi", "makeReturnJson with JSONObject, put errno, e=%s", e17);
            }
            String strU2 = u(str2, jSONObject3);
            kotlin.jvm.internal.o.f(strU2, "makeReturnJson(...)");
            return strU2;
        }
        b2 b2Var = (b2) n0.c(b2.class);
        c0Var.p0();
        m mVar = new m(this);
        u0 u0Var = (u0) b2Var;
        u0Var.getClass();
        String strOptString = jSONObject.optString("action");
        m2.j("MicroMsg.MMEcsHandleEcsActionService", "handleEcsActionSync action:" + strOptString + " inScene:1", null);
        kotlin.jvm.internal.o.d(strOptString);
        Map map = (Map) u0Var.f314990e.get(1);
        if ((map == null ? null : (zx.o) map.get(strOptString)) == null) {
            m2.e("MicroMsg.MMEcsHandleEcsActionService", "handleEcsActionSync not support action: ".concat(strOptString), null);
            return mVar.a(null);
        }
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("params");
        if (jSONObjectOptJSONObject == null) {
            m2.s("MicroMsg.ActionHandlerCheckActionSync", "params not set", null);
            return mVar.a(null);
        }
        JSONObject jSONObjectA = zx.b.f447806a.a(jSONObjectOptJSONObject, 1);
        if (jSONObjectA == null) {
            return mVar.a(null);
        }
        str = TextUtils.isEmpty(null) ? "ok" : null;
        str2 = str != null ? str : "";
        String str5 = z.f182616a;
        try {
            jSONObjectA.put("errno", 0);
        } catch (Exception e18) {
            m2.e("MicroMsg.AppBrandJsApi", "makeReturnJson with JSONObject, put errno, e=%s", e18);
        }
        String strU3 = u(str2, jSONObjectA);
        kotlin.jvm.internal.o.f(strU3, "makeReturnJson(...)");
        return strU3;
    }
}
