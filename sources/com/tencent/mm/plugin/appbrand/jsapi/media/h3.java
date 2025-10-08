package com.tencent.mm.plugin.appbrand.jsapi.media;

/* loaded from: classes8.dex */
public class h3 implements com.tencent.mm.ui.widget.dialog.y0 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.plugin.appbrand.jsapi.l f76985d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f76986e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ x3 f76987f;

    public h3(x3 x3Var, com.tencent.mm.plugin.appbrand.jsapi.l lVar, int i16) {
        this.f76987f = x3Var;
        this.f76985d = lVar;
        this.f76986e = i16;
    }

    @Override // com.tencent.mm.ui.widget.dialog.y0
    public void onDismiss() {
        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.JsApiChooseMedia", "chooseMedia fail, onReceiveResult user cancel", null);
        this.f76985d.a(this.f76986e, this.f76987f.o("fail:cancel"));
    }
}
