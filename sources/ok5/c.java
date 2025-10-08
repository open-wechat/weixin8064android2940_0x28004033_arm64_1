package ok5;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kk5.b3;
import kk5.c2;
import kk5.c3;
import kk5.d3;
import kk5.e0;
import kk5.g1;
import kk5.l2;
import kk5.n2;
import kk5.o0;
import kk5.r0;
import kk5.r2;
import kk5.s1;
import kk5.z0;
import kk5.z2;
import kotlin.jvm.internal.o;
import lk5.v;
import ph5.d0;
import ph5.n0;
import ph5.u0;
import ph5.v0;
import ti5.e2;
import ti5.g;
import ti5.h;
import ti5.j;
import ti5.k;

/* loaded from: classes14.dex */
public abstract class c {
    public static final l2 a(o0 o0Var) {
        o.g(o0Var, "<this>");
        return new n2(o0Var);
    }

    public static final boolean b(o0 o0Var, c2 c2Var, Set set) {
        boolean zB;
        if (o.b(o0Var.w0(), c2Var)) {
            return true;
        }
        j jVarI = o0Var.w0().i();
        k kVar = jVarI instanceof k ? (k) jVarI : null;
        List listL = kVar != null ? kVar.l() : null;
        Iterable iterableW0 = n0.W0(o0Var.u0());
        if (!(iterableW0 instanceof Collection) || !((Collection) iterableW0).isEmpty()) {
            Iterator it = ((v0) iterableW0).iterator();
            while (it.hasNext()) {
                u0 u0Var = (u0) it.next();
                int i16 = u0Var.f327446a;
                l2 l2Var = (l2) u0Var.f327447b;
                e2 e2Var = listL != null ? (e2) n0.Y(listL, i16) : null;
                if (((e2Var == null || set == null || !set.contains(e2Var)) ? false : true) || l2Var.a()) {
                    zB = false;
                } else {
                    o0 type = l2Var.getType();
                    o.f(type, "getType(...)");
                    zB = b(type, c2Var, set);
                }
                if (zB) {
                    return true;
                }
            }
        }
        return false;
    }

    public static final l2 c(o0 type, d3 projectionKind, e2 e2Var) {
        o.g(type, "type");
        o.g(projectionKind, "projectionKind");
        if ((e2Var != null ? e2Var.r() : null) == projectionKind) {
            projectionKind = d3.f291134f;
        }
        return new n2(projectionKind, type);
    }

    public static final void d(o0 o0Var, o0 o0Var2, Set set, Set set2) {
        j jVarI = o0Var.w0().i();
        if (jVarI instanceof e2) {
            if (!o.b(o0Var.w0(), o0Var2.w0())) {
                set.add(jVarI);
                return;
            }
            for (o0 o0Var3 : ((e2) jVarI).getUpperBounds()) {
                o.d(o0Var3);
                d(o0Var3, o0Var2, set, set2);
            }
            return;
        }
        j jVarI2 = o0Var.w0().i();
        k kVar = jVarI2 instanceof k ? (k) jVarI2 : null;
        List listL = kVar != null ? kVar.l() : null;
        int i16 = 0;
        for (l2 l2Var : o0Var.u0()) {
            int i17 = i16 + 1;
            e2 e2Var = listL != null ? (e2) n0.Y(listL, i16) : null;
            if (!((e2Var == null || set2 == null || !set2.contains(e2Var)) ? false : true) && !l2Var.a() && !n0.M(set, l2Var.getType().w0().i()) && !o.b(l2Var.getType().w0(), o0Var2.w0())) {
                o0 type = l2Var.getType();
                o.f(type, "getType(...)");
                d(type, o0Var2, set, set2);
            }
            i16 = i17;
        }
    }

    public static final qi5.o e(o0 o0Var) {
        o.g(o0Var, "<this>");
        qi5.o oVarH = o0Var.w0().h();
        o.f(oVarH, "getBuiltIns(...)");
        return oVarH;
    }

    public static final o0 f(e2 e2Var) {
        Object obj;
        o.g(e2Var, "<this>");
        List upperBounds = e2Var.getUpperBounds();
        o.f(upperBounds, "getUpperBounds(...)");
        upperBounds.isEmpty();
        List upperBounds2 = e2Var.getUpperBounds();
        o.f(upperBounds2, "getUpperBounds(...)");
        Iterator it = upperBounds2.iterator();
        while (true) {
            obj = null;
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            j jVarI = ((o0) next).w0().i();
            g gVar = jVarI instanceof g ? (g) jVarI : null;
            boolean z16 = false;
            if (gVar != null && gVar.j() != h.f364885e && gVar.j() != h.f364888h) {
                z16 = true;
            }
            if (z16) {
                obj = next;
                break;
            }
        }
        o0 o0Var = (o0) obj;
        if (o0Var != null) {
            return o0Var;
        }
        List upperBounds3 = e2Var.getUpperBounds();
        o.f(upperBounds3, "getUpperBounds(...)");
        Object objV = n0.V(upperBounds3);
        o.f(objV, "first(...)");
        return (o0) objV;
    }

