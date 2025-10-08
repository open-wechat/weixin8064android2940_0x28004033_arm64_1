package com.tencent.mm.plugin.appbrand.jsapi.auth;

import java.util.HashMap;
import wq4.fr3;
import wq4.js3;

/* loaded from: classes8.dex */
public final class r4 implements a65.a {

    /* renamed from: a */
    public final /* synthetic */ com.tencent.mm.plugin.appbrand.y f75256a;

    /* renamed from: b */
    public final /* synthetic */ int f75257b;

    /* renamed from: c */
    public final /* synthetic */ u4 f75258c;

    public r4(com.tencent.mm.plugin.appbrand.y yVar, int i16, u4 u4Var) {
        this.f75256a = yVar;
        this.f75257b = i16;
        this.f75258c = u4Var;
    }

    @Override // a65.a
    public Object call(Object obj) {
        oh5.f0 f0Var;
        fr3 fr3Var;
        js3 js3Var = (js3) obj;
        Integer numValueOf = (js3Var == null || (fr3Var = js3Var.f402659d) == null) ? null : Integer.valueOf(fr3Var.f399330d);
        oh5.f0 f0Var2 = oh5.f0.f319900a;
        u4 u4Var = this.f75258c;
        int i16 = this.f75257b;
        com.tencent.mm.plugin.appbrand.y yVar = this.f75256a;
        if (numValueOf != null && numValueOf.intValue() == 0) {
            com.tencent.mm.protobuf.g gVar = js3Var.f402660e;
            if (gVar != null) {
                String strI = gVar.i();
                HashMap map = new HashMap();
                map.put("data", strI);
                yVar.a(i16, u4Var.r("ok", map));
                f0Var = f0Var2;
            } else {
                f0Var = null;
            }
            if (f0Var == null) {
                com.tencent.mm.sdk.platformtools.m2.e("Luggage.WXA.JsApiOperateWXDataLU", "response ok but data is NULL, appId[" + yVar.getAppId() + "], callbackId[" + i16 + ']', null);
                yVar.a(i16, u4Var.o("fail invalid response"));
            }
        } else if (numValueOf == null) {
            yVar.a(i16, u4Var.o("fail invalid response"));
        } else {
            yVar.a(i16, u4Var.o("fail response errcode=" + numValueOf + " errmsg=" + js3Var.f402659d.f399331e));
        }
        return f0Var2;
    }
}
