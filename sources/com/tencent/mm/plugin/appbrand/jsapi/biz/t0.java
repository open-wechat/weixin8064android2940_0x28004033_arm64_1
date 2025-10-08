package com.tencent.mm.plugin.appbrand.jsapi.biz;

import android.content.Context;
import com.tencent.mm.plugin.appbrand.ipc.AppBrandProcessProxyUI;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.Map;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class t0 extends com.tencent.mm.plugin.appbrand.jsapi.f {
    private static final int CTRL_INDEX = 1515;
    private static final String NAME = "startBindPhone";

    @Override // com.tencent.mm.plugin.appbrand.jsapi.f
    public void A(com.tencent.mm.plugin.appbrand.jsapi.l env, JSONObject data, int i16) {
        kotlin.jvm.internal.o.g(env, "env");
        kotlin.jvm.internal.o.g(data, "data");
        m2.j("MicroMsg.JsApiStartBindPhone", NAME, null);
        JsApiStartBindPhone$BindPhoneRequest jsApiStartBindPhone$BindPhoneRequest = new JsApiStartBindPhone$BindPhoneRequest();
        jsApiStartBindPhone$BindPhoneRequest.b(data.optInt("enterType", 0));
        s0 s0Var = new s0(env, i16, this);
        Context context = env.getContext();
        Map map = com.tencent.mm.plugin.appbrand.ipc.d.f73986a;
        AppBrandProcessProxyUI.N6(context, AppBrandProcessProxyUI.class, jsApiStartBindPhone$BindPhoneRequest, s0Var, null);
    }
}
