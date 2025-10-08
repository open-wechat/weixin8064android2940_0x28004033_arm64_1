package ak5;

import di5.l;
import kotlin.jvm.internal.h0;
import kotlin.jvm.internal.o;
import ph5.b0;
import sj5.g;
import ti5.d1;
import ti5.j;
import ti5.k;
import ti5.l2;
import ti5.m;
import ti5.n1;
import ti5.o1;
import ti5.v0;
import tk5.h;
import vk5.v;
import wi5.z0;
import wj5.i;

/* loaded from: classes14.dex */
public abstract class f {

    /* renamed from: a */
    public static final /* synthetic */ int f4105a = 0;

    static {
        g.k("value");
    }

    public static final boolean a(l2 l2Var) {
        o.g(l2Var, "<this>");
        Boolean boolD = h.d(b0.c(l2Var), a.f4099a, c.f4101d);
        o.f(boolD, "ifAny(...)");
        return boolD.booleanValue();
    }

    public static ti5.d b(ti5.d dVar, boolean z16, l predicate, int i16, Object obj) {
        if ((i16 & 1) != 0) {
            z16 = false;
        }
        o.g(dVar, "<this>");
        o.g(predicate, "predicate");
        return (ti5.d) h.b(b0.c(dVar), new b(z16), new d(new h0(), predicate));
    }

    public static final sj5.c c(m mVar) {
        o.g(mVar, "<this>");
        sj5.e eVarH = h(mVar);
        if (!eVarH.e()) {
            eVarH = null;
        }
        if (eVarH != null) {
            return eVarH.h();
        }
        return null;
    }

    public static final ti5.g d(ui5.c cVar) {
        o.g(cVar, "<this>");
        j jVarI = cVar.getType().w0().i();
        if (jVarI instanceof ti5.g) {
            return (ti5.g) jVarI;
        }
        return null;
    }

    public static final qi5.o e(m mVar) {
        o.g(mVar, "<this>");
        return j(mVar).h();
    }

    public static final sj5.b f(j jVar) {
        m mVarE;
        sj5.b bVarF;
        if (jVar == null || (mVarE = jVar.e()) == null) {
            return null;
        }
        if (mVarE instanceof d1) {
            return new sj5.b(((z0) ((d1) mVarE)).f392461h, jVar.getName());
        }
        if (!(mVarE instanceof k) || (bVarF = f((j) mVarE)) == null) {
            return null;
        }
        return bVarF.d(jVar.getName());
    }

    public static final sj5.c g(m mVar) {
        o.g(mVar, "<this>");
        sj5.c cVarH = i.h(mVar);
        if (cVarH == null) {
            cVarH = i.g(mVar.e()).b(mVar.getName()).h();
        }
        if (cVarH != null) {
            return cVarH;
        }
        i.a(4);
        throw null;
    }

    public static final sj5.e h(m mVar) {
        o.g(mVar, "<this>");
        sj5.e eVarG = i.g(mVar);
        o.f(eVarG, "getFqName(...)");
        return eVarG;
    }

    public static final lk5.l i(v0 v0Var) {
        o.g(v0Var, "<this>");
        s.e.a(v0Var.o(lk5.m.f298620a));
        return lk5.k.f298619a;
    }

    public static final v0 j(m mVar) {
        o.g(mVar, "<this>");
        v0 v0VarD = i.d(mVar);
        o.f(v0VarD, "getContainingModule(...)");
        return v0VarD;
    }

    public static final vk5.l k(m mVar) {
        o.g(mVar, "<this>");
        vk5.l lVarE = v.e(mVar, e.f4104d);
        return lVarE instanceof vk5.d ? ((vk5.d) lVarE).a(1) : new vk5.c(lVarE, 1);
    }

    public static final ti5.d l(ti5.d dVar) {
        o.g(dVar, "<this>");
        if (!(dVar instanceof n1)) {
            return dVar;
        }
        o1 o1VarS0 = ((wi5.d1) ((n1) dVar)).s0();
        o.f(o1VarS0, "getCorrespondingProperty(...)");
        return o1VarS0;
    }
}
