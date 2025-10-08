package com.tencent.mm.plugin.appbrand.jsapi.audio;

/* loaded from: classes8.dex */
public class z extends a {

    /* renamed from: d, reason: collision with root package name */
    public final com.tencent.mm.plugin.appbrand.jsapi.j0 f74857d;

    /* renamed from: e, reason: collision with root package name */
    public final com.tencent.mm.plugin.appbrand.jsapi.l f74858e;

    /* renamed from: f, reason: collision with root package name */
    public final int f74859f;

    /* renamed from: g, reason: collision with root package name */
    public String f74860g = "";

    /* renamed from: h, reason: collision with root package name */
    public boolean f74861h = false;

    public z(com.tencent.mm.plugin.appbrand.jsapi.j0 j0Var, com.tencent.mm.plugin.appbrand.jsapi.l lVar, int i16) {
        this.f74857d = j0Var;
        this.f74858e = lVar;
        this.f74859f = i16;
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.audio.u
    public void a() {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Audio.JsApiDestroyInstanceAudio", "runTask", null);
        this.f74861h = yt0.c.b(this.f74860g);
        super.b();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Audio.JsApiDestroyInstanceAudio", "callback", null);
        com.tencent.mm.plugin.appbrand.jsapi.l lVar = this.f74858e;
        if (lVar == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.Audio.JsApiDestroyInstanceAudio", "server is null", null);
            return;
        }
        boolean z16 = this.f74861h;
        com.tencent.mm.plugin.appbrand.jsapi.j0 j0Var = this.f74857d;
        int i16 = this.f74859f;
        if (z16) {
            lVar.a(i16, j0Var.o("fail"));
        } else {
            lVar.a(i16, j0Var.o("ok"));
        }
    }
}
