package com.tencent.mm.plugin.game.luggage.jsapi;

/* loaded from: classes9.dex */
public final class r5 implements vt2.j1 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ u5 f131325a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f131326b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.plugin.webview.luggage.jsapi.q5 f131327c;

    public r5(u5 u5Var, String str, com.tencent.mm.plugin.webview.luggage.jsapi.q5 q5Var) {
        this.f131325a = u5Var;
        this.f131326b = str;
        this.f131327c = q5Var;
    }

    public void a(String str) {
        this.f131325a.getClass();
        com.tencent.mm.sdk.platformtools.m2.e("uploadMiniGameVideoToShare", "gamelog.jsapi, web , uploadMiniGameVideoToShare, error videoId = " + this.f131326b + ", errorMsg = " + str, null);
        this.f131327c.a(str, null);
    }
}
