package com.tencent.mm.plugin.webview.luggage.jsapi;

import org.json.JSONObject;

/* loaded from: classes.dex */
public class k implements hx.z1 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ boolean f172343a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ ns1.c f172344b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ q5 f172345c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ l f172346d;

    public k(l lVar, boolean z16, ns1.c cVar, q5 q5Var) {
        this.f172346d = lVar;
        this.f172343a = z16;
        this.f172344b = cVar;
        this.f172345c = q5Var;
    }

    @Override // hx.z1
    public void a(String str, JSONObject jSONObject) {
        boolean z16 = this.f172343a;
        q5 q5Var = this.f172345c;
        if (z16) {
            l.f(this.f172346d, str, jSONObject, this.f172344b, q5Var);
        } else {
            q5Var.a(str, jSONObject);
        }
    }
}
