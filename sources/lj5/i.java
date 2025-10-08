package lj5;

import ti5.x1;

/* loaded from: classes14.dex */
public final class i {
    public i(kotlin.jvm.internal.i iVar) {
    }

    public final q0 a(gk5.x0 container, boolean z16, boolean z17, Boolean bool, boolean z18, k0 kotlinClassFinder, rj5.g jvmMetadataVersion) {
        gk5.v0 v0Var;
        kotlin.jvm.internal.o.g(container, "container");
        kotlin.jvm.internal.o.g(kotlinClassFinder, "kotlinClassFinder");
        kotlin.jvm.internal.o.g(jvmMetadataVersion, "jvmMetadataVersion");
        nj5.n nVar = nj5.n.INTERFACE;
        x1 x1Var = container.f248064c;
        if (z16) {
            if (bool == null) {
                throw new IllegalStateException(("isConst should not be null for property (container=" + container + ')').toString());
            }
            if (container instanceof gk5.v0) {
                gk5.v0 v0Var2 = (gk5.v0) container;
                if (v0Var2.f248057g == nVar) {
                    return l0.a(kotlinClassFinder, v0Var2.f248056f.d(sj5.g.k("DefaultImpls")), jvmMetadataVersion);
                }
            }
            if (bool.booleanValue() && (container instanceof gk5.w0)) {
                b0 b0Var = x1Var instanceof b0 ? (b0) x1Var : null;
                bk5.d dVar = b0Var != null ? b0Var.f298411c : null;
                if (dVar != null) {
                    String strE = dVar.e();
                    kotlin.jvm.internal.o.f(strE, "getInternalName(...)");
                    return l0.a(kotlinClassFinder, sj5.b.l(new sj5.c(wk5.i0.s(strE, '/', '.', false, 4, null))), jvmMetadataVersion);
                }
            }
        }
        if (z17 && (container instanceof gk5.v0)) {
            gk5.v0 v0Var3 = (gk5.v0) container;
            if (v0Var3.f248057g == nj5.n.COMPANION_OBJECT && (v0Var = v0Var3.f248055e) != null) {
                nj5.n nVar2 = nj5.n.CLASS;
                nj5.n nVar3 = v0Var.f248057g;
                if (nVar3 == nVar2 || nVar3 == nj5.n.ENUM_CLASS || (z18 && (nVar3 == nVar || nVar3 == nj5.n.ANNOTATION_CLASS))) {
                    x1 x1Var2 = v0Var.f248064c;
                    s0 s0Var = x1Var2 instanceof s0 ? (s0) x1Var2 : null;
                    if (s0Var != null) {
                        return s0Var.f298478b;
                    }
                    return null;
                }
            }
        }
        if (!(container instanceof gk5.w0) || !(x1Var instanceof b0)) {
            return null;
        }
        kotlin.jvm.internal.o.e(x1Var, "null cannot be cast to non-null type org.jetbrains.kotlin.load.kotlin.JvmPackagePartSource");
        b0 b0Var2 = (b0) x1Var;
        q0 q0Var = b0Var2.f298412d;
        return q0Var == null ? l0.a(kotlinClassFinder, b0Var2.c(), jvmMetadataVersion) : q0Var;
    }
}
