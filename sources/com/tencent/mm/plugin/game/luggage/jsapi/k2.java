package com.tencent.mm.plugin.game.luggage.jsapi;

import org.json.JSONException;

/* loaded from: classes6.dex */
public class k2 implements i40.f0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ zc.b f131285a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ j2 f131286b;

    public k2(j2 j2Var, zc.b bVar) {
        this.f131286b = j2Var;
        this.f131285a = bVar;
    }

    @Override // i40.f0
    public void fail() throws JSONException {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiOpenGameUrlWithExtraWebView", "openLiteApp failed", null);
        this.f131286b.f(this.f131285a);
    }

    @Override // i40.f0
    public void success() {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiOpenGameUrlWithExtraWebView", "openLiteApp success", null);
        this.f131285a.a();
    }
}
