package com.tencent.mm.plugin.appbrand.jsapi.share;

/* loaded from: classes6.dex */
public final class w2 implements p53.y0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.f0 f78426a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Runnable f78427b;

    public w2(String str, kotlin.jvm.internal.f0 f0Var, Runnable runnable) {
        this.f78426a = f0Var;
        this.f78427b = runnable;
    }

    @Override // p53.y0
    public final void a() {
        kotlin.jvm.internal.f0 f0Var = this.f78426a;
        int i16 = f0Var.f292775d - 1;
        f0Var.f292775d = i16;
        if (i16 <= 0) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrand.JsApiShareVideoMessage", "doShareVideoAfterSelectConversation, send video done", null);
            this.f78427b.run();
        }
    }
}
