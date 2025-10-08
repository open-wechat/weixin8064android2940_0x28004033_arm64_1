package mk5;

import dk5.s;
import jk5.u;
import kk5.q2;
import kk5.v2;
import kotlin.jvm.internal.o;
import ph5.o1;
import ph5.p0;
import ti5.f0;
import ti5.t0;
import ti5.v0;
import ti5.x1;
import wi5.r;
import wi5.t;

/* loaded from: classes14.dex */
public final class a extends t {
    /* JADX WARN: Illegal instructions before constructor call */
    public a(sj5.g name) {
        o.g(name, "name");
        m mVar = m.f305744a;
        mVar.getClass();
        v0 v0Var = m.f305745b;
        t0 t0Var = t0.f364911g;
        ti5.h hVar = ti5.h.f364884d;
        p0 p0Var = p0.f327427d;
        x1 x1Var = x1.f364928a;
        super(v0Var, name, t0Var, hVar, p0Var, x1Var, false, u.f280825e);
        int i16 = ui5.k.Z0;
        r rVar = new r(this, null, ui5.i.f373303a, true, ti5.c.DECLARATION, x1Var);
        rVar.G0(p0Var, f0.f364868d);
        i iVar = i.f305710i;
        String str = rVar.getName().f356877d;
        o.f(str, "toString(...)");
        s sVarB = m.b(iVar, str, "");
        l lVar = l.B;
        rVar.C0(new j(mVar.d(lVar, new String[0]), sVarB, lVar, p0Var, false, new String[0]));
        u0(sVarB, o1.a(rVar), rVar);
    }

    @Override // wi5.e, ti5.a2
    public ti5.n d(v2 substitutor) {
        o.g(substitutor, "substitutor");
        return this;
    }

    @Override // wi5.e
    /* renamed from: s0 */
    public ti5.g d(v2 substitutor) {
        o.g(substitutor, "substitutor");
        return this;
    }

    @Override // wi5.t
    public String toString() {
        String strH = getName().h();
        o.f(strH, "asString(...)");
        return strH;
    }

    @Override // wi5.e, wi5.s0
    public s v(q2 typeSubstitution, lk5.l kotlinTypeRefiner) {
        o.g(typeSubstitution, "typeSubstitution");
        o.g(kotlinTypeRefiner, "kotlinTypeRefiner");
        i iVar = i.f305710i;
        String str = getName().f356877d;
        o.f(str, "toString(...)");
        return m.b(iVar, str, typeSubstitution.toString());
    }
}
