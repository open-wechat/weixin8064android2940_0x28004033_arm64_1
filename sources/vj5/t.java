package vj5;

import java.io.IOException;
import java.util.Collection;
import java.util.List;
import ti5.d1;
import ti5.d2;
import ti5.e2;
import ti5.k1;
import ti5.l2;
import ti5.n1;
import ti5.o1;
import ti5.p1;
import ti5.q1;
import ti5.r1;
import ti5.t0;
import ti5.v0;
import wi5.z0;

/* loaded from: classes14.dex */
public final class t implements ti5.o {

    /* renamed from: a */
    public final /* synthetic */ a0 f383643a;

    public t(a0 a0Var) {
        this.f383643a = a0Var;
    }

    @Override // ti5.o
    public Object a(o1 descriptor, Object obj) {
        StringBuilder builder = (StringBuilder) obj;
        kotlin.jvm.internal.o.g(descriptor, "descriptor");
        kotlin.jvm.internal.o.g(builder, "builder");
        a0.w(this.f383643a, descriptor, builder);
        return oh5.f0.f319900a;
    }

    @Override // ti5.o
    public Object b(p1 descriptor, Object obj) {
        StringBuilder builder = (StringBuilder) obj;
        kotlin.jvm.internal.o.g(descriptor, "descriptor");
        kotlin.jvm.internal.o.g(builder, "builder");
        o(descriptor, builder, "getter");
        return oh5.f0.f319900a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0052  */
    @Override // ti5.o
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object c(ti5.l r23, java.lang.Object r24) {
        /*
            Method dump skipped, instructions count: 361
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: vj5.t.c(ti5.l, java.lang.Object):java.lang.Object");
    }

    @Override // ti5.o
    public Object d(d1 descriptor, Object obj) {
        StringBuilder builder = (StringBuilder) obj;
        kotlin.jvm.internal.o.g(descriptor, "descriptor");
        kotlin.jvm.internal.o.g(builder, "builder");
        a0 a0Var = this.f383643a;
        a0Var.getClass();
        z0 z0Var = (z0) descriptor;
        a0Var.Y(z0Var.f392461h, "package-fragment", builder);
        if (a0Var.c()) {
            builder.append(" in ");
            a0Var.U(z0Var.e(), builder, false);
        }
        return oh5.f0.f319900a;
    }

    @Override // ti5.o
    public Object e(ti5.g descriptor, Object obj) throws IOException {
        ti5.n0 n0VarT;
        String str;
        StringBuilder builder = (StringBuilder) obj;
        kotlin.jvm.internal.o.g(descriptor, "descriptor");
        kotlin.jvm.internal.o.g(builder, "builder");
        a0 a0Var = this.f383643a;
        a0Var.getClass();
        boolean z16 = descriptor.j() == ti5.h.f364887g;
        if (!a0Var.A()) {
            a0Var.F(builder, descriptor, null);
            List listE0 = descriptor.e0();
            kotlin.jvm.internal.o.f(listE0, "getContextReceivers(...)");
            a0Var.J(listE0, builder);
            if (!z16) {
                ti5.g0 visibility = descriptor.getVisibility();
                kotlin.jvm.internal.o.f(visibility, "getVisibility(...)");
                a0Var.l0(visibility, builder);
            }
            if ((descriptor.j() != ti5.h.f364885e || descriptor.f() != t0.f364912h) && (!descriptor.j().h() || descriptor.f() != t0.f364909e)) {
                t0 t0VarF = descriptor.f();
                kotlin.jvm.internal.o.f(t0VarF, "getModality(...)");
                a0Var.R(t0VarF, builder, a0Var.E(descriptor));
            }
            a0Var.Q(descriptor, builder);
            a0Var.T(builder, a0Var.z().contains(b0.f383570n) && descriptor.q(), "inner");
            a0Var.T(builder, a0Var.z().contains(b0.f383572p) && descriptor.t0(), "data");
            a0Var.T(builder, a0Var.z().contains(b0.f383573q) && descriptor.isInline(), "inline");
            a0Var.T(builder, a0Var.z().contains(b0.f383579w) && descriptor.j0(), "value");
            a0Var.T(builder, a0Var.z().contains(b0.f383578v) && descriptor.g0(), "fun");
            if (descriptor instanceof d2) {
                str = "typealias";
            } else if (descriptor.f0()) {
                str = "companion object";
            } else {
                int iOrdinal = descriptor.j().ordinal();
                if (iOrdinal == 0) {
                    str = "class";
                } else if (iOrdinal == 1) {
                    str = "interface";
                } else if (iOrdinal == 2) {
                    str = "enum class";
                } else if (iOrdinal == 3) {
                    str = "enum entry";
                } else if (iOrdinal == 4) {
                    str = "annotation class";
                } else {
                    if (iOrdinal != 5) {
                        throw new oh5.j();
                    }
                    str = "object";
                }
            }
            builder.append(a0Var.O(str));
        }
        boolean zM = wj5.i.m(descriptor);
        g0 g0Var = a0Var.f383561d;
        if (zM) {
            if (((Boolean) ((gi5.b) g0Var.G).a(g0Var, g0.X[31])).booleanValue()) {
                if (a0Var.A()) {
                    builder.append("companion object");
                }
                a0Var.c0(builder);
                ti5.m mVarE = descriptor.e();
                if (mVarE != null) {
                    builder.append("of ");
                    sj5.g name = mVarE.getName();
                    kotlin.jvm.internal.o.f(name, "getName(...)");
                    builder.append(a0Var.u(name, false));
                }
            }
            if (a0Var.D() || !kotlin.jvm.internal.o.b(descriptor.getName(), sj5.i.f356882b)) {
                if (!a0Var.A()) {
                    a0Var.c0(builder);
                }
                sj5.g name2 = descriptor.getName();
                kotlin.jvm.internal.o.f(name2, "getName(...)");
                builder.append(a0Var.u(name2, true));
            }
        } else {
            if (!a0Var.A()) {
                a0Var.c0(builder);
            }
            a0Var.U(descriptor, builder, true);
        }
        if (!z16) {
            List listL = descriptor.l();
            kotlin.jvm.internal.o.f(listL, "getDeclaredTypeParameters(...)");
            a0Var.h0(listL, builder, false);
            a0Var.H(descriptor, builder);
            if (!descriptor.j().h()) {
                if (((Boolean) ((gi5.b) g0Var.f383598i).a(g0Var, g0.X[7])).booleanValue() && (n0VarT = descriptor.t()) != null) {
                    builder.append(" ");
                    a0Var.F(builder, n0VarT, null);
                    wi5.j0 j0Var = (wi5.j0) n0VarT;
                    ti5.g0 visibility2 = j0Var.getVisibility();
                    kotlin.jvm.internal.o.f(visibility2, "getVisibility(...)");
                    a0Var.l0(visibility2, builder);
                    builder.append(a0Var.O("constructor"));
                    Collection collectionV = j0Var.V();
                    kotlin.jvm.internal.o.f(collectionV, "getValueParameters(...)");
                    a0Var.k0(collectionV, n0VarT.h0(), builder);
                }
            }
            if (!((Boolean) ((gi5.b) g0Var.f383613x).a(g0Var, g0.X[22])).booleanValue() && !qi5.o.F(descriptor.k())) {
                Collection collectionA = descriptor.g().a();
                kotlin.jvm.internal.o.f(collectionA, "getSupertypes(...)");
                if (!collectionA.isEmpty() && (collectionA.size() != 1 || !qi5.o.y((kk5.o0) collectionA.iterator().next()))) {
                    a0Var.c0(builder);
                    builder.append(": ");
                    ph5.n0.d0(collectionA, builder, ", ", null, null, 0, null, new y(a0Var), 60, null);
                }
            }
            a0Var.m0(listL, builder);
        }
        return oh5.f0.f319900a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // ti5.o
    public Object f(r1 descriptor, Object obj) {
        StringBuilder builder = (StringBuilder) obj;
        kotlin.jvm.internal.o.g(descriptor, "descriptor");
        kotlin.jvm.internal.o.g(builder, "builder");
        builder.append(((wi5.v) descriptor).getName());
        return oh5.f0.f319900a;
    }

    @Override // ti5.o
    public Object g(e2 descriptor, Object obj) {
        StringBuilder builder = (StringBuilder) obj;
        kotlin.jvm.internal.o.g(descriptor, "descriptor");
        kotlin.jvm.internal.o.g(builder, "builder");
        this.f383643a.f0(descriptor, builder, true);
        return oh5.f0.f319900a;
    }

    @Override // ti5.o
    public Object h(d2 descriptor, Object obj) {
        StringBuilder builder = (StringBuilder) obj;
        kotlin.jvm.internal.o.g(descriptor, "descriptor");
        kotlin.jvm.internal.o.g(builder, "builder");
        a0 a0Var = this.f383643a;
        a0Var.F(builder, descriptor, null);
        wi5.l lVar = (wi5.l) descriptor;
        ti5.g0 g0Var = lVar.f392375i;
        kotlin.jvm.internal.o.f(g0Var, "getVisibility(...)");
        a0Var.l0(g0Var, builder);
        a0Var.Q(descriptor, builder);
        builder.append(a0Var.O("typealias"));
        builder.append(" ");
        a0Var.U(descriptor, builder, true);
        a0Var.h0(lVar.l(), builder, false);
        a0Var.H(descriptor, builder);
        builder.append(" = ");
        builder.append(a0Var.v(((ik5.p0) descriptor).v0()));
        return oh5.f0.f319900a;
    }

    @Override // ti5.o
    public Object i(k1 descriptor, Object obj) {
        StringBuilder builder = (StringBuilder) obj;
        kotlin.jvm.internal.o.g(descriptor, "descriptor");
        kotlin.jvm.internal.o.g(builder, "builder");
        a0 a0Var = this.f383643a;
        a0Var.getClass();
        wi5.o0 o0Var = (wi5.o0) descriptor;
        a0Var.Y(o0Var.f392391g, "package", builder);
        if (a0Var.c()) {
            builder.append(" in context of ");
            a0Var.U(o0Var.f392390f, builder, false);
        }
        return oh5.f0.f319900a;
    }

    @Override // ti5.o
    public Object j(q1 descriptor, Object obj) {
        StringBuilder builder = (StringBuilder) obj;
        kotlin.jvm.internal.o.g(descriptor, "descriptor");
        kotlin.jvm.internal.o.g(builder, "builder");
        o(descriptor, builder, "setter");
        return oh5.f0.f319900a;
    }

    @Override // ti5.o
    public Object k(v0 descriptor, Object obj) {
        StringBuilder builder = (StringBuilder) obj;
        kotlin.jvm.internal.o.g(descriptor, "descriptor");
        kotlin.jvm.internal.o.g(builder, "builder");
        this.f383643a.U(descriptor, builder, true);
        return oh5.f0.f319900a;
    }

    @Override // ti5.o
    public Object l(l2 descriptor, Object obj) {
        StringBuilder builder = (StringBuilder) obj;
        kotlin.jvm.internal.o.g(descriptor, "descriptor");
        kotlin.jvm.internal.o.g(builder, "builder");
        this.f383643a.j0(descriptor, true, builder, true);
        return oh5.f0.f319900a;
    }

    @Override // ti5.o
    public /* bridge */ /* synthetic */ Object m(ti5.n0 n0Var, Object obj) {
        n(n0Var, (StringBuilder) obj);
        return oh5.f0.f319900a;
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x00c8  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x00cf  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x00fd  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x0111  */
    /* JADX WARN: Removed duplicated region for block: B:137:0x01c7  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x00b2  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void n(ti5.n0 r11, java.lang.StringBuilder r12) {
        /*
            Method dump skipped, instructions count: 483
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: vj5.t.n(ti5.n0, java.lang.StringBuilder):void");
    }

    public final void o(n1 n1Var, StringBuilder sb6, String str) {
        a0 a0Var = this.f383643a;
        g0 g0Var = a0Var.f383561d;
        int iOrdinal = ((l0) ((gi5.b) g0Var.H).a(g0Var, g0.X[32])).ordinal();
        if (iOrdinal != 0) {
            if (iOrdinal != 1) {
                return;
            }
            n(n1Var, sb6);
            return;
        }
        a0Var.Q(n1Var, sb6);
        sb6.append(str + " for ");
        o1 o1VarS0 = ((wi5.d1) n1Var).s0();
        kotlin.jvm.internal.o.f(o1VarS0, "getCorrespondingProperty(...)");
        a0.w(a0Var, o1VarS0, sb6);
    }
}
