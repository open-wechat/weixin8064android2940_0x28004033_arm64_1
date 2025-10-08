package com.tencent.mm.plugin.appbrand.jsapi;

import com.tencent.mm.plugin.appbrand.ipc.AppBrandProxyUIProcessTask$ProcessResult;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public final class t9 implements com.tencent.mm.plugin.appbrand.ipc.u {

    /* renamed from: a */
    public final /* synthetic */ l f78562a;

    /* renamed from: b */
    public final /* synthetic */ int f78563b;

    /* renamed from: c */
    public final /* synthetic */ u9 f78564c;

    public t9(l lVar, int i16, u9 u9Var) {
        this.f78562a = lVar;
        this.f78563b = i16;
        this.f78564c = u9Var;
    }

    @Override // com.tencent.mm.plugin.appbrand.ipc.u
    public void onReceiveResult(AppBrandProxyUIProcessTask$ProcessResult appBrandProxyUIProcessTask$ProcessResult) {
        JsApiOpenTextStateMessage$OpenTextStateResult jsApiOpenTextStateMessage$OpenTextStateResult = (JsApiOpenTextStateMessage$OpenTextStateResult) appBrandProxyUIProcessTask$ProcessResult;
        JSONObject jSONObject = null;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TextStatus.JsApiOpenTextStateMessage", "onReceiveResult result:" + jsApiOpenTextStateMessage$OpenTextStateResult.f74162d, null);
        try {
            jSONObject = new JSONObject(jsApiOpenTextStateMessage$OpenTextStateResult.f74162d);
        } catch (Throwable unused) {
        }
        this.f78562a.a(this.f78563b, this.f78564c.s("ok", jSONObject));
    }
}
