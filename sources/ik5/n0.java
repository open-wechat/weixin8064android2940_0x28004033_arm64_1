package ik5;

import nj5.u0;
import ti5.o1;
import ti5.t0;
import ti5.x1;
import wi5.f1;

/* loaded from: classes14.dex */
public final class n0 extends f1 implements b {
    public final u0 H;
    public final pj5.g I;

    /* renamed from: J */
    public final pj5.k f270747J;
    public final pj5.m K;
    public final z L;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n0(ti5.m containingDeclaration, o1 o1Var, ui5.k annotations, t0 modality, ti5.g0 visibility, boolean z16, sj5.g name, ti5.c kind, boolean z17, boolean z18, boolean z19, boolean z26, boolean z27, u0 proto, pj5.g nameResolver, pj5.k typeTable, pj5.m versionRequirementTable, z zVar) {
        super(containingDeclaration, o1Var, annotations, modality, visibility, z16, name, kind, x1.f364928a, z17, z18, z27, false, z19, z26);
        kotlin.jvm.internal.o.g(containingDeclaration, "containingDeclaration");
        kotlin.jvm.internal.o.g(annotations, "annotations");
        kotlin.jvm.internal.o.g(modality, "modality");
        kotlin.jvm.internal.o.g(visibility, "visibility");
        kotlin.jvm.internal.o.g(name, "name");
        kotlin.jvm.internal.o.g(kind, "kind");
        kotlin.jvm.internal.o.g(proto, "proto");
        kotlin.jvm.internal.o.g(nameResolver, "nameResolver");
        kotlin.jvm.internal.o.g(typeTable, "typeTable");
        kotlin.jvm.internal.o.g(versionRequirementTable, "versionRequirementTable");
        this.H = proto;
        this.I = nameResolver;
        this.f270747J = typeTable;
        this.K = versionRequirementTable;
        this.L = zVar;
    }

    @Override // ik5.a0
    public uj5.h0 G() {
        return this.H;
    }

    @Override // ik5.a0
    public pj5.g W() {
        return this.I;
    }

    @Override // ik5.a0
    public z X() {
        return this.L;
    }

    @Override // wi5.f1, ti5.r0
    public boolean isExternal() {
        Boolean boolC = pj5.f.E.c(this.H.f312337g);
        kotlin.jvm.internal.o.f(boolC, "get(...)");
        return boolC.booleanValue();
    }

    @Override // ik5.a0
    public pj5.k u() {
        return this.f270747J;
    }

    @Override // wi5.f1
    public f1 w0(ti5.m newOwner, t0 newModality, ti5.g0 newVisibility, o1 o1Var, ti5.c kind, sj5.g newName, x1 source) {
        kotlin.jvm.internal.o.g(newOwner, "newOwner");
        kotlin.jvm.internal.o.g(newModality, "newModality");
        kotlin.jvm.internal.o.g(newVisibility, "newVisibility");
        kotlin.jvm.internal.o.g(kind, "kind");
        kotlin.jvm.internal.o.g(newName, "newName");
        kotlin.jvm.internal.o.g(source, "source");
        return new n0(newOwner, o1Var, getAnnotations(), newModality, newVisibility, this.f392435i, newName, kind, this.f392309t, this.f392310u, isExternal(), this.f392314y, this.f392311v, this.H, this.I, this.f270747J, this.K, this.L);
    }
}
