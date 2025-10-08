package com.tencent.mm.plugin.appbrand.page;

/* loaded from: classes8.dex */
public class a5 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final r11.f f81340d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ l5 f81341e;

    public a5(l5 l5Var) {
        this.f81341e = l5Var;
        z4 z4Var = new z4(this, this);
        this.f81340d = z4Var;
        l5Var.getRuntime().M.a(z4Var);
    }

    @Override // java.lang.Runnable
    public void run() {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandPageContainerWC", "debug timeout call runtime onReady, appId:%s", this.f81341e.getAppId());
        this.f81341e.J();
        this.f81341e.getRuntime().M.c(this.f81340d);
    }
}
