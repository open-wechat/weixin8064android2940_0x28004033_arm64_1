package com.tencent.mm.plugin.appbrand.jsapi.advertise;

import android.text.TextUtils;
import bv4.n0;
import com.tencent.mm.plugin.appbrand.AppBrandRuntime;
import com.tencent.mm.plugin.appbrand.jsapi.l;
import com.tencent.mm.plugin.appbrand.k6;
import com.tencent.mm.plugin.appbrand.y;
import com.tencent.mm.plugin.magicbrush.base.MBJsEventBase;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.z;
import com.tencent.youtu.sdkkitframework.common.StateEvent;
import kotlin.jvm.internal.o;
import ok0.t;
import org.json.JSONException;
import org.json.JSONObject;
import pk0.c0;
import uk0.m;
import w91.p;

/* loaded from: classes8.dex */
public final class i extends com.tencent.mm.plugin.appbrand.jsapi.f {
    private static final int CTRL_INDEX = 1327;
    private static final String NAME = "postMessageToMBBiz";

    @Override // com.tencent.mm.plugin.appbrand.jsapi.f
    public void A(l lVar, JSONObject jSONObject, int i16) throws JSONException {
        String str;
        String str2;
        String str3;
        if (lVar == null) {
            m2.e("MicroMsg.JsApiPostMessageToMBBiz", "env is null", null);
            return;
        }
        String bizName = jSONObject != null ? jSONObject.optString("bizName") : null;
        String event = jSONObject != null ? jSONObject.optString("eventName") : null;
        String strOptString = jSONObject != null ? jSONObject.optString(StateEvent.Name.MESSAGE) : null;
        m2.j("MicroMsg.MBJsApiPostMessageToWeApp", "bizName: " + bizName + ", eventName: " + event + ", message: " + strOptString, null);
        if (bizName == null || bizName.length() == 0) {
            m2.e("MicroMsg.MBJsApiPostMessageToWeApp", "has no bizName", null);
            str3 = TextUtils.isEmpty("has no bizName") ? "fail:jsapi invalid request data" : "has no bizName";
            String str4 = z.f182616a;
            JSONObject jSONObject2 = new JSONObject();
            try {
                jSONObject2.put("errno", 101);
            } catch (Exception e16) {
                m2.e("MicroMsg.AppBrandJsApi", "makeReturnJson with JSONObject, put errno, e=%s", e16);
            }
            lVar.a(i16, u(str3, jSONObject2));
            return;
        }
        if (event == null || event.length() == 0) {
            m2.e("MicroMsg.MBJsApiPostMessageToWeApp", "has no eventName", null);
            str3 = TextUtils.isEmpty("has no eventName") ? "fail:jsapi invalid request data" : "has no eventName";
            String str5 = z.f182616a;
            JSONObject jSONObject3 = new JSONObject();
            try {
                jSONObject3.put("errno", 101);
            } catch (Exception e17) {
                m2.e("MicroMsg.AppBrandJsApi", "makeReturnJson with JSONObject, put errno, e=%s", e17);
            }
            lVar.a(i16, u(str3, jSONObject3));
            return;
        }
        if (!(lVar instanceof y)) {
            m2.e("MicroMsg.JsApiPostMessageToMBBiz", "env is not a AppBrandComponentWxaShared", null);
            str = TextUtils.isEmpty(null) ? "fail:internal error" : null;
            str2 = str != null ? str : "";
            String str6 = z.f182616a;
            JSONObject jSONObject4 = new JSONObject();
            try {
                jSONObject4.put("errno", 4);
            } catch (Exception e18) {
                m2.e("MicroMsg.AppBrandJsApi", "makeReturnJson with JSONObject, put errno, e=%s", e18);
            }
            lVar.a(i16, u(str2, jSONObject4));
            return;
        }
        y yVar = (y) lVar;
        if (!(yVar.getRuntime() instanceof k6)) {
            m2.e("MicroMsg.JsApiPostMessageToMBBiz", "env.runtime is not a AppBrandRuntimeWC", null);
            str = TextUtils.isEmpty(null) ? "fail:internal error" : null;
            str2 = str != null ? str : "";
            String str7 = z.f182616a;
            JSONObject jSONObject5 = new JSONObject();
            try {
                jSONObject5.put("errno", 4);
            } catch (Exception e19) {
                m2.e("MicroMsg.AppBrandJsApi", "makeReturnJson with JSONObject, put errno, e=%s", e19);
            }
            yVar.a(i16, u(str2, jSONObject5));
            return;
        }
        AppBrandRuntime runtime = yVar.getRuntime();
        o.e(runtime, "null cannot be cast to non-null type com.tencent.mm.plugin.appbrand.AppBrandRuntimeWC");
        p pVar = ((k6) runtime).M2;
        if (pVar != null) {
            o.g(bizName, "bizName");
            o.g(event, "event");
            if (o.b(bizName, "MagicAdMiniProgram")) {
                qk0.c cVar = pVar.f389901c;
                if (cVar != null) {
                    t tVar = (t) n0.c(t.class);
                    if (strOptString == null) {
                        strOptString = "";
                    }
                    MBJsEventBase mBJsEventBase = new MBJsEventBase(event, strOptString);
                    m mVar = (m) tVar;
                    mVar.getClass();
                    c0 c0VarMa = mVar.ma(cVar, null);
                    if (c0VarMa != null) {
                        m2.j(c0VarMa.f327863y, "notifyJsEvent", null);
                        c0VarMa.d0(mBJsEventBase.f139165d, mBJsEventBase.f139166e);
                    }
                }
            } else {
                StringBuilder sb6 = new StringBuilder("unhandled event: ");
                sb6.append(bizName);
                sb6.append(", ");
                sb6.append(event);
                sb6.append(", ");
                sb6.append(strOptString != null ? Integer.valueOf(strOptString.length()) : null);
                m2.s("MagicAdMiniProgramInstaller", sb6.toString(), null);
            }
        }
        str = TextUtils.isEmpty(null) ? "ok" : null;
        str2 = str != null ? str : "";
        String str8 = z.f182616a;
        JSONObject jSONObject6 = new JSONObject();
        try {
            jSONObject6.put("errno", 0);
        } catch (Exception e26) {
            m2.e("MicroMsg.AppBrandJsApi", "makeReturnJson with JSONObject, put errno, e=%s", e26);
        }
        yVar.a(i16, u(str2, jSONObject6));
    }
}
