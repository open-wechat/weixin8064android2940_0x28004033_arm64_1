package com.tencent.mm.plugin.appbrand.jsapi.profile;

import android.content.Context;
import android.text.TextUtils;
import bv4.n0;
import com.tencent.mm.plugin.appbrand.ipc.AppBrandProcessProxyUI;
import com.tencent.mm.plugin.appbrand.ipc.AppBrandProxyUIProcessTask$ProcessRequest;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes.dex */
public abstract class h extends com.tencent.mm.plugin.appbrand.jsapi.f {

    /* renamed from: g */
    public int f77915g = 3;

    /* renamed from: h */
    public String f77916h;

    @Override // com.tencent.mm.plugin.appbrand.jsapi.f
    public void A(com.tencent.mm.plugin.appbrand.jsapi.l lVar, JSONObject jSONObject, int i16) throws JSONException {
        String str;
        String str2;
        ((tk0.a0) ((tk0.r) n0.c(tk0.r.class))).aa(tk0.t.f365135o);
        if (lVar == null) {
            return;
        }
        Context f139119d = lVar.getF139119d();
        if (f139119d == null) {
            m2.s("MicroMsg.AppBrand.OpenWeComUserProfile", "invoke, context is null", null);
            str = TextUtils.isEmpty(null) ? "fail:internal error" : null;
            str2 = str != null ? str : "";
            String str3 = com.tencent.mm.sdk.platformtools.z.f182616a;
            JSONObject jSONObject2 = new JSONObject();
            try {
                jSONObject2.put("errno", 4);
            } catch (Exception e16) {
                m2.e("MicroMsg.AppBrandJsApi", "makeReturnJson with JSONObject, put errno, e=%s", e16);
            }
            lVar.a(i16, u(str2, jSONObject2));
            return;
        }
        if (jSONObject == null) {
            m2.e("MicroMsg.AppBrand.OpenWeComUserProfile", "invoke, data is null", null);
            str = TextUtils.isEmpty(null) ? "fail:jsapi invalid request data" : null;
            str2 = str != null ? str : "";
            String str4 = com.tencent.mm.sdk.platformtools.z.f182616a;
            JSONObject jSONObject3 = new JSONObject();
            try {
                jSONObject3.put("errno", 101);
            } catch (Exception e17) {
                m2.e("MicroMsg.AppBrandJsApi", "makeReturnJson with JSONObject, put errno, e=%s", e17);
            }
            lVar.a(i16, u(str2, jSONObject3));
            return;
        }
        this.f77915g = jSONObject.optInt(TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE, 3);
        this.f77916h = jSONObject.optString("bizInfo");
        m2.j("MicroMsg.AppBrand.OpenWeComUserProfile", "invoke, data: " + jSONObject, null);
        AppBrandProxyUIProcessTask$ProcessRequest appBrandProxyUIProcessTask$ProcessRequestC = C(lVar, jSONObject, i16);
        if (appBrandProxyUIProcessTask$ProcessRequestC == null) {
            return;
        }
        g gVar = new g(this, lVar, i16);
        Map map = com.tencent.mm.plugin.appbrand.ipc.d.f73986a;
        AppBrandProcessProxyUI.N6(f139119d, AppBrandProcessProxyUI.class, appBrandProxyUIProcessTask$ProcessRequestC, gVar, null);
    }

    public abstract AppBrandProxyUIProcessTask$ProcessRequest C(com.tencent.mm.plugin.appbrand.jsapi.l lVar, JSONObject jSONObject, int i16);
}
