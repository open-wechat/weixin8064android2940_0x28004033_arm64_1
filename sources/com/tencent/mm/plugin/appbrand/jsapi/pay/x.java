package com.tencent.mm.plugin.appbrand.jsapi.pay;

import com.tencent.mm.autogen.events.WCPayWalletBufferEvent;
import com.tencent.mm.sdk.platformtools.x8;
import dl.d10;
import org.json.JSONObject;

/* loaded from: classes.dex */
public class x extends com.tencent.mm.plugin.appbrand.jsapi.f {
    public static final int CTRL_INDEX = 681;
    public static final String NAME = "handleWCPayOverseaWalletBuffer";

    @Override // com.tencent.mm.plugin.appbrand.jsapi.f
    public void A(com.tencent.mm.plugin.appbrand.jsapi.l lVar, JSONObject jSONObject, int i16) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiHandleWCPayOverseaWalletBuffer", "invoke JsApiHandleWCPayOverseaWalletBuffer!", null);
        if (lVar == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.JsApiHandleWCPayOverseaWalletBuffer", "fail:component is null", null);
            return;
        }
        if (lVar.getContext() == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.JsApiHandleWCPayOverseaWalletBuffer", "fail:context is null", null);
            lVar.a(i16, o("fail"));
            return;
        }
        WCPayWalletBufferEvent wCPayWalletBufferEvent = new WCPayWalletBufferEvent();
        String strOptString = jSONObject.optString("action");
        d10 d10Var = wCPayWalletBufferEvent.f52292g;
        d10Var.f212543h = strOptString;
        d10Var.f212545j = jSONObject.optString("buffer");
        d10Var.f212536a = jSONObject.optString("appId");
        d10Var.f212544i = x8.O(jSONObject.optString("walletRegion"), 0);
        d10Var.f212537b = jSONObject.optString("timeStamp");
        d10Var.f212541f = jSONObject.optString("nonceStr");
        d10Var.f212539d = jSONObject.optString("paySign");
        d10Var.f212540e = jSONObject.optString("signType");
        d10Var.f212538c = jSONObject.optString("package");
        d10Var.f212542g = jSONObject.optString("url");
        wCPayWalletBufferEvent.f52293h.f212677c = new w(this, wCPayWalletBufferEvent, lVar, i16);
        wCPayWalletBufferEvent.e();
    }
}
