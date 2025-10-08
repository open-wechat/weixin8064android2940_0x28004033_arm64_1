package com.tencent.mm.plugin.appbrand.jsapi.liteapp;

import android.content.Context;
import com.tencent.liteapp.storage.LiteAppOpenScene;
import com.tencent.liteapp.storage.LiteAppReferrerInfo;
import com.tencent.liteapp.storage.WxaLiteAppInfo;
import com.tencent.matrix.battery.accumulate.persist.FlattProperty;
import com.tencent.mm.R;
import com.tencent.mm.plugin.appbrand.t8;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.z9;
import i40.d0;
import org.json.JSONException;
import org.json.JSONObject;
import rd5.t0;
import rd5.u0;

/* loaded from: classes8.dex */
public class o extends com.tencent.mm.plugin.appbrand.jsapi.f {
    public static final int CTRL_INDEX = -2;
    private static final String NAME = "openLiteApp";

    /* renamed from: h */
    public t8 f76732h;

    /* renamed from: g */
    public boolean f76731g = false;

    /* renamed from: i */
    public boolean f76733i = false;

    @Override // com.tencent.mm.plugin.appbrand.jsapi.f
    public void A(com.tencent.mm.plugin.appbrand.jsapi.l lVar, JSONObject jSONObject, int i16) throws JSONException {
        String string;
        t8 t8Var = (t8) lVar;
        if (jSONObject == null) {
            t8Var.a(i16, o("invalid_data"));
            return;
        }
        this.f76732h = t8Var;
        d0 d0Var = new d0();
        try {
            if (!jSONObject.has("appId")) {
                t8Var.a(i16, o("invalid_appId"));
                return;
            }
            String string2 = jSONObject.getString("appId");
            d0Var.f266620a = string2;
            boolean z16 = jSONObject.has("checkUpdate") ? jSONObject.getBoolean("checkUpdate") : true;
            boolean z17 = jSONObject.has("syncCheckUpdate") ? jSONObject.getBoolean("syncCheckUpdate") : false;
            boolean z18 = jSONObject.has("openDataChannel") ? jSONObject.getBoolean("openDataChannel") : false;
            if (jSONObject.has("query")) {
                JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("query");
                d0Var.f266622c = jSONObjectOptJSONObject != null ? jSONObjectOptJSONObject.toString() : jSONObject.optString("query", "");
            }
            if (jSONObject.has(WxaLiteAppInfo.KEY_PAGE)) {
                string = jSONObject.getString(WxaLiteAppInfo.KEY_PAGE);
                d0Var.f266621b = string;
            } else {
                string = "";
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
            if (jSONObject.has("forcePortrait")) {
                this.f76733i = jSONObject.getBoolean("forcePortrait");
            }
            if (jSONObject.has("heightPercent")) {
                d0Var.f266629j = jSONObject.getDouble("heightPercent");
            }
            String string3 = jSONObject.has("minVersion") ? jSONObject.getString("minVersion") : "";
            if (jSONObject.has("enableDragToCloseInHalfScreen")) {
                boolean z19 = jSONObject.getBoolean("enableDragToCloseInHalfScreen");
                if (d0Var.f266628i == 1) {
                    d0Var.f266630k = z19;
                }
            }
            if (jSONObject.has("enableDragToFullScreenInHalfScreen")) {
                boolean z26 = jSONObject.getBoolean("enableDragToFullScreenInHalfScreen");
                if (d0Var.f266628i == 1) {
                    d0Var.f266631l = z26;
                }
            }
            if (jSONObject.has("enterType")) {
                String string4 = jSONObject.getString("enterType");
                if (string4.equals("modal")) {
                    d0Var.f266634o = R.anim.e0;
                    d0Var.f266635p = R.anim.e1;
                } else if (string4.equals(FlattProperty.PROC_PUSH)) {
                    d0Var.f266634o = R.anim.ea;
                    d0Var.f266635p = R.anim.ed;
                }
            } else {
                d0Var.f266634o = R.anim.ea;
                d0Var.f266635p = R.anim.ed;
            }
            if (jSONObject.has("isRedirect")) {
                this.f76731g = jSONObject.getBoolean("isRedirect");
            }
            JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject("keepAlive");
            if (jSONObjectOptJSONObject2 != null) {
                d0Var.f266645z = jSONObjectOptJSONObject2.optInt("seconds", 0);
            }
            if (jSONObject.has("ignoreAlive")) {
                d0Var.A = jSONObject.optBoolean("ignoreAlive");
            }
            LiteAppReferrerInfo liteAppReferrerInfo = new LiteAppReferrerInfo();
            liteAppReferrerInfo.scene = LiteAppOpenScene.WAAPP;
            liteAppReferrerInfo.sceneId = t8Var.getAppId();
            d0Var.f266644y = liteAppReferrerInfo;
            String string5 = jSONObject.has("preInjectData") ? jSONObject.getString("preInjectData") : "";
            ql3.f fVar = ql3.f.INSTANCE;
            fVar.c(20980, new Object[0]);
            fVar.t(1293L, 89L, 1L);
            m2.j("MicroMsg.JsApiOpenLiteApp", "open liteapp:" + string2 + ", page:" + string, null);
            d0Var.f266636q = false;
            d0Var.f266637r = false;
            Object[] objArr = {null, Boolean.FALSE};
            Context f139119d = t8Var.getF139119d();
            u0 u0Var = t0.f344539d;
            e eVar = new e(this, objArr, f139119d);
            t0 t0Var = (t0) u0Var;
            t0Var.getClass();
            t0Var.z(eVar, 500L, false);
            com.tencent.mm.ipcinvoker.extension.l.a(z9.f182649a, new JsApiOpenLiteApp$OpenLiteAppData(string2, string3, string5, t8Var.getAppId(), Boolean.valueOf(z16), Boolean.valueOf(z17), Boolean.valueOf(z18)), m.class, new g(this, objArr, t8Var, i16, d0Var, f139119d));
        } catch (JSONException e16) {
            m2.n("MicroMsg.JsApiOpenLiteApp", e16, "", new Object[0]);
            t8Var.a(i16, o("fail"));
        }
    }
}
