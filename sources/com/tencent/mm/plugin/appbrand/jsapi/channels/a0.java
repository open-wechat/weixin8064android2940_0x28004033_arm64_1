package com.tencent.mm.plugin.appbrand.jsapi.channels;

import android.text.TextUtils;
import com.tencent.mm.plugin.appbrand.ipc.AppBrandProxyUIProcessTask$ProcessResult;
import com.tencent.mm.sdk.platformtools.m2;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class a0 implements com.tencent.mm.plugin.appbrand.ipc.u {

    /* renamed from: a */
    public final /* synthetic */ com.tencent.mm.plugin.appbrand.jsapi.l f75696a;

    /* renamed from: b */
    public final /* synthetic */ int f75697b;

    /* renamed from: c */
    public final /* synthetic */ b0 f75698c;

    public a0(com.tencent.mm.plugin.appbrand.jsapi.l lVar, int i16, b0 b0Var) {
        this.f75696a = lVar;
        this.f75697b = i16;
        this.f75698c = b0Var;
    }

    @Override // com.tencent.mm.plugin.appbrand.ipc.u
    public void onReceiveResult(AppBrandProxyUIProcessTask$ProcessResult appBrandProxyUIProcessTask$ProcessResult) throws JSONException {
        m2.j("MicroMsg.AppBrand.JsApiOpenChannelsTopic", "onReceiveResult#IProcessResultReceiver", null);
        b0 b0Var = this.f75698c;
        b0Var.getClass();
        String str = TextUtils.isEmpty(null) ? "ok" : null;
        if (str == null) {
            str = "";
        }
        String str2 = com.tencent.mm.sdk.platformtools.z.f182616a;
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("errno", 0);
        } catch (Exception e16) {
            m2.e("MicroMsg.AppBrandJsApi", "makeReturnJson with JSONObject, put errno, e=%s", e16);
        }
        this.f75696a.a(this.f75697b, b0Var.u(str, jSONObject));
    }
}