    public static final boolean g(e2 typeParameter, c2 c2Var, Set set) {
        o.g(typeParameter, "typeParameter");
        List<o0> upperBounds = typeParameter.getUpperBounds();
        o.f(upperBounds, "getUpperBounds(...)");
        if (upperBounds.isEmpty()) {
            return false;
        }
        for (o0 o0Var : upperBounds) {
            o.d(o0Var);
            if (b(o0Var, typeParameter.k().w0(), set) && (c2Var == null || o.b(o0Var.w0(), c2Var))) {
                return true;
            }
        }
        return false;
    }

    public static /* synthetic */ boolean h(e2 e2Var, c2 c2Var, Set set, int i16, Object obj) {
        if ((i16 & 2) != 0) {
            c2Var = null;
        }
        if ((i16 & 4) != 0) {
            set = null;
        }
        return g(e2Var, c2Var, set);
    }

    public static final boolean i(o0 o0Var, o0 superType) {
        o.g(o0Var, "<this>");
        o.g(superType, "superType");
        return ((v) lk5.g.f298616a).b(o0Var, superType);
    }

    public static final o0 j(o0 o0Var) {
        o.g(o0Var, "<this>");
        o0 o0VarI = z2.i(o0Var, true);
        o.f(o0VarI, "makeNullable(...)");
        return o0VarI;
    }

    public static final o0 k(o0 o0Var, ui5.k newAnnotations) {
        o.g(o0Var, "<this>");
        o.g(newAnnotations, "newAnnotations");
        return (o0Var.getAnnotations().isEmpty() && newAnnotations.isEmpty()) ? o0Var : o0Var.z0().C0(s1.a(o0Var.v0(), newAnnotations));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v11, types: [kk5.c3] */
    public static final o0 l(o0 o0Var) {
        z0 z0VarD;
        o.g(o0Var, "<this>");
        c3 c3VarZ0 = o0Var.z0();
        if (c3VarZ0 instanceof e0) {
            e0 e0Var = (e0) c3VarZ0;
            z0 z0VarD2 = e0Var.f291144e;
            if (!z0VarD2.w0().getParameters().isEmpty() && z0VarD2.w0().i() != null) {
                List parameters = z0VarD2.w0().getParameters();
                o.f(parameters, "getParameters(...)");
                ArrayList arrayList = new ArrayList(d0.q(parameters, 10));
                Iterator it = parameters.iterator();
                while (it.hasNext()) {
                    arrayList.add(new g1((e2) it.next()));
                }
                z0VarD2 = r2.d(z0VarD2, arrayList, null, 2, null);
            }
            z0 z0VarD3 = e0Var.f291145f;
            if (!z0VarD3.w0().getParameters().isEmpty() && z0VarD3.w0().i() != null) {
                List parameters2 = z0VarD3.w0().getParameters();
                o.f(parameters2, "getParameters(...)");
                ArrayList arrayList2 = new ArrayList(d0.q(parameters2, 10));
                Iterator it5 = parameters2.iterator();
                while (it5.hasNext()) {
                    arrayList2.add(new g1((e2) it5.next()));
                }
                z0VarD3 = r2.d(z0VarD3, arrayList2, null, 2, null);
            }
            z0VarD = r0.a(z0VarD2, z0VarD3);
        } else {
            if (!(c3VarZ0 instanceof z0)) {
                throw new oh5.j();
            }
            z0 z0Var = (z0) c3VarZ0;
            boolean zIsEmpty = z0Var.w0().getParameters().isEmpty();
            z0VarD = z0Var;
            if (!zIsEmpty) {
                j jVarI = z0Var.w0().i();
                z0VarD = z0Var;
                if (jVarI != null) {
                    List parameters3 = z0Var.w0().getParameters();
                    o.f(parameters3, "getParameters(...)");
                    ArrayList arrayList3 = new ArrayList(d0.q(parameters3, 10));
                    Iterator it6 = parameters3.iterator();
                    while (it6.hasNext()) {
                        arrayList3.add(new g1((e2) it6.next()));
                    }
                    z0VarD = r2.d(z0Var, arrayList3, null, 2, null);
                }
            }
        }
        return b3.b(z0VarD, c3VarZ0);
    }
}
