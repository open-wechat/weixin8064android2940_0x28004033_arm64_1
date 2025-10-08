package com.tencent.mm.plugin.appbrand.service;

/* loaded from: classes6.dex */
public final class b0 {

    /* renamed from: c, reason: collision with root package name */
    public static final ue.s f83467c;

    /* renamed from: d, reason: collision with root package name */
    public static final ue.s f83468d;

    /* renamed from: b, reason: collision with root package name */
    public static final /* synthetic */ ki5.v[] f83466b = {kotlin.jvm.internal.i0.d(new kotlin.jvm.internal.u(b0.class, "WAServiceDebug_enable", "getWAServiceDebug_enable()Z", 0)), kotlin.jvm.internal.i0.d(new kotlin.jvm.internal.u(b0.class, "WAServiceDebug_blockJsThreadUntilInspectorAttached", "getWAServiceDebug_blockJsThreadUntilInspectorAttached()Z", 0))};

    /* renamed from: a, reason: collision with root package name */
    public static final b0 f83465a = new b0();

    static {
        Boolean bool = Boolean.FALSE;
        com.tencent.mm.plugin.appbrand.app.k0 k0Var = com.tencent.mm.plugin.appbrand.app.k0.f70805a;
        f83467c = new ue.s(bool, "AppBrandProcessSharedMMKV_" + k0Var.c());
        f83468d = new ue.s(bool, "AppBrandProcessSharedMMKV_" + k0Var.c());
    }

    public final boolean a() {
        return ((Boolean) f83468d.b(this, f83466b[1])).booleanValue();
    }

    public final boolean b() {
        return ((Boolean) f83467c.b(this, f83466b[0])).booleanValue();
    }

    public final void c(boolean z16) {
        f83467c.c(this, f83466b[0], Boolean.valueOf(z16));
        com.tencent.mm.sdk.platformtools.r4.H("_devtools_processor_command").putBoolean("debugger", z16);
    }
}
