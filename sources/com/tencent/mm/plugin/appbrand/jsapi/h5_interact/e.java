package com.tencent.mm.plugin.appbrand.jsapi.h5_interact;

import bv4.n0;
import com.tencent.mm.ipcinvoker.d0;
import com.tencent.mm.ipcinvoker.wx_extension.j0;
import com.tencent.mm.ipcinvoker.wx_extension.service.MainProcessIPCService;
import com.tencent.mm.ipcinvoker.wx_extension.service.ToolsProcessIPCService;
import com.tencent.mm.plugin.appbrand.jsapi.l;
import com.tencent.mm.plugin.appbrand.service.c0;
import com.tencent.mm.pluginsdk.model.t3;
import com.tencent.mm.sdk.platformtools.m2;
import org.json.JSONObject;
import z30.k;

/* loaded from: classes6.dex */
public class e extends com.tencent.mm.plugin.appbrand.jsapi.f {
    private static final int CTRL_INDEX = 459;
    private static final String NAME = "sendDataToH5";

    @Override // com.tencent.mm.plugin.appbrand.jsapi.f
    public void A(l lVar, JSONObject jSONObject, int i16) {
        c0 c0Var = (c0) lVar;
        if (!jSONObject.has("webviewId")) {
            c0Var.a(i16, o("fail:invalid data"));
            m2.e("MicroMsg.AppBrand.JsApiSendDataToH5", "invoke with nil webviewId", null);
            return;
        }
        String appId = c0Var.getAppId();
        int iOptInt = jSONObject.optInt("webviewId");
        String strOptString = jSONObject.optString("data");
        SendDataToH5FromMiniProgramEvent sendDataToH5FromMiniProgramEvent = new SendDataToH5FromMiniProgramEvent();
        sendDataToH5FromMiniProgramEvent.f76491g = appId;
        sendDataToH5FromMiniProgramEvent.f76492h = strOptString;
        sendDataToH5FromMiniProgramEvent.f76493i = iOptInt;
        if (t3.b()) {
            ((k) ((j0) n0.c(j0.class))).getClass();
            d0.e(MainProcessIPCService.f64459e, sendDataToH5FromMiniProgramEvent, d.class, null, null);
        } else {
            ((k) ((j0) n0.c(j0.class))).getClass();
            d0.e(ToolsProcessIPCService.f64462e, sendDataToH5FromMiniProgramEvent, d.class, null, null);
        }
        c0Var.a(i16, o("ok"));
    }
}
