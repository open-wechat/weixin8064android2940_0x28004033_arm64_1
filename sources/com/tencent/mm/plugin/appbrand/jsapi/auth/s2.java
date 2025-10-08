package com.tencent.mm.plugin.appbrand.jsapi.auth;

import java.util.LinkedList;
import wq4.fr3;
import wq4.hs3;

/* loaded from: classes8.dex */
public final class s2 implements a65.a {

    /* renamed from: a */
    public final /* synthetic */ com.tencent.mm.plugin.appbrand.y f75262a;

    /* renamed from: b */
    public final /* synthetic */ int f75263b;

    /* renamed from: c */
    public final /* synthetic */ w2 f75264c;

    public s2(com.tencent.mm.plugin.appbrand.y yVar, int i16, w2 w2Var) {
        this.f75262a = yVar;
        this.f75263b = i16;
        this.f75264c = w2Var;
    }

    @Override // a65.a
    public Object call(Object obj) {
        fr3 fr3Var;
        hs3 hs3Var = (hs3) obj;
        Integer numValueOf = (hs3Var == null || (fr3Var = hs3Var.f400994d) == null) ? null : Integer.valueOf(fr3Var.f399330d);
        if (numValueOf == null || numValueOf.intValue() != -12000) {
            return new oh5.o(hs3Var != null ? hs3Var.f400994d : null, hs3Var != null ? hs3Var.f400995e : null, "/cgi-bin/mmbiz-bin/js-login");
        }
        e65.b bVarC = e65.u.c();
        LinkedList linkedList = hs3Var.f400996f;
        if (linkedList == null || linkedList.isEmpty()) {
            this.f75262a.a(this.f75263b, this.f75264c.o("fail:internal error scope empty"));
            return null;
        }
        ((rd5.t0) rd5.t0.f344539d).B(new r2(this.f75262a, bVarC, this.f75264c, hs3Var, this.f75263b));
        return null;
    }
}
