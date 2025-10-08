package wi5;

import kk5.v2;
import ti5.d2;
import ti5.x1;

/* loaded from: classes14.dex */
public final class o1 extends j0 implements l1 {
    public static final m1 N;
    public final jk5.c0 K;
    public final d2 L;
    public ti5.f M;

    static {
        kotlin.jvm.internal.i0.e(new kotlin.jvm.internal.a0(kotlin.jvm.internal.i0.a(o1.class), "withDispatchReceiver", "getWithDispatchReceiver()Lorg/jetbrains/kotlin/descriptors/impl/TypeAliasConstructorDescriptor;"));
        N = new m1(null);
    }

    public o1(jk5.c0 c0Var, d2 d2Var, ti5.f fVar, l1 l1Var, ui5.k kVar, ti5.c cVar, x1 x1Var) {
        super(d2Var, l1Var, kVar, sj5.i.f356885e, cVar, x1Var);
        this.K = c0Var;
        this.L = d2Var;
        d2Var.getClass();
        this.f392367y = false;
        ((jk5.u) c0Var).e(new n1(this, fVar));
        this.M = fVar;
    }

    @Override // wi5.w
    /* renamed from: D0, reason: merged with bridge method [inline-methods] */
    public l1 a() {
        ti5.n0 n0VarA = super.a();
        kotlin.jvm.internal.o.e(n0VarA, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.impl.TypeAliasConstructorDescriptor");
        return (l1) n0VarA;
    }

    @Override // wi5.j0, ti5.a2
    /* renamed from: E0, reason: merged with bridge method [inline-methods] */
    public l1 d(v2 substitutor) {
        kotlin.jvm.internal.o.g(substitutor, "substitutor");
        ti5.n0 n0VarD = super.d(substitutor);
        kotlin.jvm.internal.o.e(n0VarD, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.impl.TypeAliasConstructorDescriptorImpl");
        o1 o1Var = (o1) n0VarD;
        kk5.o0 o0Var = o1Var.f392355m;
        kotlin.jvm.internal.o.d(o0Var);
        ti5.f fVarD = ((r) ((r) this.M).a()).d(v2.d(o0Var));
        if (fVarD == null) {
            return null;
        }
        o1Var.M = fVarD;
        return o1Var;
    }

    @Override // ti5.l
    public ti5.g F() {
        ti5.g gVarF = ((r) this.M).F();
        kotlin.jvm.internal.o.f(gVarF, "getConstructedClass(...)");
        return gVarF;
    }

    @Override // wi5.w, ti5.m
    public ti5.k e() {
        return this.L;
    }

    @Override // wi5.j0, ti5.b
    public kk5.o0 getReturnType() {
        kk5.o0 o0Var = this.f392355m;
        kotlin.jvm.internal.o.d(o0Var);
        return o0Var;
    }

    @Override // ti5.l
    public boolean isPrimary() {
        return ((r) this.M).K;
    }

    @Override // ti5.d
    public ti5.d l0(ti5.m newOwner, ti5.t0 modality, ti5.g0 visibility, ti5.c kind, boolean z16) {
        kotlin.jvm.internal.o.g(newOwner, "newOwner");
        kotlin.jvm.internal.o.g(modality, "modality");
        kotlin.jvm.internal.o.g(visibility, "visibility");
        kotlin.jvm.internal.o.g(kind, "kind");
        i0 i0Var = (i0) M();
        i0Var.g(newOwner);
        i0Var.d(modality);
        i0Var.n(visibility);
        i0Var.l(kind);
        i0Var.e(z16);
        ti5.n0 n0VarBuild = i0Var.build();
        kotlin.jvm.internal.o.e(n0VarBuild, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.impl.TypeAliasConstructorDescriptor");
        return (l1) n0VarBuild;
    }

    @Override // wi5.j0
    public j0 u0(ti5.m newOwner, ti5.n0 n0Var, ti5.c kind, sj5.g gVar, ui5.k annotations, x1 source) {
        kotlin.jvm.internal.o.g(newOwner, "newOwner");
        kotlin.jvm.internal.o.g(kind, "kind");
        kotlin.jvm.internal.o.g(annotations, "annotations");
        kotlin.jvm.internal.o.g(source, "source");
        return new o1(this.K, this.L, this.M, this, annotations, ti5.c.DECLARATION, source);
    }

    @Override // wi5.w, ti5.m
    public ti5.m e() {
        return this.L;
    }
}
