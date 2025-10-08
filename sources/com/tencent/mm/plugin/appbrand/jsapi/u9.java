package com.tencent.mm.plugin.appbrand.jsapi;

import android.content.Context;
import com.tencent.mm.plugin.appbrand.ipc.AppBrandProcessProxyUI;
import java.util.Map;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public final class u9 extends f {
    private static final int CTRL_INDEX = 1028;
    private static final String NAME = "openTextStateMessage";

    @Override // com.tencent.mm.plugin.appbrand.jsapi.f
    public void A(l lVar, JSONObject data, int i16) {
        kotlin.jvm.internal.o.g(data, "data");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TextStatus.JsApiOpenTextStateMessage", "invoke JsApiOpenTextStateMessage! " + data, null);
        if ((lVar != null ? lVar.getContext() : null) == null) {
            return;
        }
        JsApiOpenTextStateMessage$OpenTextStateRequest jsApiOpenTextStateMessage$OpenTextStateRequest = new JsApiOpenTextStateMessage$OpenTextStateRequest();
        JSONObject jSONObjectOptJSONObject = data.optJSONObject("data");
        jsApiOpenTextStateMessage$OpenTextStateRequest.b(jSONObjectOptJSONObject != null ? jSONObjectOptJSONObject.toString() : null);
        t9 t9Var = new t9(lVar, i16, this);
        Context context = lVar.getContext();
        Map map = com.tencent.mm.plugin.appbrand.ipc.d.f73986a;
        AppBrandProcessProxyUI.N6(context, AppBrandProcessProxyUI.class, jsApiOpenTextStateMessage$OpenTextStateRequest, t9Var, null);
    }
}
