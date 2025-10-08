package com.tencent.mm.plugin.appbrand.jsapi;

/* loaded from: classes14.dex */
public class ga implements kv1.c0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ha f76454a;

    public ga(ha haVar) {
        this.f76454a = haVar;
    }

    public void a(boolean z16, boolean z17) {
        ha haVar = this.f76454a;
        haVar.f76504d.f74166i = z16 && z17;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiOpenWeRunSetting", "After getUserState requestOk %b, hasStep %b", Boolean.valueOf(z16), Boolean.valueOf(z17));
        JsApiOpenWeRunSetting$OpenWeRunSetting.x(haVar.f76504d);
    }
}
