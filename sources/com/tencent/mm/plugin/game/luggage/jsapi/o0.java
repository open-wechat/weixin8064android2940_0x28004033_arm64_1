package com.tencent.mm.plugin.game.luggage.jsapi;

import com.tencent.mm.sdk.platformtools.x8;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public final class o0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ JSONObject f131310d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ p0 f131311e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.plugin.webview.luggage.jsapi.q5 f131312f;

    public o0(JSONObject jSONObject, p0 p0Var, com.tencent.mm.plugin.webview.luggage.jsapi.q5 q5Var) {
        this.f131310d = jSONObject;
        this.f131311e = p0Var;
        this.f131312f = q5Var;
    }

    @Override // java.lang.Runnable
    public final void run() throws JSONException, IllegalAccessException, IOException, IllegalArgumentException, InvocationTargetException {
        p0 p0Var = this.f131311e;
        com.tencent.mm.plugin.webview.luggage.jsapi.q5 q5Var = this.f131312f;
        JSONObject jSONObject = this.f131310d;
        if (jSONObject == null) {
            p0.f(p0Var, q5Var);
            return;
        }
        String strOptString = jSONObject.optString("videoId");
        if (x8.K0(strOptString)) {
            p0.f(p0Var, q5Var);
            return;
        }
        vt2.g1 g1VarNa = ((com.tencent.mm.plugin.game.p0) ((vt2.l1) bv4.n0.c(vt2.l1.class))).Na(strOptString);
        if (g1VarNa == null) {
            q5Var.a(null, null);
            return;
        }
        JSONObject jSONObject2 = new JSONObject();
        JSONArray jSONArray = new JSONArray();
        jSONArray.put(p0Var.g(g1VarNa));
        jSONObject2.put("result", jSONArray);
        q5Var.a(null, jSONObject2);
    }
}
