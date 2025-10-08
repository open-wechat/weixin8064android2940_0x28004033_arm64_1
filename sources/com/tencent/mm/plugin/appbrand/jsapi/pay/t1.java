package com.tencent.mm.plugin.appbrand.jsapi.pay;

import java.util.Map;

/* loaded from: classes8.dex */
public class t1 implements h {

    /* renamed from: a */
    public final /* synthetic */ com.tencent.mm.plugin.appbrand.service.c0 f77800a;

    /* renamed from: b */
    public final /* synthetic */ int f77801b;

    /* renamed from: c */
    public final /* synthetic */ u1 f77802c;

    public t1(u1 u1Var, com.tencent.mm.plugin.appbrand.service.c0 c0Var, int i16) {
        this.f77802c = u1Var;
        this.f77800a = c0Var;
        this.f77801b = i16;
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.pay.h
    public void a(int i16, int i17, String str, Map map) {
        u1 u1Var = this.f77802c;
        int i18 = this.f77801b;
        com.tencent.mm.plugin.appbrand.service.c0 c0Var = this.f77800a;
        if (i16 == 1) {
            c0Var.a(i18, u1Var.r("ok", map));
            return;
        }
        c0Var.a(i18, u1Var.r("fail:" + str, map));
    }
}
