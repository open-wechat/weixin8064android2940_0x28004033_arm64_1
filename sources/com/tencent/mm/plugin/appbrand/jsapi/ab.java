package com.tencent.mm.plugin.appbrand.jsapi;

/* loaded from: classes8.dex */
public class ab implements xp4.m3 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ JsApiPrivateAddContact$AddContactResult f74289a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ bb f74290b;

    public ab(bb bbVar, JsApiPrivateAddContact$AddContactResult jsApiPrivateAddContact$AddContactResult) {
        this.f74290b = bbVar;
        this.f74289a = jsApiPrivateAddContact$AddContactResult;
    }

    @Override // xp4.m3
    public void a(int i16) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiPrivateAddContact", "onAddContact resultCode:%d", Integer.valueOf(i16));
        JsApiPrivateAddContact$AddContactResult jsApiPrivateAddContact$AddContactResult = this.f74289a;
        jsApiPrivateAddContact$AddContactResult.f74174d = i16;
        this.f74290b.finishProcess(jsApiPrivateAddContact$AddContactResult);
    }
}
