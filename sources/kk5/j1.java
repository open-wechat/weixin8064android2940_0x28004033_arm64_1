package kk5;

import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes14.dex */
public final class j1 {

    /* renamed from: a */
    public final n1 f291170a;

    /* renamed from: b */
    public final boolean f291171b;

    static {
        new j1(m1.f291187a, false);
    }

    public j1(n1 reportStrategy, boolean z16) {
        kotlin.jvm.internal.o.g(reportStrategy, "reportStrategy");
        this.f291170a = reportStrategy;
        this.f291171b = z16;
    }

    public final void a(ui5.k kVar, ui5.k kVar2) {
        HashSet hashSet = new HashSet();
        Iterator it = kVar.iterator();
        while (it.hasNext()) {
            hashSet.add(((ui5.c) it.next()).a());
        }
        Iterator it5 = kVar2.iterator();
        while (it5.hasNext()) {
            if (hashSet.contains(((ui5.c) it5.next()).a())) {
                ((m1) this.f291170a).getClass();
            }
        }
    }

    public final z0 b(l1 l1Var, r1 r1Var, boolean z16, int i16, boolean z17) {
        r1 r1VarB;
        o oVar;
        o oVar2;
        l2 l2VarC = c(new n2(d3.f291134f, ((ik5.p0) l1Var.f291183b).v0()), l1Var, null, i16);
        o0 type = l2VarC.getType();
        kotlin.jvm.internal.o.f(type, "getType(...)");
        z0 z0VarA = r2.a(type);
        if (s0.a(z0VarA)) {
            return z0VarA;
        }
        l2VarC.b();
        a(z0VarA.getAnnotations(), p.a(r1Var));
        if (!s0.a(z0VarA)) {
            if (s0.a(z0VarA)) {
                r1VarB = z0VarA.v0();
            } else {
                r1 other = z0VarA.v0();
                kotlin.jvm.internal.o.g(other, "other");
                if (r1Var.isEmpty() && other.isEmpty()) {
                    r1VarB = r1Var;
                } else {
                    ArrayList arrayList = new ArrayList();
                    q1 q1Var = r1.f291205e;
                    Collection collectionValues = q1Var.f337837a.values();
                    kotlin.jvm.internal.o.f(collectionValues, "<get-values>(...)");
                    Iterator it = collectionValues.iterator();
                    while (it.hasNext()) {
                        int iIntValue = ((Number) it.next()).intValue();
                        o1 o1Var = (o1) r1Var.f337795d.get(iIntValue);
                        o1 o1Var2 = (o1) other.f337795d.get(iIntValue);
                        if (o1Var != null) {
                            o oVar3 = (o) o1Var;
                            o oVar4 = (o) o1Var2;
                            if (oVar4 == null) {
                                oVar2 = oVar3;
                            } else {
                                oVar = new o(ui5.m.a(oVar3.f291193a, oVar4.f291193a));
                                oVar2 = oVar;
                            }
                        } else if (o1Var2 != null) {
                            oVar2 = (o) o1Var2;
                            o oVar5 = (o) o1Var;
                            if (oVar5 != null) {
                                oVar = new o(ui5.m.a(oVar2.f291193a, oVar5.f291193a));
                                oVar2 = oVar;
                            }
                        } else {
                            oVar2 = null;
                        }
                        tk5.a.a(arrayList, oVar2);
                    }
                    r1VarB = q1Var.b(arrayList);
                }
            }
            z0VarA = r2.d(z0VarA, null, r1VarB, 1, null);
        }
        z0 z0VarK = z2.k(z0VarA, z16);
        kotlin.jvm.internal.o.f(z0VarK, "let(...)");
        if (!z17) {
            return z0VarK;
        }
        wi5.k kVar = ((wi5.l) l1Var.f291183b).f392377n;
        kotlin.jvm.internal.o.f(kVar, "getTypeConstructor(...)");
        return d1.c(z0VarK, r0.f(r1Var, kVar, l1Var.f291184c, z16, dk5.r.f212256b));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final l2 c(l2 l2Var, l1 l1Var, ti5.e2 e2Var, int i16) {
        d3 d3VarR;
        o oVar;
        o oVar2;
        d3 d3Var;
        d3 d3Var2;
        n2 n2Var;
        ti5.x0 x0Var = l1Var.f291183b;
        if (i16 > 100) {
            throw new AssertionError("Too deep recursion while expanding type alias " + ((wi5.v) x0Var).getName());
        }
        if (l2Var.a()) {
            kotlin.jvm.internal.o.d(e2Var);
            return z2.l(e2Var);
        }
        o0 type = l2Var.getType();
        kotlin.jvm.internal.o.f(type, "getType(...)");
        c2 constructor = type.w0();
        kotlin.jvm.internal.o.g(constructor, "constructor");
        ti5.j jVarI = constructor.i();
        l2 l2Var2 = jVarI instanceof ti5.e2 ? (l2) l1Var.f291185d.get(jVarI) : null;
        n1 n1Var = this.f291170a;
        if (l2Var2 == null) {
            c3 c3VarZ0 = l2Var.getType().z0();
            kotlin.jvm.internal.o.g(c3VarZ0, "<this>");
            z0 z0VarA = r2.a(c3VarZ0);
            if (s0.a(z0VarA) || !z2.c(z0VarA, ok5.b.f320360d)) {
                return l2Var;
            }
            c2 c2VarW0 = z0VarA.w0();
            ti5.j jVarI2 = c2VarW0.i();
            c2VarW0.getParameters().size();
            z0VarA.u0().size();
            if (jVarI2 instanceof ti5.e2) {
                return l2Var;
            }
            int i17 = 0;
            if (jVarI2 instanceof ti5.d2) {
                ti5.d2 d2Var = (ti5.d2) jVarI2;
                if (l1Var.a(d2Var)) {
                    ((m1) n1Var).getClass();
                    d3 d3Var3 = d3.f291134f;
                    mk5.l lVar = mk5.l.f305727i;
                    String str = ((wi5.v) d2Var).getName().f356877d;
                    kotlin.jvm.internal.o.f(str, "toString(...)");
                    return new n2(d3Var3, mk5.m.c(lVar, str));
                }
                List listU0 = z0VarA.u0();
                ArrayList arrayList = new ArrayList(ph5.d0.q(listU0, 10));
                for (Object obj : listU0) {
                    int i18 = i17 + 1;
                    if (i17 < 0) {
                        ph5.c0.p();
                        throw null;
                    }
                    arrayList.add(c((l2) obj, l1Var, (ti5.e2) c2VarW0.getParameters().get(i17), i16 + 1));
                    i17 = i18;
                }
                n2Var = new n2(l2Var.b(), d1.c(b(l1.f291181e.a(l1Var, d2Var, arrayList), z0VarA.v0(), z0VarA.x0(), i16 + 1, false), d(z0VarA, l1Var, i16)));
            } else {
                z0 z0VarD = d(z0VarA, l1Var, i16);
                v2.d(z0VarD);
                for (Object obj2 : z0VarD.u0()) {
                    int i19 = i17 + 1;
                    if (i17 < 0) {
                        ph5.c0.p();
                        throw null;
                    }
                    l2 l2Var3 = (l2) obj2;
                    if (!l2Var3.a()) {
                        o0 type2 = l2Var3.getType();
                        kotlin.jvm.internal.o.f(type2, "getType(...)");
                        if (!z2.c(type2, ok5.a.f320359d)) {
                            l2 l2Var4 = (l2) z0VarA.u0().get(i17);
                            ti5.e2 e2Var2 = (ti5.e2) z0VarA.w0().getParameters().get(i17);
                            if (this.f291171b) {
                                kotlin.jvm.internal.o.f(l2Var4.getType(), "getType(...)");
                                kotlin.jvm.internal.o.f(l2Var3.getType(), "getType(...)");
                                kotlin.jvm.internal.o.d(e2Var2);
                                ((m1) n1Var).getClass();
                            }
                        }
                    }
                    i17 = i19;
                }
                n2Var = new n2(l2Var.b(), z0VarD);
            }
            return n2Var;
        }
        if (l2Var2.a()) {
            kotlin.jvm.internal.o.d(e2Var);
            return z2.l(e2Var);
        }
        c3 substitutedArgument = l2Var2.getType().z0();
        d3 d3VarB = l2Var2.b();
        kotlin.jvm.internal.o.f(d3VarB, "getProjectionKind(...)");
        d3 d3VarB2 = l2Var.b();
        kotlin.jvm.internal.o.f(d3VarB2, "getProjectionKind(...)");
        ti5.d2 typeAlias = l1Var.f291183b;
        if (d3VarB2 != d3VarB && d3VarB2 != (d3Var2 = d3.f291134f)) {
            if (d3VarB == d3Var2) {
                d3VarB = d3VarB2;
            } else {
                ((m1) n1Var).getClass();
                kotlin.jvm.internal.o.g(typeAlias, "typeAlias");
                kotlin.jvm.internal.o.g(substitutedArgument, "substitutedArgument");
            }
        }
        if (e2Var == null || (d3VarR = e2Var.r()) == null) {
            d3VarR = d3.f291134f;
        }
        if (d3VarR != d3VarB && d3VarR != (d3Var = d3.f291134f)) {
            if (d3VarB == d3Var) {
                d3VarB = d3Var;
            } else {
                ((m1) n1Var).getClass();
                kotlin.jvm.internal.o.g(typeAlias, "typeAlias");
                kotlin.jvm.internal.o.g(substitutedArgument, "substitutedArgument");
            }
        }
        a(type.getAnnotations(), substitutedArgument.getAnnotations());
        z0 z0VarK = z2.k(r2.a(substitutedArgument), type.x0());
        kotlin.jvm.internal.o.f(z0VarK, "makeNullableIfNeeded(...)");
        r1 r1VarV0 = type.v0();
        if (!s0.a(z0VarK)) {
            if (s0.a(z0VarK)) {
                r1VarV0 = z0VarK.v0();
            } else {
                r1 other = z0VarK.v0();
                r1VarV0.getClass();
                kotlin.jvm.internal.o.g(other, "other");
                if (!r1VarV0.isEmpty() || !other.isEmpty()) {
                    ArrayList arrayList2 = new ArrayList();
                    q1 q1Var = r1.f291205e;
                    Collection collectionValues = q1Var.f337837a.values();
                    kotlin.jvm.internal.o.f(collectionValues, "<get-values>(...)");
                    Iterator it = collectionValues.iterator();
                    while (it.hasNext()) {
                        int iIntValue = ((Number) it.next()).intValue();
                        o1 o1Var = (o1) r1VarV0.f337795d.get(iIntValue);
                        o1 o1Var2 = (o1) other.f337795d.get(iIntValue);
                        if (o1Var != null) {
                            o oVar3 = (o) o1Var;
                            o oVar4 = (o) o1Var2;
                            if (oVar4 == null) {
                                oVar2 = oVar3;
                            } else {
                                oVar = new o(ui5.m.a(oVar3.f291193a, oVar4.f291193a));
                                oVar2 = oVar;
                            }
                        } else if (o1Var2 != null) {
                            oVar2 = (o) o1Var2;
                            o oVar5 = (o) o1Var;
                            if (oVar5 != null) {
                                oVar = new o(ui5.m.a(oVar2.f291193a, oVar5.f291193a));
                                oVar2 = oVar;
                            }
                        } else {
                            oVar2 = null;
                        }
                        tk5.a.a(arrayList2, oVar2);
                    }
                    r1VarV0 = q1Var.b(arrayList2);
                }
            }
            z0VarK = r2.d(z0VarK, null, r1VarV0, 1, null);
        }
        return new n2(d3VarB, z0VarK);
    }

    public final z0 d(z0 z0Var, l1 l1Var, int i16) {
        c2 c2VarW0 = z0Var.w0();
        List listU0 = z0Var.u0();
        ArrayList arrayList = new ArrayList(ph5.d0.q(listU0, 10));
        int i17 = 0;
        for (Object obj : listU0) {
            int i18 = i17 + 1;
            if (i17 < 0) {
                ph5.c0.p();
                throw null;
            }
            l2 l2Var = (l2) obj;
            l2 l2VarC = c(l2Var, l1Var, (ti5.e2) c2VarW0.getParameters().get(i17), i16 + 1);
            if (!l2VarC.a()) {
                l2VarC = new n2(l2VarC.b(), z2.j(l2VarC.getType(), l2Var.getType().x0()));
            }
            arrayList.add(l2VarC);
            i17 = i18;
        }
        return r2.d(z0Var, arrayList, null, 2, null);
    }
}
