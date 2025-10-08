package gk5;

import ti5.x1;

/* loaded from: classes14.dex */
public final class v0 extends x0 {

    /* renamed from: d */
    public final nj5.o f248054d;

    /* renamed from: e */
    public final v0 f248055e;

    /* renamed from: f */
    public final sj5.b f248056f;

    /* renamed from: g */
    public final nj5.n f248057g;

    /* renamed from: h */
    public final boolean f248058h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v0(nj5.o classProto, pj5.g nameResolver, pj5.k typeTable, x1 x1Var, v0 v0Var) {
        super(nameResolver, typeTable, x1Var, null);
        kotlin.jvm.internal.o.g(classProto, "classProto");
        kotlin.jvm.internal.o.g(nameResolver, "nameResolver");
        kotlin.jvm.internal.o.g(typeTable, "typeTable");
        this.f248054d = classProto;
        this.f248055e = v0Var;
        this.f248056f = t0.a(nameResolver, classProto.f312217h);
        nj5.n nVar = (nj5.n) pj5.f.f327809f.c(classProto.f312216g);
        this.f248057g = nVar == null ? nj5.n.CLASS : nVar;
        Boolean boolC = pj5.f.f327810g.c(classProto.f312216g);
        kotlin.jvm.internal.o.f(boolC, "get(...)");
        this.f248058h = boolC.booleanValue();
    }

    @Override // gk5.x0
    public sj5.c a() {
        sj5.c cVarB = this.f248056f.b();
        kotlin.jvm.internal.o.f(cVarB, "asSingleFqName(...)");
        return cVarB;
    }
}
