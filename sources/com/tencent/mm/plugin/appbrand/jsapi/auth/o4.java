package com.tencent.mm.plugin.appbrand.jsapi.auth;

import java.util.ArrayList;
import wq4.is3;
import wq4.js3;

/* loaded from: classes8.dex */
public final class o4 implements kb1.y {

    /* renamed from: a */
    public final /* synthetic */ int f75206a;

    /* renamed from: b */
    public final /* synthetic */ e65.b f75207b;

    /* renamed from: c */
    public final /* synthetic */ com.tencent.mm.plugin.appbrand.y f75208c;

    /* renamed from: d */
    public final /* synthetic */ u4 f75209d;

    /* renamed from: e */
    public final /* synthetic */ String f75210e;

    public o4(int i16, e65.b bVar, com.tencent.mm.plugin.appbrand.y yVar, u4 u4Var, String str) {
        this.f75206a = i16;
        this.f75207b = bVar;
        this.f75208c = yVar;
        this.f75209d = u4Var;
        this.f75210e = str;
    }

    @Override // kb1.y
    public void a(int i16, ArrayList resultData, int i17, boolean z16) {
        kotlin.jvm.internal.o.g(resultData, "resultData");
        com.tencent.mm.sdk.platformtools.m2.j("Luggage.WXA.JsApiOperateWXDataLU", "dialog onMsg, resultCode[" + i16 + "], callbackId[" + this.f75206a + ']', null);
        r rVar = r.f75235a;
        String str = this.f75210e;
        e65.b bVar = this.f75207b;
        u4 u4Var = this.f75209d;
        com.tencent.mm.plugin.appbrand.y yVar = this.f75208c;
        if (i16 == 1) {
            is3 is3VarJ = u4.J(yVar, u4Var, str);
            is3VarJ.f401846g = 1;
            is3VarJ.f401845f = (String) ph5.n0.X(resultData);
            kotlin.jvm.internal.o.d(bVar);
            int i18 = w.f75299s0;
            u4Var.b(bVar, rVar.a(yVar, "/cgi-bin/mmbiz-bin/js-operatewxdata", is3VarJ, js3.class));
            return;
        }
        if (i16 != 2) {
            bVar.a(new p("fail:auth canceled"));
            return;
        }
        bVar.a(new p("fail:auth denied"));
        is3 is3VarJ2 = u4.J(yVar, u4Var, str);
        is3VarJ2.f401846g = 2;
        int i19 = w.f75299s0;
        rVar.a(yVar, "/cgi-bin/mmbiz-bin/js-operatewxdata", is3VarJ2, js3.class);
    }
}
