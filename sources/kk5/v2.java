package kk5;

import java.util.ArrayList;
import java.util.List;

/* loaded from: classes14.dex */
public class v2 {

    /* renamed from: b */
    public static final v2 f291222b = e(q2.f291203a);

    /* renamed from: a */
    public final q2 f291223a;

    public v2(q2 q2Var) {
        if (q2Var != null) {
            this.f291223a = q2Var;
        } else {
            a(7);
            throw null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:110:0x003b A[FALL_THROUGH] */
    /* JADX WARN: Removed duplicated region for block: B:142:0x00b8  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0021 A[FALL_THROUGH] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static /* synthetic */ void a(int r13) {
        /*
            Method dump skipped, instructions count: 660
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: kk5.v2.a(int):void");
    }

    public static d3 b(d3 d3Var, d3 d3Var2) {
        if (d3Var == null) {
            a(38);
            throw null;
        }
        if (d3Var2 == null) {
            a(39);
            throw null;
        }
        d3 d3Var3 = d3.f291134f;
        if (d3Var == d3Var3) {
            if (d3Var2 != null) {
                return d3Var2;
            }
            a(40);
            throw null;
        }
        if (d3Var2 == d3Var3) {
            if (d3Var != null) {
                return d3Var;
            }
            a(41);
            throw null;
        }
        if (d3Var == d3Var2) {
            if (d3Var2 != null) {
                return d3Var2;
            }
            a(42);
            throw null;
        }
        throw new AssertionError("Variance conflict: type parameter variance '" + d3Var + "' and projection kind '" + d3Var2 + "' cannot be combined");
    }

    public static u2 c(d3 d3Var, d3 d3Var2) {
        d3 d3Var3 = d3.f291135g;
        return (d3Var == d3Var3 && d3Var2 == d3.f291136h) ? u2.OUT_IN_IN_POSITION : (d3Var == d3.f291136h && d3Var2 == d3Var3) ? u2.IN_IN_OUT_POSITION : u2.NO_CONFLICT;
    }

    public static v2 d(o0 o0Var) {
        if (o0Var == null) {
            a(6);
            throw null;
        }
        return e(f2.f291152b.b(o0Var.w0(), o0Var.u0()));
    }

    public static v2 e(q2 q2Var) {
        if (q2Var != null) {
            return new v2(q2Var);
        }
        a(0);
        throw null;
    }

    public static v2 f(q2 first, q2 second) {
        if (first == null) {
            a(3);
            throw null;
        }
        if (second == null) {
            a(4);
            throw null;
        }
        kotlin.jvm.internal.o.g(first, "first");
        kotlin.jvm.internal.o.g(second, "second");
        if (first.e()) {
            first = second;
        } else if (!second.e()) {
            first = new a0(first, second, null);
        }
        return e(first);
    }

    public static String j(Object obj) {
        try {
            return obj.toString();
        } catch (Throwable th6) {
            if (tk5.i.a(th6)) {
                throw th6;
            }
            return "[Exception while computing toString(): " + th6 + "]";
        }
    }

    public q2 g() {
        q2 q2Var = this.f291223a;
        if (q2Var != null) {
            return q2Var;
        }
        a(8);
        throw null;
    }

    public boolean h() {
        return this.f291223a.e();
    }

    public o0 i(o0 o0Var, d3 d3Var) {
        if (o0Var == null) {
            a(9);
            throw null;
        }
        if (d3Var == null) {
            a(10);
            throw null;
        }
        if (h()) {
            if (o0Var != null) {
                return o0Var;
            }
            a(11);
            throw null;
        }
        try {
            o0 type = l(new n2(d3Var, o0Var), null, 0).getType();
            if (type != null) {
                return type;
            }
            a(12);
            throw null;
        } catch (t2 e16) {
            return mk5.m.c(mk5.l.f305732q, e16.getMessage());
        }
    }

    public o0 k(o0 o0Var, d3 d3Var) throws t2 {
        n2 n2Var;
        if (o0Var == null) {
            a(14);
            throw null;
        }
        if (d3Var == null) {
            a(15);
            throw null;
        }
        l2 n2Var2 = new n2(d3Var, g().f(o0Var, d3Var));
        if (!h()) {
            try {
                n2Var2 = l(n2Var2, null, 0);
            } catch (t2 unused) {
                n2Var2 = null;
            }
        }
        q2 q2Var = this.f291223a;
        if (q2Var.a() || q2Var.b()) {
            boolean zB = q2Var.b();
            if (n2Var2 == null) {
                n2Var2 = null;
            } else if (!n2Var2.a()) {
                o0 type = n2Var2.getType();
                kotlin.jvm.internal.o.f(type, "getType(...)");
                if (z2.c(type, pk5.b.f328093d)) {
                    d3 d3VarB = n2Var2.b();
                    kotlin.jvm.internal.o.f(d3VarB, "getProjectionKind(...)");
                    if (d3VarB == d3.f291136h) {
                        n2Var = new n2(d3VarB, (o0) pk5.d.a(type).f328092b);
                    } else if (zB) {
                        n2Var = new n2(d3VarB, (o0) pk5.d.a(type).f328091a);
                    } else {
                        v2 v2VarE = e(new pk5.c());
                        if (!v2VarE.h()) {
                            try {
                                n2Var2 = v2VarE.l(n2Var2, null, 0);
                            } catch (t2 unused2) {
                            }
                        }
                    }
                    n2Var2 = n2Var;
                }
            }
        }
        if (n2Var2 == null) {
            return null;
        }
        return n2Var2.getType();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final l2 l(l2 l2Var, ti5.e2 e2Var, int i16) throws t2 {
        char c16;
        v2 v2Var;
        o0 o0VarK = null;
        if (l2Var == null) {
            a(18);
            throw null;
        }
        q2 q2Var = this.f291223a;
        if (i16 > 100) {
            throw new IllegalStateException("Recursion too deep. Most likely infinite loop while substituting " + j(l2Var) + "; substitution: " + j(q2Var));
        }
        if (l2Var.a()) {
            return l2Var;
        }
        o0 type = l2Var.getType();
        if (type instanceof a3) {
            a3 a3Var = (a3) type;
            c3 c3VarN = a3Var.N();
            o0 o0VarI0 = a3Var.i0();
            l2 l2VarL = l(new n2(l2Var.b(), c3VarN), e2Var, i16 + 1);
            return l2VarL.a() ? l2VarL : new n2(l2VarL.b(), b3.c(l2VarL.getType().z0(), k(o0VarI0, l2Var.b())));
        }
        kotlin.jvm.internal.o.g(type, "<this>");
        type.z0();
        if (type.z0() instanceof y0) {
            return l2Var;
        }
        l2 l2VarD = q2Var.d(type);
        if (l2VarD == null) {
            l2VarD = null;
        } else if (type.getAnnotations().A(qi5.w.f337555z)) {
            c2 c2VarW0 = l2VarD.getType().w0();
            if (c2VarW0 instanceof lk5.s) {
                l2 l2Var2 = ((lk5.s) c2VarW0).f298632a;
                d3 d3VarB = l2Var2.b();
                u2 u2VarC = c(l2Var.b(), d3VarB);
                u2 u2Var = u2.OUT_IN_IN_POSITION;
                if (u2VarC == u2Var) {
                    l2VarD = new n2(l2Var2.getType());
                } else if (e2Var != null && c(e2Var.r(), d3VarB) == u2Var) {
                    l2VarD = new n2(l2Var2.getType());
                }
            }
        }
        d3 d3VarB2 = l2Var.b();
        if (l2VarD == null && h0.b(type)) {
            ui5.a aVarZ0 = type.z0();
            s sVar = aVarZ0 instanceof s ? (s) aVarZ0 : null;
            if (!(sVar != null ? sVar.s0() : false)) {
                e0 e0VarA = h0.a(type);
                z0 z0Var = e0VarA.f291144e;
                int i17 = i16 + 1;
                l2 l2VarL2 = l(new n2(d3VarB2, z0Var), e2Var, i17);
                z0 z0Var2 = e0VarA.f291145f;
                l2 l2VarL3 = l(new n2(d3VarB2, z0Var2), e2Var, i17);
                return (l2VarL2.getType() == z0Var && l2VarL3.getType() == z0Var2) ? l2Var : new n2(l2VarL2.b(), r0.a(r2.a(l2VarL2.getType()), r2.a(l2VarL3.getType())));
            }
        }
        if (qi5.o.F(type) || s0.a(type)) {
            return l2Var;
        }
        if (l2VarD != null) {
            u2 u2VarC2 = c(d3VarB2, l2VarD.b());
            if (!(type.w0() instanceof xj5.b)) {
                int iOrdinal = u2VarC2.ordinal();
                if (iOrdinal == 1) {
                    return new n2(d3.f291136h, type.w0().h().p());
                }
                if (iOrdinal == 2) {
                    throw new t2("Out-projection in in-position");
                }
            }
            ui5.a aVarZ02 = type.z0();
            s sVar2 = aVarZ02 instanceof s ? (s) aVarZ02 : null;
            if (sVar2 == null || !sVar2.s0()) {
                sVar2 = null;
            }
            if (l2VarD.a()) {
                return l2VarD;
            }
            o0 o0VarV = sVar2 != null ? sVar2.v(l2VarD.getType()) : z2.j(l2VarD.getType(), type.x0());
            if (!type.getAnnotations().isEmpty()) {
                ui5.k kVarC = q2Var.c(type.getAnnotations());
                if (kVarC == null) {
                    a(33);
                    throw null;
                }
                if (kVarC.A(qi5.w.f337555z)) {
                    kVarC = new ui5.s(kVarC, new s2());
                }
                o0VarV = ok5.c.k(o0VarV, new ui5.r(o0VarV.getAnnotations(), kVarC));
            }
            if (u2VarC2 == u2.NO_CONFLICT) {
                d3VarB2 = b(d3VarB2, l2VarD.b());
            }
            return new n2(d3VarB2, o0VarV);
        }
        o0 type2 = l2Var.getType();
        d3 d3VarB3 = l2Var.b();
        if (type2.w0().i() instanceof ti5.e2) {
            return l2Var;
        }
        c3 c3VarZ0 = type2.z0();
        a aVar = c3VarZ0 instanceof a ? (a) c3VarZ0 : null;
        z0 z0Var3 = aVar != null ? aVar.f291111f : null;
        if (z0Var3 != null) {
            if ((q2Var instanceof i0) && q2Var.b()) {
                i0 i0Var = (i0) q2Var;
                v2Var = new v2(new i0(i0Var.f291164b, i0Var.f291165c, false));
            } else {
                v2Var = this;
            }
            o0VarK = v2Var.k(z0Var3, d3.f291134f);
        }
        o0 o0Var = o0VarK;
        List parameters = type2.w0().getParameters();
        List listU0 = type2.u0();
        ArrayList arrayList = new ArrayList(parameters.size());
        boolean z16 = false;
        for (int i18 = 0; i18 < parameters.size(); i18++) {
            ti5.e2 e2Var2 = (ti5.e2) parameters.get(i18);
            l2 l2Var3 = (l2) listU0.get(i18);
            l2 l2VarL4 = l(l2Var3, e2Var2, i16 + 1);
            int iOrdinal2 = c(e2Var2.r(), l2VarL4.b()).ordinal();
            if (iOrdinal2 != 0) {
                if (iOrdinal2 != 1) {
                    c16 = 2;
                    if (iOrdinal2 == 2) {
                    }
                } else {
                    c16 = 2;
                }
                l2VarL4 = z2.l(e2Var2);
            } else {
                c16 = 2;
                d3 d3VarR = e2Var2.r();
                d3 d3Var = d3.f291134f;
                if (d3VarR != d3Var && !l2VarL4.a()) {
                    l2VarL4 = new n2(d3Var, l2VarL4.getType());
                }
            }
            if (l2VarL4 != l2Var3) {
                z16 = true;
            }
            arrayList.add(l2VarL4);
        }
        List newArguments = !z16 ? listU0 : arrayList;
        ui5.k newAnnotations = q2Var.c(type2.getAnnotations());
        kotlin.jvm.internal.o.g(newArguments, "newArguments");
        kotlin.jvm.internal.o.g(newAnnotations, "newAnnotations");
        o0 o0VarC = r2.c(type2, newArguments, newAnnotations, null, 4, null);
        if ((o0VarC instanceof z0) && (o0Var instanceof z0)) {
            o0VarC = d1.c((z0) o0VarC, (z0) o0Var);
        }
        return new n2(d3VarB3, o0VarC);
    }
}
