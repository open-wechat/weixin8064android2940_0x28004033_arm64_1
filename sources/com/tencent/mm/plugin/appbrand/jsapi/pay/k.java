package com.tencent.mm.plugin.appbrand.jsapi.pay;

import java.util.Map;

/* loaded from: classes8.dex */
public class k implements h {

    /* renamed from: a */
    public final /* synthetic */ com.tencent.mm.plugin.appbrand.service.c0 f77748a;

    /* renamed from: b */
    public final /* synthetic */ int f77749b;

    /* renamed from: c */
    public final /* synthetic */ l f77750c;

    public k(l lVar, com.tencent.mm.plugin.appbrand.service.c0 c0Var, int i16) {
        this.f77750c = lVar;
        this.f77748a = c0Var;
        this.f77749b = i16;
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.pay.h
    public void a(int i16, int i17, String str, Map map) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiBindPaymentCard", "onPayResult: " + i16 + ", " + i17 + ", " + str, null);
        l lVar = this.f77750c;
        int i18 = this.f77749b;
        com.tencent.mm.plugin.appbrand.service.c0 c0Var = this.f77748a;
        if (i16 != 1) {
            c0Var.a(i18, lVar.o("fail"));
        } else {
            c0Var.a(i18, lVar.o("ok"));
        }
    }
}
