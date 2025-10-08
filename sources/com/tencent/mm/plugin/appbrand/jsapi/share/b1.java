package com.tencent.mm.plugin.appbrand.jsapi.share;

import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import com.tencent.luggage.sdk.config.AppBrandInitConfigLU;
import com.tencent.mm.R;
import com.tencent.mm.plugin.appbrand.config.AppBrandInitConfig;
import com.tencent.mm.plugin.appbrand.t8;
import java.util.HashMap;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public class b1 extends com.tencent.mm.plugin.appbrand.jsapi.f {
    private static final int CTRL_INDEX = 1453;
    private static final String NAME = "shareTextMessage";

    /* renamed from: g, reason: collision with root package name */
    public final int f78208g = je.a.a(this);

    @Override // com.tencent.mm.plugin.appbrand.jsapi.f
    public void A(com.tencent.mm.plugin.appbrand.jsapi.l lVar, JSONObject jSONObject, int i16) throws JSONException {
        String strD;
        String strC;
        String str;
        String str2;
        t8 t8Var = (t8) lVar;
        com.tencent.mm.sdk.platformtools.m2.j("Luggage.JsApiShareTextToGroup", "shareTextMessage data: " + jSONObject, null);
        if (t8Var == null) {
            com.tencent.mm.sdk.platformtools.m2.s("Luggage.JsApiShareTextToGroup", "shareTextMessage fail, env is null", null);
            return;
        }
        if (jSONObject == null) {
            com.tencent.mm.sdk.platformtools.m2.s("Luggage.JsApiShareTextToGroup", "shareTextMessage fail, data is null", null);
            str = TextUtils.isEmpty(null) ? "fail:jsapi invalid request data" : null;
            str2 = str != null ? str : "";
            String str3 = com.tencent.mm.sdk.platformtools.z.f182616a;
            JSONObject jSONObject2 = new JSONObject();
            try {
                jSONObject2.put("errno", 101);
            } catch (Exception e16) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppBrandJsApi", "makeReturnJson with JSONObject, put errno, e=%s", e16);
            }
            t8Var.a(i16, u(str2, jSONObject2));
            return;
        }
        Context f139119d = t8Var.getF139119d();
        if (f139119d == null) {
            com.tencent.mm.sdk.platformtools.m2.s("Luggage.JsApiShareTextToGroup", "shareTextMessage fail, context is null", null);
            str = TextUtils.isEmpty(null) ? "fail:internal error" : null;
            str2 = str != null ? str : "";
            String str4 = com.tencent.mm.sdk.platformtools.z.f182616a;
            JSONObject jSONObject3 = new JSONObject();
            try {
                jSONObject3.put("errno", 4);
            } catch (Exception e17) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppBrandJsApi", "makeReturnJson with JSONObject, put errno, e=%s", e17);
            }
            t8Var.a(i16, u(str2, jSONObject3));
            return;
        }
        boolean zOptBoolean = jSONObject.optBoolean("useForChatTool", false);
        String strOptString = jSONObject.optString("content", "");
        boolean zOptBoolean2 = jSONObject.optBoolean("needShowEntrance", true);
        String strOptString2 = jSONObject.optString("entrancePath", "");
        if (zOptBoolean) {
            wg0.a aVarI1 = t8Var.getRuntime().i1(g21.c.class);
            kotlin.jvm.internal.o.d(aVarI1);
            strD = ((v41.g) ((g21.c) aVarI1)).d();
        } else {
            strD = "";
        }
        if (zOptBoolean) {
            wg0.a aVarI12 = t8Var.getRuntime().i1(g21.c.class);
            kotlin.jvm.internal.o.d(aVarI12);
            strC = ((v41.g) ((g21.c) aVarI12)).c();
        } else {
            strC = "";
        }
        Intent intent = new Intent();
        intent.putExtra("scene_from", 22);
        intent.putExtra("Select_Conv_User", strD);
        intent.putExtra("kWeAppSourceUsername", strC);
        intent.putExtra("select_is_ret", true);
        intent.putExtra("KSendWording", f139119d.getString(R.string.a4x));
        intent.putExtra("custom_send_text", strOptString);
        HashMap map = new HashMap();
        if (zOptBoolean2) {
            un4.v vVar = new un4.v();
            vVar.r(t8Var.getAppId());
            vVar.s(strOptString2);
            vVar.x(1);
            vVar.u(je.b.a(t8Var).f72850f);
            vVar.w(je.b.a(t8Var).f72849e);
            vVar.y(je.b.a(t8Var).f72851g);
            map.put("wxaInfo", vVar.toXml());
        }
        map.put("useForChatTool", Boolean.valueOf(zOptBoolean));
        map.put("needShowEntrance", Boolean.valueOf(zOptBoolean2));
        if (t8Var.getRuntime().a0() instanceof AppBrandInitConfigLU) {
            AppBrandInitConfig appBrandInitConfigA0 = t8Var.getRuntime().a0();
            kotlin.jvm.internal.o.e(appBrandInitConfigA0, "null cannot be cast to non-null type com.tencent.luggage.sdk.config.AppBrandInitConfigLU");
            map.put("srcUsername", ((AppBrandInitConfigLU) appBrandInitConfigA0).f28810x);
        }
        intent.putExtra("appbrand_params", map);
        intent.putExtra("Retr_Msg_Type", 4);
        ue.h.a(f139119d).f(new a1(this, f139119d, t8Var, i16));
        oq4.l.v(f139119d, ".ui.transmit.SelectConversationDirectSelectUI", intent, this.f78208g);
        String str5 = TextUtils.isEmpty(null) ? "ok" : null;
        String str6 = str5 == null ? "" : str5;
        String str7 = com.tencent.mm.sdk.platformtools.z.f182616a;
        JSONObject jSONObject4 = new JSONObject();
        try {
            jSONObject4.put("errno", 0);
        } catch (Exception e18) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppBrandJsApi", "makeReturnJson with JSONObject, put errno, e=%s", e18);
        }
        t8Var.a(i16, u(str6, jSONObject4));
    }
}
