package com.tencent.mm.plugin.webview.luggage.jsapi;

import org.json.JSONObject;

/* loaded from: classes.dex */
public class u3 implements hx.z1 {

    /* renamed from: a */
    public final /* synthetic */ boolean f172441a;

    /* renamed from: b */
    public final /* synthetic */ ns1.c f172442b;

    /* renamed from: c */
    public final /* synthetic */ q5 f172443c;

    /* renamed from: d */
    public final /* synthetic */ v3 f172444d;

    public u3(v3 v3Var, boolean z16, ns1.c cVar, q5 q5Var) {
        this.f172444d = v3Var;
        this.f172441a = z16;
        this.f172442b = cVar;
        this.f172443c = q5Var;
    }

    @Override // hx.z1
    public void a(String str, JSONObject jSONObject) {
        boolean z16 = this.f172441a;
        q5 q5Var = this.f172443c;
        if (z16) {
            v3.f(this.f172444d, str, jSONObject, this.f172442b, q5Var);
        } else {
            q5Var.a(str, jSONObject);
        }
    }
}
