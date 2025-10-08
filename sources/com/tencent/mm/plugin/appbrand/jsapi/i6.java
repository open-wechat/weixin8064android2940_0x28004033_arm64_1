package com.tencent.mm.plugin.appbrand.jsapi;

import org.json.JSONObject;
import wq4.yz6;
import wq4.zz6;

/* loaded from: classes4.dex */
public class i6 extends f {
    public static final int CTRL_INDEX = 236;
    public static final String NAME = "getSetting";

    @Override // com.tencent.mm.plugin.appbrand.jsapi.f
    public void A(l lVar, JSONObject jSONObject, int i16) {
        yz6 yz6Var = new yz6();
        String appId = lVar.getAppId();
        yz6Var.f415665d = appId;
        yz6Var.f415666e = h21.m2.f258245a.a(appId);
        ((com.tencent.mm.plugin.appbrand.networking.c0) lVar.B(com.tencent.mm.plugin.appbrand.networking.c0.class)).z0("/cgi-bin/mmbiz-bin/wxaapp_getauthinfo", yz6Var.f415665d, yz6Var, zz6.class).u(new h6(this, lVar, i16));
    }
}
