package com.tencent.mm.plugin.game.luggage.jsapi;

/* loaded from: classes8.dex */
public class t2 implements i40.f0 {

    /* renamed from: a */
    public final /* synthetic */ u2 f131335a;

    public t2(u2 u2Var) {
        this.f131335a = u2Var;
    }

    @Override // i40.f0
    public void fail() {
        com.tencent.mm.sdk.platformtools.m2.j("JsApiOpenLiteApp", "jsApiOpenLiteApp fail", null);
        this.f131335a.f131342d.c("fail", null);
    }

    @Override // i40.f0
    public void success() {
        com.tencent.mm.sdk.platformtools.m2.j("JsApiOpenLiteApp", "jsApiOpenLiteApp success", null);
        this.f131335a.f131342d.a();
    }
}
