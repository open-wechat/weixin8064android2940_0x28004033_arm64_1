package com.tencent.mm.plugin.webview.luggage.jsapi;

import org.json.JSONObject;

/* loaded from: classes.dex */
public class h implements hx.z1 {

    /* renamed from: a */
    public final /* synthetic */ ns1.c f172289a;

    /* renamed from: b */
    public final /* synthetic */ q5 f172290b;

    /* renamed from: c */
    public final /* synthetic */ l f172291c;

    public h(l lVar, ns1.c cVar, q5 q5Var) {
        this.f172291c = lVar;
        this.f172289a = cVar;
        this.f172290b = q5Var;
    }

    @Override // hx.z1
    public void a(String str, JSONObject jSONObject) {
        l.f(this.f172291c, str, jSONObject, this.f172289a, this.f172290b);
    }
}
