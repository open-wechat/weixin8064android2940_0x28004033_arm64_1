package com.tencent.mm.plugin.appbrand.page;

/* loaded from: classes8.dex */
public class m3 implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f81762d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ qd f81763e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ g3 f81764f;

    public m3(g3 g3Var, String str, qd qdVar) {
        this.f81764f = g3Var;
        this.f81762d = str;
        this.f81763e = qdVar;
    }

    @Override // di5.a
    public Object invoke() {
        u2 u2VarD;
        g3 g3Var = this.f81764f;
        o4 o4Var = g3Var.f81552i;
        String str = this.f81762d;
        qd qdVar = this.f81763e;
        return (o4Var == null || (u2VarD = o4Var.d(str, qdVar, g3Var, new l3(g3Var, str, qdVar))) == null) ? g3Var.j(str, qdVar) : u2VarD;
    }
}
