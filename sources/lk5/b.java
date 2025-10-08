package lk5;

import java.util.Collection;
import java.util.List;
import kk5.a2;
import kk5.c1;
import kk5.c2;
import kk5.c3;
import kk5.d1;
import kk5.d3;
import kk5.f2;
import kk5.l2;
import kk5.n0;
import kk5.o0;
import kk5.r0;
import kk5.s0;
import kk5.v2;
import kk5.z0;
import kk5.z2;
import kotlin.jvm.internal.i0;
import ti5.e2;
import ti5.t0;

/* loaded from: classes14.dex */
public abstract class b {
    public static boolean A(d dVar, nk5.i receiver, sj5.c fqName) {
        kotlin.jvm.internal.o.g(receiver, "$receiver");
        kotlin.jvm.internal.o.g(fqName, "fqName");
        if (receiver instanceof o0) {
            return ((o0) receiver).getAnnotations().A(fqName);
        }
        throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + receiver + ", " + i0.a(receiver.getClass())).toString());
    }

    public static boolean B(d dVar, nk5.n receiver, nk5.m mVar) {
        kotlin.jvm.internal.o.g(receiver, "$receiver");
        if (!(receiver instanceof e2)) {
            throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + receiver + ", " + i0.a(receiver.getClass())).toString());
        }
        if (mVar == null ? true : mVar instanceof c2) {
            return ok5.c.h((e2) receiver, (c2) mVar, null, 4, null);
        }
        throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + receiver + ", " + i0.a(receiver.getClass())).toString());
    }

    public static boolean C(d dVar, nk5.j a16, nk5.j b16) {
        kotlin.jvm.internal.o.g(a16, "a");
        kotlin.jvm.internal.o.g(b16, "b");
        if (!(a16 instanceof z0)) {
            throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + a16 + ", " + i0.a(a16.getClass())).toString());
        }
        if (b16 instanceof z0) {
            return ((z0) a16).u0() == ((z0) b16).u0();
        }
        throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + b16 + ", " + i0.a(b16.getClass())).toString());
    }

    public static boolean D(d dVar, nk5.m receiver) {
        kotlin.jvm.internal.o.g(receiver, "$receiver");
        if (receiver instanceof c2) {
            return qi5.o.K((c2) receiver, qi5.w.f337528b);
        }
        throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + receiver + ", " + i0.a(receiver.getClass())).toString());
    }

    public static boolean E(d dVar, nk5.m receiver) {
        kotlin.jvm.internal.o.g(receiver, "$receiver");
        if (receiver instanceof c2) {
            return ((c2) receiver).i() instanceof ti5.g;
        }
        throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + receiver + ", " + i0.a(receiver.getClass())).toString());
    }

    public static boolean F(d dVar, nk5.m receiver) {
        kotlin.jvm.internal.o.g(receiver, "$receiver");
        if (receiver instanceof c2) {
            ti5.j jVarI = ((c2) receiver).i();
            ti5.g gVar = jVarI instanceof ti5.g ? (ti5.g) jVarI : null;
            if (gVar == null) {
                return false;
            }
            return (!(gVar.f() == t0.f364909e && gVar.j() != ti5.h.f364886f) || gVar.j() == ti5.h.f364887g || gVar.j() == ti5.h.f364888h) ? false : true;
        }
        throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + receiver + ", " + i0.a(receiver.getClass())).toString());
    }

    public static boolean G(d dVar, nk5.m receiver) {
        kotlin.jvm.internal.o.g(receiver, "$receiver");
        if (receiver instanceof c2) {
            return ((c2) receiver).j();
        }
        throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + receiver + ", " + i0.a(receiver.getClass())).toString());
    }

    public static boolean H(d dVar, nk5.i receiver) {
        kotlin.jvm.internal.o.g(receiver, "$receiver");
        if (receiver instanceof o0) {
            return s0.a((o0) receiver);
        }
        throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + receiver + ", " + i0.a(receiver.getClass())).toString());
    }

    public static boolean I(d dVar, nk5.m receiver) {
        kotlin.jvm.internal.o.g(receiver, "$receiver");
        if (receiver instanceof c2) {
            ti5.j jVarI = ((c2) receiver).i();
            ti5.g gVar = jVarI instanceof ti5.g ? (ti5.g) jVarI : null;
            return (gVar != null ? gVar.b0() : null) instanceof ti5.o0;
        }
        throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + receiver + ", " + i0.a(receiver.getClass())).toString());
    }

    public static boolean J(d dVar, nk5.m receiver) {
        kotlin.jvm.internal.o.g(receiver, "$receiver");
        if (receiver instanceof c2) {
            return receiver instanceof yj5.s;
        }
        throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + receiver + ", " + i0.a(receiver.getClass())).toString());
    }

    public static boolean K(d dVar, nk5.m receiver) {
        kotlin.jvm.internal.o.g(receiver, "$receiver");
        if (receiver instanceof c2) {
            return receiver instanceof n0;
        }
        throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + receiver + ", " + i0.a(receiver.getClass())).toString());
    }

    public static boolean L(d dVar, nk5.j receiver) {
        kotlin.jvm.internal.o.g(receiver, "$receiver");
        if (receiver instanceof z0) {
            return ((z0) receiver).x0();
        }
        throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + receiver + ", " + i0.a(receiver.getClass())).toString());
    }

    public static boolean M(d dVar, nk5.m receiver) {
        kotlin.jvm.internal.o.g(receiver, "$receiver");
        if (receiver instanceof c2) {
            return qi5.o.K((c2) receiver, qi5.w.f337530c);
        }
        throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + receiver + ", " + i0.a(receiver.getClass())).toString());
    }

    public static boolean N(d dVar, nk5.i receiver) {
        kotlin.jvm.internal.o.g(receiver, "$receiver");
        if (receiver instanceof o0) {
            return z2.f((o0) receiver);
        }
        throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + receiver + ", " + i0.a(receiver.getClass())).toString());
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static boolean O(d dVar, nk5.j receiver) {
        kotlin.jvm.internal.o.g(receiver, "$receiver");
        if (receiver instanceof o0) {
            return qi5.o.H((o0) receiver);
        }
        throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + receiver + ", " + i0.a(receiver.getClass())).toString());
    }

    public static boolean P(d dVar, nk5.d receiver) {
        kotlin.jvm.internal.o.g(receiver, "$receiver");
        if (receiver instanceof n) {
            return ((n) receiver).f298626m;
        }
        throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + receiver + ", " + i0.a(receiver.getClass())).toString());
    }

    public static boolean Q(d dVar, nk5.l receiver) {
        kotlin.jvm.internal.o.g(receiver, "$receiver");
        if (receiver instanceof l2) {
            return ((l2) receiver).a();
        }
        throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + receiver + ", " + i0.a(receiver.getClass())).toString());
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static boolean R(d dVar, nk5.j receiver) {
        kotlin.jvm.internal.o.g(receiver, "$receiver");
        if (receiver instanceof z0) {
            o0 o0Var = (o0) receiver;
            if (!(o0Var instanceof kk5.v)) {
                return false;
            }
            return false;
        }
        throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + receiver + ", " + i0.a(receiver.getClass())).toString());
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static boolean S(d dVar, nk5.j receiver) {
        kotlin.jvm.internal.o.g(receiver, "$receiver");
        if (receiver instanceof z0) {
            o0 o0Var = (o0) receiver;
            if (!(o0Var instanceof kk5.v)) {
                return false;
            }
            return false;
        }
        throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + receiver + ", " + i0.a(receiver.getClass())).toString());
    }

    public static boolean T(d dVar, nk5.m receiver) {
        kotlin.jvm.internal.o.g(receiver, "$receiver");
        if (receiver instanceof c2) {
            ti5.j jVarI = ((c2) receiver).i();
            return jVarI != null && qi5.o.L(jVarI);
        }
        throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + receiver + ", " + i0.a(receiver.getClass())).toString());
    }

    public static nk5.j U(d dVar, nk5.g receiver) {
        kotlin.jvm.internal.o.g(receiver, "$receiver");
        if (receiver instanceof kk5.e0) {
            return ((kk5.e0) receiver).f291144e;
        }
        throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + receiver + ", " + i0.a(receiver.getClass())).toString());
    }

    public static nk5.i V(d dVar, nk5.d receiver) {
        kotlin.jvm.internal.o.g(receiver, "$receiver");
        if (receiver instanceof n) {
            return ((n) receiver).f298623g;
        }
        throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + receiver + ", " + i0.a(receiver.getClass())).toString());
    }

    public static nk5.i W(d dVar, nk5.i receiver) {
        kotlin.jvm.internal.o.g(receiver, "$receiver");
        if (receiver instanceof c3) {
            return d1.a((c3) receiver, false);
        }
        throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + receiver + ", " + i0.a(receiver.getClass())).toString());
    }

    public static nk5.j X(d dVar, nk5.e receiver) {
        kotlin.jvm.internal.o.g(receiver, "$receiver");
        if (receiver instanceof kk5.v) {
            return ((kk5.v) receiver).f291219e;
        }
        throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + receiver + ", " + i0.a(receiver.getClass())).toString());
    }

    public static int Y(d dVar, nk5.m receiver) {
        kotlin.jvm.internal.o.g(receiver, "$receiver");
        if (receiver instanceof c2) {
            return ((c2) receiver).getParameters().size();
        }
        throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + receiver + ", " + i0.a(receiver.getClass())).toString());
    }

    public static Collection Z(d dVar, nk5.j receiver) {
        kotlin.jvm.internal.o.g(receiver, "$receiver");
        nk5.m mVarX = dVar.x(receiver);
        if (mVarX instanceof yj5.s) {
            return ((yj5.s) mVarX).f437468c;
        }
        throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + receiver + ", " + i0.a(receiver.getClass())).toString());
    }

    public static boolean a(d dVar, nk5.m c16, nk5.m c26) {
        kotlin.jvm.internal.o.g(c16, "c1");
        kotlin.jvm.internal.o.g(c26, "c2");
        if (!(c16 instanceof c2)) {
            throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + c16 + ", " + i0.a(c16.getClass())).toString());
        }
        if (c26 instanceof c2) {
            return kotlin.jvm.internal.o.b(c16, c26);
        }
        throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + c26 + ", " + i0.a(c26.getClass())).toString());
    }

    public static nk5.l a0(d dVar, nk5.c receiver) {
        kotlin.jvm.internal.o.g(receiver, "$receiver");
        if (receiver instanceof s) {
            return ((s) receiver).f298632a;
        }
        throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + receiver + ", " + i0.a(receiver.getClass())).toString());
    }

    public static int b(d dVar, nk5.i receiver) {
        kotlin.jvm.internal.o.g(receiver, "$receiver");
        if (receiver instanceof o0) {
            return ((o0) receiver).u0().size();
        }
        throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + receiver + ", " + i0.a(receiver.getClass())).toString());
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static a2 b0(d dVar, nk5.j type) {
        kotlin.jvm.internal.o.g(type, "type");
        if (type instanceof z0) {
            return new c(dVar, v2.e(f2.f291152b.a((o0) type)));
        }
        throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + type + ", " + i0.a(type.getClass())).toString());
    }

    public static nk5.k c(d dVar, nk5.j receiver) {
        kotlin.jvm.internal.o.g(receiver, "$receiver");
        if (receiver instanceof z0) {
            return (nk5.k) receiver;
        }
        throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + receiver + ", " + i0.a(receiver.getClass())).toString());
    }

    public static Collection c0(d dVar, nk5.m receiver) {
        kotlin.jvm.internal.o.g(receiver, "$receiver");
        if (receiver instanceof c2) {
            Collection collectionA = ((c2) receiver).a();
            kotlin.jvm.internal.o.f(collectionA, "getSupertypes(...)");
            return collectionA;
        }
        throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + receiver + ", " + i0.a(receiver.getClass())).toString());
    }

    public static nk5.d d(d dVar, nk5.j receiver) {
        kotlin.jvm.internal.o.g(receiver, "$receiver");
        if (receiver instanceof z0) {
            if (receiver instanceof c1) {
                return dVar.k0(((c1) receiver).f291129e);
            }
            if (receiver instanceof n) {
                return (n) receiver;
            }
            return null;
        }
        throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + receiver + ", " + i0.a(receiver.getClass())).toString());
    }

    public static nk5.c d0(d dVar, nk5.d receiver) {
        kotlin.jvm.internal.o.g(receiver, "$receiver");
        if (receiver instanceof n) {
            return ((n) receiver).f298622f;
        }
        throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + receiver + ", " + i0.a(receiver.getClass())).toString());
    }

    public static nk5.e e(d dVar, nk5.j receiver) {
        kotlin.jvm.internal.o.g(receiver, "$receiver");
        if (receiver instanceof z0) {
            if (receiver instanceof kk5.v) {
                return (kk5.v) receiver;
            }
            return null;
        }
        throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + receiver + ", " + i0.a(receiver.getClass())).toString());
    }

    public static nk5.m e0(d dVar, nk5.j receiver) {
        kotlin.jvm.internal.o.g(receiver, "$receiver");
        if (receiver instanceof z0) {
            return ((z0) receiver).w0();
        }
        throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + receiver + ", " + i0.a(receiver.getClass())).toString());
    }

    public static nk5.f f(d dVar, nk5.g receiver) {
        kotlin.jvm.internal.o.g(receiver, "$receiver");
        if (receiver instanceof kk5.e0) {
            return null;
        }
        throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + receiver + ", " + i0.a(receiver.getClass())).toString());
    }

    public static nk5.j f0(d dVar, nk5.g receiver) {
        kotlin.jvm.internal.o.g(receiver, "$receiver");
        if (receiver instanceof kk5.e0) {
            return ((kk5.e0) receiver).f291145f;
        }
        throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + receiver + ", " + i0.a(receiver.getClass())).toString());
    }

    public static nk5.g g(d dVar, nk5.i receiver) {
        kotlin.jvm.internal.o.g(receiver, "$receiver");
        if (receiver instanceof o0) {
            c3 c3VarZ0 = ((o0) receiver).z0();
            if (c3VarZ0 instanceof kk5.e0) {
                return (kk5.e0) c3VarZ0;
            }
            return null;
        }
        throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + receiver + ", " + i0.a(receiver.getClass())).toString());
    }

    public static nk5.i g0(d dVar, nk5.i receiver, boolean z16) {
        kotlin.jvm.internal.o.g(receiver, "$receiver");
        if (receiver instanceof nk5.j) {
            return dVar.a0((nk5.j) receiver, z16);
        }
        if (!(receiver instanceof nk5.g)) {
            throw new IllegalStateException("sealed".toString());
        }
        nk5.g gVar = (nk5.g) receiver;
        return dVar.r(dVar.a0(dVar.b(gVar), z16), dVar.a0(dVar.V(gVar), z16));
    }

    public static nk5.j h(d dVar, nk5.i receiver) {
        kotlin.jvm.internal.o.g(receiver, "$receiver");
        if (receiver instanceof o0) {
            c3 c3VarZ0 = ((o0) receiver).z0();
            if (c3VarZ0 instanceof z0) {
                return (z0) c3VarZ0;
            }
            return null;
        }
        throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + receiver + ", " + i0.a(receiver.getClass())).toString());
    }

    public static nk5.j h0(d dVar, nk5.j receiver, boolean z16) {
        kotlin.jvm.internal.o.g(receiver, "$receiver");
        if (receiver instanceof z0) {
            return ((z0) receiver).A0(z16);
        }
        throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + receiver + ", " + i0.a(receiver.getClass())).toString());
    }

    public static nk5.l i(d dVar, nk5.i receiver) {
        kotlin.jvm.internal.o.g(receiver, "$receiver");
        if (receiver instanceof o0) {
            return ok5.c.a((o0) receiver);
        }
        throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + receiver + ", " + i0.a(receiver.getClass())).toString());
    }

    /* JADX WARN: Removed duplicated region for block: B:93:0x005d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static nk5.j j(lk5.d r21, nk5.j r22, nk5.b r23) {
        /*
            Method dump skipped, instructions count: 457
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: lk5.b.j(lk5.d, nk5.j, nk5.b):nk5.j");
    }

    public static nk5.b k(d dVar, nk5.d receiver) {
        kotlin.jvm.internal.o.g(receiver, "$receiver");
        if (receiver instanceof n) {
            return ((n) receiver).f298621e;
        }
        throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + receiver + ", " + i0.a(receiver.getClass())).toString());
    }

    public static nk5.i l(d dVar, nk5.j lowerBound, nk5.j upperBound) {
        kotlin.jvm.internal.o.g(lowerBound, "lowerBound");
        kotlin.jvm.internal.o.g(upperBound, "upperBound");
        if (!(lowerBound instanceof z0)) {
            throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + dVar + ", " + i0.a(dVar.getClass())).toString());
        }
        if (upperBound instanceof z0) {
            return r0.a((z0) lowerBound, (z0) upperBound);
        }
        throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + dVar + ", " + i0.a(dVar.getClass())).toString());
    }

    public static nk5.l m(d dVar, nk5.i receiver, int i16) {
        kotlin.jvm.internal.o.g(receiver, "$receiver");
        if (receiver instanceof o0) {
            return (nk5.l) ((o0) receiver).u0().get(i16);
        }
        throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + receiver + ", " + i0.a(receiver.getClass())).toString());
    }

    public static List n(d dVar, nk5.i receiver) {
        kotlin.jvm.internal.o.g(receiver, "$receiver");
        if (receiver instanceof o0) {
            return ((o0) receiver).u0();
        }
        throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + receiver + ", " + i0.a(receiver.getClass())).toString());
    }

    public static sj5.e o(d dVar, nk5.m receiver) {
        kotlin.jvm.internal.o.g(receiver, "$receiver");
        if (receiver instanceof c2) {
            ti5.j jVarI = ((c2) receiver).i();
            kotlin.jvm.internal.o.e(jVarI, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.ClassDescriptor");
            return ak5.f.h((ti5.g) jVarI);
        }
        throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + receiver + ", " + i0.a(receiver.getClass())).toString());
    }

    public static nk5.n p(d dVar, nk5.m receiver, int i16) {
        kotlin.jvm.internal.o.g(receiver, "$receiver");
        if (receiver instanceof c2) {
            Object obj = ((c2) receiver).getParameters().get(i16);
            kotlin.jvm.internal.o.f(obj, "get(...)");
            return (nk5.n) obj;
        }
        throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + receiver + ", " + i0.a(receiver.getClass())).toString());
    }

    public static List q(d dVar, nk5.m receiver) {
        kotlin.jvm.internal.o.g(receiver, "$receiver");
        if (receiver instanceof c2) {
            List parameters = ((c2) receiver).getParameters();
            kotlin.jvm.internal.o.f(parameters, "getParameters(...)");
            return parameters;
        }
        throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + receiver + ", " + i0.a(receiver.getClass())).toString());
    }

    public static qi5.r r(d dVar, nk5.m receiver) {
        kotlin.jvm.internal.o.g(receiver, "$receiver");
        if (receiver instanceof c2) {
            ti5.j jVarI = ((c2) receiver).i();
            kotlin.jvm.internal.o.e(jVarI, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.ClassDescriptor");
            return qi5.o.s((ti5.g) jVarI);
        }
        throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + receiver + ", " + i0.a(receiver.getClass())).toString());
    }

    public static qi5.r s(d dVar, nk5.m receiver) {
        kotlin.jvm.internal.o.g(receiver, "$receiver");
        if (receiver instanceof c2) {
            ti5.j jVarI = ((c2) receiver).i();
            kotlin.jvm.internal.o.e(jVarI, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.ClassDescriptor");
            return qi5.o.u((ti5.g) jVarI);
        }
        throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + receiver + ", " + i0.a(receiver.getClass())).toString());
    }

    public static nk5.i t(d dVar, nk5.n receiver) {
        kotlin.jvm.internal.o.g(receiver, "$receiver");
        if (receiver instanceof e2) {
            return ok5.c.f((e2) receiver);
        }
        throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + receiver + ", " + i0.a(receiver.getClass())).toString());
    }

    public static nk5.i u(d dVar, nk5.l receiver) {
        kotlin.jvm.internal.o.g(receiver, "$receiver");
        if (receiver instanceof l2) {
            return ((l2) receiver).getType().z0();
        }
        throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + receiver + ", " + i0.a(receiver.getClass())).toString());
    }

    public static nk5.n v(d dVar, nk5.m receiver) {
        kotlin.jvm.internal.o.g(receiver, "$receiver");
        if (receiver instanceof c2) {
            ti5.j jVarI = ((c2) receiver).i();
            if (jVarI instanceof e2) {
                return (e2) jVarI;
            }
            return null;
        }
        throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + receiver + ", " + i0.a(receiver.getClass())).toString());
    }

    public static nk5.i w(d dVar, nk5.i receiver) {
        kotlin.jvm.internal.o.g(receiver, "$receiver");
        if (receiver instanceof o0) {
            return wj5.m.h((o0) receiver);
        }
        throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + receiver + ", " + i0.a(receiver.getClass())).toString());
    }

    public static List x(d dVar, nk5.n receiver) {
        kotlin.jvm.internal.o.g(receiver, "$receiver");
        if (receiver instanceof e2) {
            List upperBounds = ((e2) receiver).getUpperBounds();
            kotlin.jvm.internal.o.f(upperBounds, "getUpperBounds(...)");
            return upperBounds;
        }
        throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + receiver + ", " + i0.a(receiver.getClass())).toString());
    }

    public static nk5.r y(d dVar, nk5.l receiver) {
        kotlin.jvm.internal.o.g(receiver, "$receiver");
        if (receiver instanceof l2) {
            d3 d3VarB = ((l2) receiver).b();
            kotlin.jvm.internal.o.f(d3VarB, "getProjectionKind(...)");
            return nk5.p.a(d3VarB);
        }
        throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + receiver + ", " + i0.a(receiver.getClass())).toString());
    }

    public static nk5.r z(d dVar, nk5.n receiver) {
        kotlin.jvm.internal.o.g(receiver, "$receiver");
        if (receiver instanceof e2) {
            d3 d3VarR = ((e2) receiver).r();
            kotlin.jvm.internal.o.f(d3VarR, "getVariance(...)");
            return nk5.p.a(d3VarR);
        }
        throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + receiver + ", " + i0.a(receiver.getClass())).toString());
    }
}
