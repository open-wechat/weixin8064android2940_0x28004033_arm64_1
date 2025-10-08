package com.tencent.mm.plugin.appbrand.jsapi.media;

/* loaded from: classes8.dex */
public class e3 implements com.tencent.mm.ui.widget.dialog.y0 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.plugin.appbrand.jsapi.l f76935d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f76936e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ x3 f76937f;

    public e3(x3 x3Var, com.tencent.mm.plugin.appbrand.jsapi.l lVar, int i16) {
        this.f76937f = x3Var;
        this.f76935d = lVar;
        this.f76936e = i16;
    }

    @Override // com.tencent.mm.ui.widget.dialog.y0
    public void onDismiss() {
        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.JsApiChooseMedia", "cancel chooseMedia", null);
        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.JsApiChooseMedia", "chooseMedia fail, onReceiveResult user cancel", null);
        this.f76935d.a(this.f76936e, this.f76937f.o("fail:cancel"));
    }
}
