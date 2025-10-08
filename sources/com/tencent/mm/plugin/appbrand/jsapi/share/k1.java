package com.tencent.mm.plugin.appbrand.jsapi.share;

import com.tencent.mm.plugin.appbrand.t8;
import com.tencent.mm.sdk.platformtools.x8;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public class k1 extends com.tencent.mm.plugin.appbrand.jsapi.f {
    public static final int CTRL_INDEX = 465;
    public static final String NAME = "showUpdatableMessageSubscribeButton";

    @Override // com.tencent.mm.plugin.appbrand.jsapi.f
    public void A(com.tencent.mm.plugin.appbrand.jsapi.l lVar, JSONObject jSONObject, int i16) {
        t8 t8Var = (t8) lVar;
        if (jSONObject == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.JsApiShowUpdatableMessageSubscribeButton", "data is null, err", null);
            t8Var.a(i16, o("fail:invalid data"));
            return;
        }
        String strOptString = jSONObject.optString("shareKey");
        if (x8.K0(strOptString)) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.JsApiShowUpdatableMessageSubscribeButton", "shareKey is null, err", null);
            t8Var.a(i16, o("fail:invalid data"));
        } else {
            JsApiShowUpdatableMessageSubscribeButton$ShowUpdatableMessageSubscribeButtonTask jsApiShowUpdatableMessageSubscribeButton$ShowUpdatableMessageSubscribeButtonTask = new JsApiShowUpdatableMessageSubscribeButton$ShowUpdatableMessageSubscribeButtonTask();
            jsApiShowUpdatableMessageSubscribeButton$ShowUpdatableMessageSubscribeButtonTask.f78156f = strOptString;
            jsApiShowUpdatableMessageSubscribeButton$ShowUpdatableMessageSubscribeButtonTask.d();
            t8Var.a(i16, o("ok"));
        }
    }
}
