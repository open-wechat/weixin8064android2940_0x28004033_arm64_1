package com.tencent.mm.plugin.appbrand.jsapi.pay;

import java.util.Map;

/* loaded from: classes8.dex */
public class p1 implements i {

    /* renamed from: a */
    public final /* synthetic */ com.tencent.mm.plugin.appbrand.jsapi.c0 f77782a;

    /* renamed from: b */
    public final /* synthetic */ int f77783b;

    /* renamed from: c */
    public final /* synthetic */ r61.g f77784c;

    /* renamed from: d */
    public final /* synthetic */ String f77785d;

    /* renamed from: e */
    public final /* synthetic */ s1 f77786e;

    public p1(s1 s1Var, com.tencent.mm.plugin.appbrand.jsapi.c0 c0Var, int i16, r61.g gVar, String str) {
        this.f77786e = s1Var;
        this.f77782a = c0Var;
        this.f77783b = i16;
        this.f77784c = gVar;
        this.f77785d = str;
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.pay.h
    public void a(int i16, int i17, String str, Map map) {
        String str2;
        r61.g gVar;
        if (i16 == 1) {
            str2 = "ok";
        } else if (i16 != 2) {
            str2 = "fail cancel";
        } else {
            str2 = "fail:" + str;
        }
        String strR = this.f77786e.r(str2, map);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiRequestPayment", "onPayResult result:%d, callbackStr:%s", Integer.valueOf(i16), strR);
        int i18 = this.f77783b;
        com.tencent.mm.plugin.appbrand.jsapi.c0 c0Var = this.f77782a;
        c0Var.a(i18, strR);
        if (i16 == 1 || (gVar = this.f77784c) == null) {
            return;
        }
        com.tencent.mm.plugin.appbrand.report.model.u0.a(gVar, c0Var.getAppId(), strR);
    }
}
