package com.tencent.mm.plugin.webview.luggage.jsapi;

import android.content.Context;
import org.json.JSONObject;

/* loaded from: classes.dex */
public class g2 extends r5 {
    @Override // zc.c
    public String b() {
        return "log";
    }

    @Override // com.tencent.mm.plugin.webview.luggage.jsapi.r5
    public int c() {
        return 0;
    }

    @Override // com.tencent.mm.plugin.webview.luggage.jsapi.r5
    public void d(Context context, String str, q5 q5Var) {
    }

    @Override // com.tencent.mm.plugin.webview.luggage.jsapi.r5
    public void e(zc.b bVar) {
        JSONObject jSONObject = bVar.f443392b.f380908c;
        ((rd5.t0) rd5.t0.f344539d).g(new f2(this, jSONObject));
    }
}
