package kk5;

import java.util.List;

/* loaded from: classes14.dex */
public final class r0 {
    public static final c3 a(z0 lowerBound, z0 upperBound) {
        kotlin.jvm.internal.o.g(lowerBound, "lowerBound");
        kotlin.jvm.internal.o.g(upperBound, "upperBound");
        return kotlin.jvm.internal.o.b(lowerBound, upperBound) ? lowerBound : new f0(lowerBound, upperBound);
    }

    public static final z0 b(r1 attributes, yj5.s constructor, boolean z16) {
        kotlin.jvm.internal.o.g(attributes, "attributes");
        kotlin.jvm.internal.o.g(constructor, "constructor");
        return f(attributes, constructor, ph5.p0.f327427d, z16, mk5.m.a(mk5.i.f305707f, true, "unknown integer literal type"));
    }

    public static final z0 c(r1 attributes, ti5.g descriptor, List arguments) {
        kotlin.jvm.internal.o.g(attributes, "attributes");
        kotlin.jvm.internal.o.g(descriptor, "descriptor");
        kotlin.jvm.internal.o.g(arguments, "arguments");
        c2 c2VarG = descriptor.g();
        kotlin.jvm.internal.o.f(c2VarG, "getTypeConstructor(...)");
        return d(attributes, c2VarG, arguments, false, null);
    }

    public static final z0 d(r1 attributes, c2 constructor, List arguments, boolean z16, lk5.l lVar) {
        dk5.s sVarA;
        wi5.s0 s0Var;
        kotlin.jvm.internal.o.g(attributes, "attributes");
        kotlin.jvm.internal.o.g(constructor, "constructor");
        kotlin.jvm.internal.o.g(arguments, "arguments");
        if (attributes.isEmpty() && arguments.isEmpty() && !z16 && constructor.i() != null) {
            ti5.j jVarI = constructor.i();
            kotlin.jvm.internal.o.d(jVarI);
            z0 z0VarK = jVarI.k();
            kotlin.jvm.internal.o.f(z0VarK, "getDefaultType(...)");
            return z0VarK;
        }
        ti5.j jVarI2 = constructor.i();
        if (jVarI2 instanceof ti5.e2) {
            sVarA = ((ti5.e2) jVarI2).k().U();
        } else if (jVarI2 instanceof ti5.g) {
            if (lVar == null) {
                ak5.f.i(ak5.f.j(jVarI2));
                lVar = lk5.k.f298619a;
            }
            if (arguments.isEmpty()) {
                ti5.g gVar = (ti5.g) jVarI2;
                kotlin.jvm.internal.o.g(gVar, "<this>");
                s0Var = gVar instanceof wi5.s0 ? (wi5.s0) gVar : null;
                if (s0Var == null || (sVarA = s0Var.N(lVar)) == null) {
                    sVarA = gVar.B();
                    kotlin.jvm.internal.o.f(sVarA, "getUnsubstitutedMemberScope(...)");
                }
            } else {
                ti5.g gVar2 = (ti5.g) jVarI2;
                q2 q2VarB = f2.f291152b.b(constructor, arguments);
                kotlin.jvm.internal.o.g(gVar2, "<this>");
                s0Var = gVar2 instanceof wi5.s0 ? (wi5.s0) gVar2 : null;
                if (s0Var == null || (sVarA = s0Var.v(q2VarB, lVar)) == null) {
                    sVarA = gVar2.H(q2VarB);
                    kotlin.jvm.internal.o.f(sVarA, "getMemberScope(...)");
                }
            }
        } else if (jVarI2 instanceof ti5.d2) {
            mk5.i iVar = mk5.i.f305708g;
            String str = ((wi5.v) ((ti5.d2) jVarI2)).getName().f356877d;
            kotlin.jvm.internal.o.f(str, "toString(...)");
            sVarA = mk5.m.a(iVar, true, str);
        } else {
            if (!(constructor instanceof n0)) {
                throw new IllegalStateException("Unsupported classifier: " + jVarI2 + " for constructor: " + constructor);
            }
            sVarA = dk5.h0.f212224c.a("member scope for intersection type", ((n0) constructor).f291189b);
        }
        return g(attributes, constructor, arguments, z16, sVarA, new p0(constructor, arguments, attributes, z16));
    }

    public static /* synthetic */ z0 e(r1 r1Var, c2 c2Var, List list, boolean z16, lk5.l lVar, int i16, Object obj) {
        if ((i16 & 16) != 0) {
            lVar = null;
        }
        return d(r1Var, c2Var, list, z16, lVar);
    }

    public static final z0 f(r1 attributes, c2 constructor, List arguments, boolean z16, dk5.s memberScope) {
        kotlin.jvm.internal.o.g(attributes, "attributes");
        kotlin.jvm.internal.o.g(constructor, "constructor");
        kotlin.jvm.internal.o.g(arguments, "arguments");
        kotlin.jvm.internal.o.g(memberScope, "memberScope");
        a1 a1Var = new a1(constructor, arguments, z16, memberScope, new q0(constructor, arguments, attributes, z16, memberScope));
        return attributes.isEmpty() ? a1Var : new b1(a1Var, attributes);
    }

    public static final z0 g(r1 attributes, c2 constructor, List arguments, boolean z16, dk5.s memberScope, di5.l refinedTypeFactory) {
        kotlin.jvm.internal.o.g(attributes, "attributes");
        kotlin.jvm.internal.o.g(constructor, "constructor");
        kotlin.jvm.internal.o.g(arguments, "arguments");
        kotlin.jvm.internal.o.g(memberScope, "memberScope");
        kotlin.jvm.internal.o.g(refinedTypeFactory, "refinedTypeFactory");
        a1 a1Var = new a1(constructor, arguments, z16, memberScope, refinedTypeFactory);
        return attributes.isEmpty() ? a1Var : new b1(a1Var, attributes);
    }
}
