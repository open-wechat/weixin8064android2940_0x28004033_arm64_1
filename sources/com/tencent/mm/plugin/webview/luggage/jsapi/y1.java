package com.tencent.mm.plugin.webview.luggage.jsapi;

/* loaded from: classes.dex */
public class y1 implements com.tencent.mm.pluginsdk.model.app.t4 {

    /* renamed from: a */
    public final /* synthetic */ String f172488a;

    /* renamed from: b */
    public final /* synthetic */ q5 f172489b;

    public y1(z1 z1Var, String str, q5 q5Var) {
        this.f172488a = str;
        this.f172489b = q5Var;
    }

    @Override // com.tencent.mm.pluginsdk.model.app.t4
    public void a(boolean z16, boolean z17) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiLaunch3RdApp", "doLaunch3RdApp launchSuccess:" + z16 + " pkg:" + this.f172488a, null);
        q5 q5Var = this.f172489b;
        if (z16) {
            q5Var.a(null, null);
        } else {
            q5Var.a("fail", null);
        }
    }
}
