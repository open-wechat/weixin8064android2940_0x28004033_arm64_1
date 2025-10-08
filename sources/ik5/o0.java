package ik5;

import ti5.v1;
import ti5.x1;
import wi5.j1;

/* loaded from: classes14.dex */
public final class o0 extends j1 implements b {
    public final nj5.j0 K;
    public final pj5.g L;
    public final pj5.k M;
    public final pj5.m N;
    public final z P;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o0(ti5.m containingDeclaration, v1 v1Var, ui5.k annotations, sj5.g name, ti5.c kind, nj5.j0 proto, pj5.g nameResolver, pj5.k typeTable, pj5.m versionRequirementTable, z zVar, x1 x1Var) {
        super(containingDeclaration, v1Var, annotations, name, kind, x1Var == null ? x1.f364928a : x1Var);
        kotlin.jvm.internal.o.g(containingDeclaration, "containingDeclaration");
        kotlin.jvm.internal.o.g(annotations, "annotations");
        kotlin.jvm.internal.o.g(name, "name");
        kotlin.jvm.internal.o.g(kind, "kind");
        kotlin.jvm.internal.o.g(proto, "proto");
        kotlin.jvm.internal.o.g(nameResolver, "nameResolver");
        kotlin.jvm.internal.o.g(typeTable, "typeTable");
        kotlin.jvm.internal.o.g(versionRequirementTable, "versionRequirementTable");
        this.K = proto;
        this.L = nameResolver;
        this.M = typeTable;
        this.N = versionRequirementTable;
        this.P = zVar;
    }

    @Override // ik5.a0
    public uj5.h0 G() {
        return this.K;
    }

    @Override // ik5.a0
    public pj5.g W() {
        return this.L;
    }

    @Override // ik5.a0
    public z X() {
        return this.P;
    }

    @Override // ik5.a0
    public pj5.k u() {
        return this.M;
    }

    @Override // wi5.j1, wi5.j0
    public wi5.j0 u0(ti5.m newOwner, ti5.n0 n0Var, ti5.c kind, sj5.g gVar, ui5.k annotations, x1 source) {
        sj5.g gVar2;
        kotlin.jvm.internal.o.g(newOwner, "newOwner");
        kotlin.jvm.internal.o.g(kind, "kind");
        kotlin.jvm.internal.o.g(annotations, "annotations");
        kotlin.jvm.internal.o.g(source, "source");
        v1 v1Var = (v1) n0Var;
        if (gVar == null) {
            sj5.g name = getName();
            kotlin.jvm.internal.o.f(name, "getName(...)");
            gVar2 = name;
        } else {
            gVar2 = gVar;
        }
        o0 o0Var = new o0(newOwner, v1Var, annotations, gVar2, kind, this.K, this.L, this.M, this.N, this.P, source);
        o0Var.C = this.C;
        return o0Var;
    }
}
