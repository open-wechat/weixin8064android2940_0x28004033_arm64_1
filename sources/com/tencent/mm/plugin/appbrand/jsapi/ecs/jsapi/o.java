package com.tencent.mm.plugin.appbrand.jsapi.ecs.jsapi;

import android.app.Activity;
import android.text.TextUtils;
import bv4.n0;
import com.tencent.mm.plugin.appbrand.ipc.AppBrandProcessProxyUI;
import com.tencent.mm.plugin.appbrand.service.c0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.sdk.platformtools.z;
import com.tencent.mm.sdk.platformtools.z9;
import java.util.Map;
import nx.u0;
import org.json.JSONException;
import org.json.JSONObject;
import ox.b2;
import ox.z1;

/* loaded from: classes.dex */
public final class o extends com.tencent.mm.plugin.appbrand.jsapi.f {
    public static final int CTRL_INDEX = 1436;
    public static final String NAME = "handleEcsAction";

    @Override // com.tencent.mm.plugin.appbrand.jsapi.f
    public void A(com.tencent.mm.plugin.appbrand.jsapi.l lVar, JSONObject jSONObject, int i16) throws JSONException {
        String str;
        String str2;
        c0 c0Var = (c0) lVar;
        if (c0Var == null) {
            int i17 = uk.b.f373543a;
            m2.e("MicroMsg.SurfaceApp.JsApiHandleEcsAction", "JsApiHandleEcsAction env null", null);
            return;
        }
        if (jSONObject == null) {
            m2.s("MicroMsg.EcsActionHandlerDispatcher", "dispatch data null", null);
            str = TextUtils.isEmpty(null) ? "fail:jsapi invalid request data" : null;
            str2 = str != null ? str : "";
            String str3 = z.f182616a;
            JSONObject jSONObject2 = new JSONObject();
            try {
                jSONObject2.put("errno", 101);
            } catch (Exception e16) {
                m2.e("MicroMsg.AppBrandJsApi", "makeReturnJson with JSONObject, put errno, e=%s", e16);
            }
            c0Var.a(i16, u(str2, jSONObject2));
            return;
        }
        String strOptString = jSONObject.optString("action");
        m2.j("MicroMsg.EcsActionHandlerDispatcher", "dispatch action:" + strOptString, null);
        if (x8.K0(strOptString)) {
            m2.s("MicroMsg.EcsActionHandlerDispatcher", "dispatch action nil", null);
            str = TextUtils.isEmpty(null) ? "fail:jsapi invalid request data" : null;
            str2 = str != null ? str : "";
            String str4 = z.f182616a;
            JSONObject jSONObject3 = new JSONObject();
            try {
                jSONObject3.put("errno", 101);
            } catch (Exception e17) {
                m2.e("MicroMsg.AppBrandJsApi", "makeReturnJson with JSONObject, put errno, e=%s", e17);
            }
            c0Var.a(i16, u(str2, jSONObject3));
            return;
        }
        b2 b2Var = (b2) n0.c(b2.class);
        kotlin.jvm.internal.o.d(strOptString);
        u0 u0Var = (u0) b2Var;
        u0Var.getClass();
        zx.n nVarDa = u0Var.da(1, strOptString);
        z1 z1Var = nVarDa == null ? null : new z1(nVarDa.e(), nVarDa.b());
        if (z1Var == null) {
            m2.s("MicroMsg.EcsActionHandlerDispatcher", "dispatch getActionHandlerConfig null", null);
            str = TextUtils.isEmpty(null) ? "fail:internal error" : null;
            str2 = str != null ? str : "";
            String str5 = z.f182616a;
            JSONObject jSONObject4 = new JSONObject();
            try {
                jSONObject4.put("errno", 4);
            } catch (Exception e18) {
                m2.e("MicroMsg.AppBrandJsApi", "makeReturnJson with JSONObject, put errno, e=%s", e18);
            }
            c0Var.a(i16, u(str2, jSONObject4));
            return;
        }
        StringBuilder sb6 = new StringBuilder("dispatch config.needInMMProcess:");
        boolean z16 = z1Var.f322817a;
        sb6.append(z16);
        sb6.append(" config.needUIContext:");
        boolean z17 = z1Var.f322818b;
        sb6.append(z17);
        m2.j("MicroMsg.EcsActionHandlerDispatcher", sb6.toString(), null);
        b2 b2Var2 = (b2) n0.c(b2.class);
        Activity activityP0 = c0Var.p0();
        l lVar2 = new l(c0Var);
        u0 u0Var2 = (u0) b2Var2;
        u0Var2.getClass();
        String strOptString2 = jSONObject.optString("action");
        m2.j("MicroMsg.MMEcsHandleEcsActionService", "processBeforeCrossToMM action:" + strOptString2 + " inScene:1", null);
        kotlin.jvm.internal.o.d(strOptString2);
        zx.n nVarDa2 = u0Var2.da(1, strOptString2);
        JSONObject jSONObjectD = nVarDa2 == null ? null : nVarDa2.d(1, activityP0, jSONObject, lVar2);
        if (!z16) {
            ((u0) ((b2) n0.c(b2.class))).fa(1, c0Var.p0(), jSONObject, new k(c0Var, i16, this), jSONObjectD);
            return;
        }
        if (!z17) {
            com.tencent.mm.ipcinvoker.extension.l.a(z9.f182649a, new EcsActionHandlerDispatcher$IPCHandleEcsActionRequest(jSONObject.toString(), jSONObjectD != null ? jSONObjectD.toString() : null), f.class, new j(c0Var, this, i16));
            return;
        }
        Activity activityP02 = c0Var.p0();
        EcsActionHandlerDispatcher$HandleEcsActionRequest ecsActionHandlerDispatcher$HandleEcsActionRequest = new EcsActionHandlerDispatcher$HandleEcsActionRequest(jSONObject.toString(), jSONObjectD != null ? jSONObjectD.toString() : null);
        i iVar = new i(c0Var, this, i16);
        Map map = com.tencent.mm.plugin.appbrand.ipc.d.f73986a;
        AppBrandProcessProxyUI.N6(activityP02, AppBrandProcessProxyUI.class, ecsActionHandlerDispatcher$HandleEcsActionRequest, iVar, null);
    }
}
