package com.tencent.mm.plugin.webview.luggage.jsapi;

/* loaded from: classes15.dex */
public class a2 implements com.tencent.mm.pluginsdk.model.app.u4 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ b2 f172220a;

    public a2(b2 b2Var) {
        this.f172220a = b2Var;
    }

    @Override // com.tencent.mm.pluginsdk.model.app.u4
    public void a(boolean z16, boolean z17) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiLaunchApplication", "onLaunchAppCallback(launchRet : %s, launchSuccess : %s)", Boolean.valueOf(z16), Boolean.valueOf(z17));
        b2 b2Var = this.f172220a;
        if (z16) {
            b2Var.f172234g.f172247d.a(null, null);
        } else {
            b2Var.f172234g.f172247d.a("fail", null);
        }
    }
}
