package com.tencent.mm.plugin.appbrand.jsapi.share;

/* loaded from: classes7.dex */
public class n implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ SendAppMessageTask f78289d;

    /* renamed from: e */
    public final /* synthetic */ com.tencent.mm.plugin.appbrand.service.c0 f78290e;

    /* renamed from: f */
    public final /* synthetic */ int f78291f;

    /* renamed from: g */
    public final /* synthetic */ q f78292g;

    /* renamed from: h */
    public final /* synthetic */ String f78293h;

    /* renamed from: i */
    public final /* synthetic */ y f78294i;

    public n(y yVar, SendAppMessageTask sendAppMessageTask, com.tencent.mm.plugin.appbrand.service.c0 c0Var, int i16, q qVar, String str) {
        this.f78294i = yVar;
        this.f78289d = sendAppMessageTask;
        this.f78290e = c0Var;
        this.f78291f = i16;
        this.f78292g = qVar;
        this.f78293h = str;
    }

    @Override // java.lang.Runnable
    public void run() {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiShareAppMessageBase", "task callback", null);
        SendAppMessageTask sendAppMessageTask = this.f78289d;
        sendAppMessageTask.r();
        y yVar = this.f78294i;
        q qVar = this.f78292g;
        String str = this.f78293h;
        this.f78290e.a(this.f78291f, yVar.r("ok", yVar.H(qVar, sendAppMessageTask, str)));
        yVar.K(true, qVar, str);
    }
}
