package com.tencent.mm.plugin.game.luggage.jsapi;

import java.util.Map;

/* loaded from: classes.dex */
public class c2 implements vt2.h1 {

    /* renamed from: a */
    public final /* synthetic */ com.tencent.mm.plugin.webview.luggage.jsapi.q5 f131191a;

    public c2(d2 d2Var, com.tencent.mm.plugin.webview.luggage.jsapi.q5 q5Var) {
        this.f131191a = q5Var;
    }

    @Override // vt2.h1
    public void a(Map map) {
        com.tencent.mm.sdk.platformtools.m2.j("JsApiOpenGameDetail", "JsApiOpenGameDetail fail", null);
        this.f131191a.a("openGameDetail:fail, " + map.get("error"), null);
    }

    @Override // vt2.h1
    public void b(Map map) {
        com.tencent.mm.sdk.platformtools.m2.j("JsApiOpenGameDetail", "JsApiOpenGameDetail success", null);
        this.f131191a.a(null, null);
    }
}
