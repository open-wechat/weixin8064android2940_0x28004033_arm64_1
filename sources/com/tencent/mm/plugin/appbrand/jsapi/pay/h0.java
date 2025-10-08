package com.tencent.mm.plugin.appbrand.jsapi.pay;

import android.content.Context;
import org.json.JSONObject;

/* loaded from: classes.dex */
public class h0 extends com.tencent.mm.plugin.appbrand.jsapi.f {
    public static final int CTRL_INDEX = 680;
    public static final String NAME = "openWCPayOverseaPaymentReceive";

    @Override // com.tencent.mm.plugin.appbrand.jsapi.f
    public void A(com.tencent.mm.plugin.appbrand.jsapi.l lVar, JSONObject jSONObject, int i16) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiOpenWCPayOverseaPaymentReceive", "invoke JsApiOpenWCPayOverseaPaymentReceive!", null);
        if (lVar == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.JsApiOpenWCPayOverseaPaymentReceive", "fail:component is null", null);
            return;
        }
        Context f139119d = lVar.getF139119d();
        if (f139119d == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.JsApiOpenWCPayOverseaPaymentReceive", "fail:context is null", null);
            lVar.a(i16, o("fail"));
        } else {
            ((nb0.q) ((ob0.o) bv4.n0.c(ob0.o.class))).getClass();
            mq4.z.j(f139119d, 7);
            lVar.a(i16, o("ok"));
        }
    }
}
