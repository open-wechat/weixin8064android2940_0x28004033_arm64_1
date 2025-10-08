package com.tencent.mm.plugin.webview.luggage.jsapi;

import org.json.JSONObject;

/* loaded from: classes.dex */
public class f2 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ JSONObject f172274d;

    public f2(g2 g2Var, JSONObject jSONObject) {
        this.f172274d = jSONObject;
    }

    @Override // java.lang.Runnable
    public void run() {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiLog", "jslog : " + this.f172274d.optString("msg"), null);
    }
}
