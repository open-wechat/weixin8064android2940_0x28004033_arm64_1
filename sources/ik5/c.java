package ik5;

import ti5.x1;

/* loaded from: classes14.dex */
public final class c extends wi5.r implements b {
    public final nj5.r L;
    public final pj5.g M;
    public final pj5.k N;
    public final pj5.m P;
    public final z Q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(ti5.g containingDeclaration, ti5.l lVar, ui5.k annotations, boolean z16, ti5.c kind, nj5.r proto, pj5.g nameResolver, pj5.k typeTable, pj5.m versionRequirementTable, z zVar, x1 x1Var) {
        super(containingDeclaration, lVar, annotations, z16, kind, x1Var == null ? x1.f364928a : x1Var);
        kotlin.jvm.internal.o.g(containingDeclaration, "containingDeclaration");
        kotlin.jvm.internal.o.g(annotations, "annotations");
        kotlin.jvm.internal.o.g(kind, "kind");
        kotlin.jvm.internal.o.g(proto, "proto");
        kotlin.jvm.internal.o.g(nameResolver, "nameResolver");
        kotlin.jvm.internal.o.g(typeTable, "typeTable");
        kotlin.jvm.internal.o.g(versionRequirementTable, "versionRequirementTable");
        this.L = proto;
        this.M = nameResolver;
        this.N = typeTable;
        this.P = versionRequirementTable;
        this.Q = zVar;
    }

    @Override // ik5.a0
    public uj5.h0 G() {
        return this.L;
    }

    @Override // wi5.r, wi5.j0
    /* renamed from: J0, reason: merged with bridge method [inline-methods] */
    public c u0(ti5.m newOwner, ti5.n0 n0Var, ti5.c kind, sj5.g gVar, ui5.k annotations, x1 source) {
        kotlin.jvm.internal.o.g(newOwner, "newOwner");
        kotlin.jvm.internal.o.g(kind, "kind");
        kotlin.jvm.internal.o.g(annotations, "annotations");
        kotlin.jvm.internal.o.g(source, "source");
        c cVar = new c((ti5.g) newOwner, (ti5.l) n0Var, annotations, this.K, kind, this.L, this.M, this.N, this.P, this.Q, source);
        cVar.C = this.C;
        return cVar;
    }

    @Override // ik5.a0
    public pj5.g W() {
        return this.M;
    }

    @Override // ik5.a0
    public z X() {
        return this.Q;
    }

    @Override // wi5.j0, ti5.r0
    public boolean isExternal() {
        return false;
    }

    @Override // wi5.j0, ti5.n0
    public boolean isInline() {
        return false;
    }

    @Override // wi5.j0, ti5.n0
    public boolean isSuspend() {
        return false;
    }

    @Override // wi5.j0, ti5.n0
    public boolean s() {
        return false;
    }

    @Override // ik5.a0
    public pj5.k u() {
        return this.N;
    }
}
