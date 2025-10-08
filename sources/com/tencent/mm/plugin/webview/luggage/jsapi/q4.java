package com.tencent.mm.plugin.webview.luggage.jsapi;

import com.tencent.mm.plugin.lite.LiteAppCenter;
import com.tencent.mm.sdk.platformtools.x8;
import org.json.JSONObject;

/* loaded from: classes.dex */
public class q4 extends q5 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ zc.b f172410a;

    public q4(j4 j4Var, zc.b bVar) {
        this.f172410a = bVar;
    }

    @Override // com.tencent.mm.plugin.webview.luggage.jsapi.q5
    public void a(String str, JSONObject jSONObject) {
        this.f172410a.c(str, null);
    }

    @Override // com.tencent.mm.plugin.webview.luggage.jsapi.q5
    public void b(String str, JSONObject jSONObject) {
        if (((com.tencent.mm.feature.lite.i) ((i40.g0) bv4.n0.c(i40.g0.class))).qc()) {
            zc.b bVar = this.f172410a;
            if (x8.K0(bVar.f443392b.f380908c.optString("liteAppId")) || x8.K0(str)) {
                return;
            }
            if (jSONObject == null) {
                jSONObject = new JSONObject();
            }
            LiteAppCenter.dispatchStore(bVar.f443392b.f380908c.optString("liteAppId"), str, jSONObject);
        }
    }
}
