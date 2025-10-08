package com.tencent.mm.plugin.appbrand.jsapi.channels;

import android.content.Context;
import com.tencent.mm.plugin.appbrand.ipc.AppBrandProcessProxyUI;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.Map;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class q extends com.tencent.mm.plugin.appbrand.jsapi.f {
    private static final int CTRL_INDEX = 985;
    private static final String NAME = "openChannelsCreateContact";

    public q() {
        ib1.e.a(NAME);
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.f
    public void A(com.tencent.mm.plugin.appbrand.jsapi.l lVar, JSONObject jSONObject, int i16) {
        String string;
        if (lVar == null) {
            m2.s("MicroMsg.AppBrand.JsApiOpenChannelsCreateContact", "invoke, env is null", null);
            return;
        }
        Context f139119d = lVar.getF139119d();
        if (f139119d == null) {
            m2.s("MicroMsg.AppBrand.JsApiOpenChannelsCreateContact", "invoke, context is null", null);
            lVar.a(i16, o("fail:internal error invalid android context"));
            return;
        }
        if (jSONObject == null || (string = jSONObject.toString()) == null) {
            string = "";
        }
        OpenChannelsCreateContactRequest openChannelsCreateContactRequest = new OpenChannelsCreateContactRequest(string);
        p pVar = p.f75735a;
        Map map = com.tencent.mm.plugin.appbrand.ipc.d.f73986a;
        AppBrandProcessProxyUI.N6(f139119d, AppBrandProcessProxyUI.class, openChannelsCreateContactRequest, pVar, null);
        lVar.a(i16, o("ok"));
    }
}
