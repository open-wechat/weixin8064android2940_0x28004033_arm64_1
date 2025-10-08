package com.tencent.mm.plugin.appbrand.jsapi.auth;

import wq4.fr3;
import wq4.js3;

/* loaded from: classes8.dex */
public final class q4 implements a65.a {

    /* renamed from: a */
    public final /* synthetic */ com.tencent.mm.plugin.appbrand.y f75231a;

    /* renamed from: b */
    public final /* synthetic */ u4 f75232b;

    /* renamed from: c */
    public final /* synthetic */ int f75233c;

    /* renamed from: d */
    public final /* synthetic */ String f75234d;

    public q4(com.tencent.mm.plugin.appbrand.y yVar, u4 u4Var, int i16, String str) {
        this.f75231a = yVar;
        this.f75232b = u4Var;
        this.f75233c = i16;
        this.f75234d = str;
    }

    @Override // a65.a
    public Object call(Object obj) {
        fr3 fr3Var;
        js3 js3Var = (js3) obj;
        Integer numValueOf = (js3Var == null || (fr3Var = js3Var.f402659d) == null) ? null : Integer.valueOf(fr3Var.f399330d);
        if (numValueOf == null || numValueOf.intValue() != -12000) {
            return js3Var;
        }
        ((rd5.t0) rd5.t0.f344539d).B(new p4(this.f75231a, e65.u.c(), this.f75232b, this.f75233c, this.f75234d, js3Var));
        return null;
    }
}
