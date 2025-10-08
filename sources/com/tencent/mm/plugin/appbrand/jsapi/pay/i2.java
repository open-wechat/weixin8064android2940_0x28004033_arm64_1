package com.tencent.mm.plugin.appbrand.jsapi.pay;

import android.app.Activity;
import com.tencent.mm.plugin.appbrand.page.h7;
import java.util.concurrent.ExecutionException;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public class i2 extends com.tencent.mm.plugin.appbrand.jsapi.f {
    public static final int CTRL_INDEX = 218;
    public static final String NAME = "sendBizRedPacket";

    @Override // com.tencent.mm.plugin.appbrand.jsapi.f
    public void A(com.tencent.mm.plugin.appbrand.jsapi.l lVar, JSONObject jSONObject, int i16) throws ExecutionException, JSONException, InterruptedException {
        jd.g gVar;
        com.tencent.mm.plugin.appbrand.service.c0 c0Var = (com.tencent.mm.plugin.appbrand.service.c0) lVar;
        Activity activityP0 = c0Var.p0();
        if (activityP0 == null) {
            c0Var.a(i16, o("fail:internal error invalid android context"));
            return;
        }
        try {
            jSONObject.put("appId", c0Var.getAppId());
            h7 h7VarL0 = c0Var.l0();
            if (h7VarL0 != null && (gVar = (jd.g) h7VarL0.P0(jd.g.class)) != null) {
                ((jd.o) gVar).S(true, true, null);
            }
            AppBrandJsApiPayService.INSTANCE.sendBizRedPacket(activityP0, c0Var.I0().H1(), jSONObject, new h2(this, c0Var, i16));
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.JsApiSendBizRedPacket", e16.getMessage(), null);
            c0Var.a(i16, o("fail"));
        }
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.f
    public boolean z() {
        return true;
    }
}
