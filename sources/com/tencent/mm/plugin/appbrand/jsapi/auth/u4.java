package com.tencent.mm.plugin.appbrand.jsapi.auth;

import com.tencent.mm.plugin.appbrand.jsapi.oe;
import wq4.is3;
import wq4.j17;
import wq4.js3;

/* loaded from: classes8.dex */
public final class u4 extends n0 implements w {

    @Deprecated
    public static final int CTRL_INDEX = 79;

    @Deprecated
    public static final String NAME = "operateWXData";

    public static final is3 J(com.tencent.mm.plugin.appbrand.y yVar, u4 u4Var, String str) {
        is3 is3Var = new is3();
        is3Var.f401843d = yVar.getAppId();
        kotlin.jvm.internal.o.d(str);
        u4Var.getClass();
        byte[] bytes = str.getBytes(wk5.c.f393260a);
        kotlin.jvm.internal.o.f(bytes, "getBytes(...)");
        is3Var.f401844e = new com.tencent.mm.protobuf.g(bytes, 0, bytes.length);
        is3Var.f401847h = yVar.getRuntime().f70472o.f72851g;
        j17 j17Var = new j17();
        u4Var.f(j17Var, yVar);
        is3Var.f401848i = j17Var;
        return is3Var;
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.auth.n0
    public void C(oe invokeContext, o oVar) {
        kotlin.jvm.internal.o.g(invokeContext, "invokeContext");
        com.tencent.mm.plugin.appbrand.y yVar = (com.tencent.mm.plugin.appbrand.y) invokeContext.f77595b;
        String strOptString = invokeContext.f77596c.optString("data", null);
        int i16 = invokeContext.f77598e;
        if (strOptString == null) {
            yVar.a(i16, o("fail:invalid data"));
            return;
        }
        ((e65.q) r.f75235a.a(yVar, "/cgi-bin/mmbiz-bin/js-operatewxdata", J(yVar, this, strOptString), js3.class).i(new q4(yVar, this, i16, strOptString)).s(new r4(yVar, i16, this)).b(new s4(oVar))).q(f65.d.f226142a, new t4(oVar, yVar, i16, this));
    }
}
