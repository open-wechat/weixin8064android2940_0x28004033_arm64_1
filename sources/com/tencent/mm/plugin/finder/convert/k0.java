package com.tencent.mm.plugin.finder.convert;

import wq4.af2;
import wq4.al2;
import wq4.at0;

/* loaded from: classes2.dex */
public final class k0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f98158d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ sf2.f1 f98159e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ al2 f98160f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ m0 f98161g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k0(String str, sf2.f1 f1Var, al2 al2Var, m0 m0Var) {
        super(0);
        this.f98158d = str;
        this.f98159e = f1Var;
        this.f98160f = al2Var;
        this.f98161g = m0Var;
    }

    @Override // di5.a
    public Object invoke() {
        at0 at0Var;
        if (kotlin.jvm.internal.o.b(this.f98158d, "view_exp")) {
            pp2.qa qaVar = (pp2.qa) bv4.n0.c(pp2.qa.class);
            sf2.f1 f1Var = this.f98159e;
            yc2.u1 u1Var = yc2.u1.f434586f;
            String strValueOf = String.valueOf(this.f98160f.getInteger(5));
            lf0.g gVar = new lf0.g();
            af2 af2Var = this.f98161g.f98307t;
            gVar.s("feed_columnid", (af2Var == null || (at0Var = (at0) af2Var.getCustom(11)) == null) ? null : Integer.valueOf(at0Var.getInteger(0)));
            String string = gVar.toString();
            kotlin.jvm.internal.o.f(string, "toString(...)");
            ((yc2.h0) qaVar).Hb(f1Var, u1Var, strValueOf, string, this.f98159e.c0());
        }
        return oh5.f0.f319900a;
    }
}
