package com.tencent.mm.plugin.game.luggage.jsapi;

import android.content.Context;
import android.os.Bundle;
import com.tencent.liteapp.storage.LiteAppOpenScene;
import com.tencent.liteapp.storage.LiteAppReferrerInfo;
import com.tencent.liteapp.storage.WxaLiteAppInfo;
import com.tencent.matrix.battery.accumulate.persist.FlattProperty;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.z9;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public class z2 extends com.tencent.mm.plugin.webview.luggage.jsapi.s5 {
    @Override // zc.c
    public String b() {
        return "openLiteApp";
    }

    @Override // com.tencent.mm.plugin.webview.luggage.jsapi.r5
    public int c() {
        return 0;
    }

    @Override // com.tencent.mm.plugin.webview.luggage.jsapi.r5
    public void d(Context context, String str, com.tencent.mm.plugin.webview.luggage.jsapi.q5 q5Var) {
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v1 */
    /* JADX WARN: Type inference failed for: r10v2, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r10v4 */
    @Override // com.tencent.mm.plugin.webview.luggage.jsapi.r5
    public void e(zc.b bVar) throws JSONException {
        String str;
        String str2;
        com.tencent.mm.sdk.platformtools.m2.j("JsApiOpenLiteApp", "invokeInOwn", null);
        JSONObject jSONObject = bVar.f443392b.f380908c;
        if (jSONObject == null) {
            com.tencent.mm.sdk.platformtools.m2.e("JsApiOpenLiteApp", "data is null", null);
            bVar.c("invalid_data", null);
            return;
        }
        i40.d0 d0Var = new i40.d0();
        try {
            if (!jSONObject.has("appId")) {
                bVar.c("invalid_appid", null);
                return;
            }
            String string = jSONObject.getString("appId");
            d0Var.f266620a = string;
            if (jSONObject.has(WxaLiteAppInfo.KEY_PAGE)) {
                String string2 = jSONObject.getString(WxaLiteAppInfo.KEY_PAGE);
                d0Var.f266621b = jSONObject.getString(WxaLiteAppInfo.KEY_PAGE);
                str = string2;
            } else {
                str = "";
            }
            ?? r102 = jSONObject.has("checkUpdate") ? jSONObject.getBoolean("checkUpdate") : 1;
            boolean z16 = jSONObject.has("syncCheckUpdate") ? jSONObject.getBoolean("syncCheckUpdate") : false;
            if (jSONObject.has("query")) {
                String string3 = jSONObject.getJSONObject("query").toString();
                d0Var.f266622c = jSONObject.getJSONObject("query").toString();
                str2 = string3;
            } else {
                str2 = "";
            }
            if (jSONObject.has("isTransparent") && jSONObject.getBoolean("isTransparent")) {
                d0Var.f266623d = Boolean.TRUE;
            }
            if (jSONObject.has("isForbidRightGesture") && jSONObject.getBoolean("isForbidRightGesture")) {
                d0Var.f266624e = true;
            }
            if (jSONObject.has("isHalfScreen") && jSONObject.getBoolean("isHalfScreen")) {
                d0Var.f266628i = 1;
            }
            if (jSONObject.has("heightPercent")) {
                d0Var.f266629j = jSONObject.getDouble("heightPercent");
            }
            String string4 = jSONObject.has("minVersion") ? jSONObject.getString("minVersion") : "";
            if (jSONObject.has("enterType")) {
                String string5 = jSONObject.getString("enterType");
                if (string5.equals("modal")) {
                    d0Var.f266634o = R.anim.e0;
                    d0Var.f266635p = R.anim.e1;
                } else if (string5.equals(FlattProperty.PROC_PUSH)) {
                    d0Var.f266634o = R.anim.ea;
                    d0Var.f266635p = R.anim.ed;
                }
            } else {
                d0Var.f266634o = R.anim.ea;
                d0Var.f266635p = R.anim.ed;
            }
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("keepAlive");
            if (jSONObjectOptJSONObject != null) {
                d0Var.f266645z = jSONObjectOptJSONObject.optInt("seconds", 0);
            }
            if (jSONObject.has("ignoreAlive")) {
                d0Var.A = jSONObject.optBoolean("ignoreAlive");
            }
            String string6 = jSONObject.has("preInjectData") ? jSONObject.getString("preInjectData") : "";
            com.tencent.mm.plugin.report.service.g0 g0Var = com.tencent.mm.plugin.report.service.g0.INSTANCE;
            g0Var.kvStat(20980, string + "," + str + "," + str2 + "," + ((int) r102));
            g0Var.B(1293L, 89L, 1L);
            StringBuilder sb6 = new StringBuilder("open liteapp:");
            sb6.append(string);
            sb6.append(",page:");
            sb6.append(str);
            com.tencent.mm.sdk.platformtools.m2.j("JsApiOpenLiteApp", sb6.toString(), null);
            d0Var.f266636q = false;
            d0Var.f266637r = false;
            d0Var.f266642w = null;
            LiteAppReferrerInfo liteAppReferrerInfo = new LiteAppReferrerInfo();
            liteAppReferrerInfo.scene = LiteAppOpenScene.GAME;
            d0Var.f266644y = liteAppReferrerInfo;
            Bundle bundle = new Bundle();
            bundle.putInt("openScene", liteAppReferrerInfo.scene.getValue());
            if (jSONObject.has("webviewId")) {
                bundle.putInt("webviewId", jSONObject.optInt("webviewId"));
            } else {
                com.tencent.mm.sdk.platformtools.m2.j("JsApiOpenLiteApp", "webviewId not found", null);
            }
            d0Var.f266626g = bundle;
            com.tencent.mm.ipcinvoker.extension.l.a(z9.f182649a, new JsApiOpenLiteApp$OpenLiteAppData(string, string4, string6, Boolean.valueOf((boolean) r102), Boolean.valueOf(z16)), x2.class, new u2(this, bVar, d0Var));
        } catch (JSONException e16) {
            com.tencent.mm.sdk.platformtools.m2.n("JsApiOpenLiteApp", e16, "", new Object[0]);
            bVar.c("fail", null);
        }
    }
}
