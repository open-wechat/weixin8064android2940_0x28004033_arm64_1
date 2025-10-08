package com.tencent.mm.plugin.webview.ui.tools.newjsapi;

/* loaded from: classes.dex */
public final class p7 implements i40.f0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ gj4.j f176323a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ gj4.y2 f176324b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.c0 f176325c;

    public p7(gj4.j jVar, gj4.y2 y2Var, kotlin.jvm.internal.c0 c0Var) {
        this.f176323a = jVar;
        this.f176324b = y2Var;
        this.f176325c = c0Var;
    }

    @Override // i40.f0
    public void fail() {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiOpenLiteApp", "JsApiOpenLiteApp fail", null);
        gj4.g gVar = this.f176323a.f247399d;
        gj4.y2 y2Var = this.f176324b;
        gVar.c(y2Var.f247558c, y2Var.f247564i + ": fail open liteapp", null);
    }

    @Override // i40.f0
    public void success() {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiOpenLiteApp", "JsApiOpenLiteApp success", null);
        this.f176323a.f247399d.c(this.f176324b.f247558c, this.f176324b.f247564i + ": success", null);
        if (this.f176325c.f292771d) {
            ((rd5.t0) rd5.t0.f344539d).B(new o7(this.f176323a));
        }
    }
}
