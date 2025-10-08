package com.tencent.mm.plugin.appbrand.jsapi.advertise;

import android.content.Intent;
import bv4.n0;
import com.tencent.liteapp.storage.WxaLiteAppInfo;
import com.tencent.mm.plugin.appbrand.jsapi.l;
import com.tencent.mm.plugin.report.service.g0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.HashMap;
import org.json.JSONException;
import org.json.JSONObject;
import tk0.a0;
import tk0.r;
import tk0.t;

/* loaded from: classes.dex */
public abstract class e extends com.tencent.mm.plugin.appbrand.jsapi.f {
    public static final int CTRL_INDEX = 476;
    public static final String NAME = "openADCanvas";

    /* renamed from: g */
    public String f74313g = "";

    /* renamed from: h */
    public JsApiOpenAdCanvas$JsApiOpenAdCanvasTask f74314h = null;

    @Override // com.tencent.mm.plugin.appbrand.jsapi.f
    public void A(l lVar, JSONObject jSONObject, int i16) throws JSONException {
        String string;
        ((a0) ((r) n0.c(r.class))).aa(t.f365131h);
        if (jSONObject == null) {
            lVar.a(i16, o("fail:invalid data"));
            return;
        }
        try {
            string = jSONObject.getString("canvasId");
            this.f74313g = string;
        } catch (JSONException e16) {
            e = e16;
        }
        try {
            if (!x8.K0(string) && !"0".equals(this.f74313g)) {
                int i17 = jSONObject.getInt("preLoad");
                int i18 = jSONObject.getInt("noStore");
                int iOptInt = jSONObject.optInt("openFirstSightVoice", 0);
                String string2 = jSONObject.getString(WxaLiteAppInfo.KEY_EXTRA_DATA);
                String string3 = jSONObject.getString("adInfoXml");
                String strOptString = jSONObject.optString("canvasDynamicInfo");
                if (i17 == 0) {
                    g0.INSTANCE.y(1676, 19);
                } else {
                    g0.INSTANCE.y(1676, 20);
                }
                m2.j("MicroMsg.JsApiOpenAdCanvas", "doOpenCanvas canvasid %s, preLoad %d, noStore %d, adInfoXml %s, canvasDynamicInfo %s", this.f74313g, Integer.valueOf(i17), Integer.valueOf(i18), string3, strOptString);
                this.f74314h = new JsApiOpenAdCanvas$JsApiOpenAdCanvasTask(this, lVar, i16, this.f74313g, i17, i18, string2, string3, iOptInt, strOptString);
                this.f74314h.d();
                D(lVar);
                return;
            }
            HashMap map = new HashMap();
            map.put("canvasId", this.f74313g);
            lVar.a(i16, r("fail", map));
            C(0);
        } catch (JSONException e17) {
            e = e17;
            JsApiOpenAdCanvas$JsApiOpenAdCanvasTask jsApiOpenAdCanvas$JsApiOpenAdCanvasTask = this.f74314h;
            if (jsApiOpenAdCanvas$JsApiOpenAdCanvasTask != null) {
                jsApiOpenAdCanvas$JsApiOpenAdCanvasTask.r();
            }
            m2.n("MicroMsg.JsApiOpenAdCanvas", e, "canvasId=%s", this.f74313g);
            C(1);
            lVar.a(i16, o("fail parse json error"));
        }
    }

    public abstract void C(int i16);

    public abstract void D(l lVar);

    public abstract void E(l lVar, Intent intent, int i16);
}
