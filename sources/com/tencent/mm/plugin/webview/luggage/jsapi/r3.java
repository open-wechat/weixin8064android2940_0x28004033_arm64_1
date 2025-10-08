package com.tencent.mm.plugin.webview.luggage.jsapi;

import org.json.JSONObject;

/* loaded from: classes.dex */
public class r3 implements hx.z1 {

    /* renamed from: a */
    public final /* synthetic */ ns1.c f172415a;

    /* renamed from: b */
    public final /* synthetic */ q5 f172416b;

    /* renamed from: c */
    public final /* synthetic */ v3 f172417c;

    public r3(v3 v3Var, ns1.c cVar, q5 q5Var) {
        this.f172417c = v3Var;
        this.f172415a = cVar;
        this.f172416b = q5Var;
    }

    @Override // hx.z1
    public void a(String str, JSONObject jSONObject) {
        v3.f(this.f172417c, str, jSONObject, this.f172415a, this.f172416b);
    }
}
