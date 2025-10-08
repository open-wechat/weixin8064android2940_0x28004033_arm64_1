package wi5;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import kk5.c2;
import kk5.d3;
import kk5.q2;
import kk5.v2;
import kk5.z2;
import ti5.j2;
import ti5.x1;

/* loaded from: classes14.dex */
public class r0 extends s0 {

    /* renamed from: d */
    public final s0 f392407d;

    /* renamed from: e */
    public final v2 f392408e;

    /* renamed from: f */
    public v2 f392409f;

    /* renamed from: g */
    public List f392410g;

    /* renamed from: h */
    public List f392411h;

    /* renamed from: i */
    public c2 f392412i;

    public r0(s0 s0Var, v2 v2Var) {
        this.f392407d = s0Var;
        this.f392408e = v2Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:118:0x0051  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x0056  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x005b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static /* synthetic */ void i0(int r15) {
        /*
            Method dump skipped, instructions count: 318
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: wi5.r0.i0(int):void");
    }

    @Override // ti5.g
    public dk5.s A() {
        dk5.s sVarA = this.f392407d.A();
        if (sVarA != null) {
            return sVarA;
        }
        i0(28);
        throw null;
    }

    @Override // ti5.g
    public dk5.s B() {
        ak5.f.i(wj5.i.d(this.f392407d));
        dk5.s sVarN = N(lk5.k.f298619a);
        if (sVarN != null) {
            return sVarN;
        }
        i0(12);
        throw null;
    }

    @Override // ti5.m
    public Object D(ti5.o oVar, Object obj) {
        return oVar.e(this, obj);
    }

    @Override // ti5.g
    public dk5.s H(q2 q2Var) {
        if (q2Var == null) {
            i0(10);
            throw null;
        }
        ak5.f.i(wj5.i.d(this));
        dk5.s sVarV = v(q2Var, lk5.k.f298619a);
        if (sVarV != null) {
            return sVarV;
        }
        i0(11);
        throw null;
    }

    @Override // wi5.s0
    public dk5.s N(lk5.l lVar) {
        if (lVar == null) {
            i0(13);
            throw null;
        }
        dk5.s sVarN = this.f392407d.N(lVar);
        if (!this.f392408e.h()) {
            return new dk5.c0(sVarN, s0());
        }
        if (sVarN != null) {
            return sVarN;
        }
        i0(14);
        throw null;
    }

    @Override // ti5.g
    public ti5.r1 O() {
        throw new UnsupportedOperationException();
    }

    @Override // ti5.g
    public Collection P() {
        Collection<ti5.n0> collectionP = this.f392407d.P();
        ArrayList arrayList = new ArrayList(collectionP.size());
        for (ti5.n0 n0Var : collectionP) {
            i0 i0Var = (i0) ((j0) n0Var).M();
            i0Var.f392329e = ((r) n0Var).a();
            j0 j0Var = (j0) n0Var;
            i0Var.d(j0Var.f());
            i0Var.n(j0Var.getVisibility());
            i0Var.l(j0Var.j());
            i0Var.e(false);
            arrayList.add(((r) ((ti5.f) i0Var.build())).d(s0()));
        }
        return arrayList;
    }

    @Override // ti5.g
    public Collection R() {
        Collection collectionR = this.f392407d.R();
        if (collectionR != null) {
            return collectionR;
        }
        i0(31);
        throw null;
    }

    @Override // wi5.s0, ti5.g, ti5.m
    public ti5.g a() {
        ti5.g gVarA = this.f392407d.a();
        if (gVarA != null) {
            return gVarA;
        }
        i0(21);
        throw null;
    }

    @Override // ti5.g
    public j2 b0() {
        j2 j2VarB0 = this.f392407d.b0();
        if (j2VarB0 == null) {
            return null;
        }
        q0 q0Var = new q0(this);
        if (j2VarB0 instanceof ti5.o0) {
            ti5.o0 o0Var = (ti5.o0) j2VarB0;
            return new ti5.o0(o0Var.f364899a, (nk5.j) q0Var.invoke(o0Var.f364900b));
        }
        if (!(j2VarB0 instanceof ti5.w0)) {
            throw new oh5.j();
        }
        List<oh5.l> listB = j2VarB0.b();
        ArrayList arrayList = new ArrayList(ph5.d0.q(listB, 10));
        for (oh5.l lVar : listB) {
            arrayList.add(new oh5.l((sj5.g) lVar.f319907d, q0Var.invoke((nk5.j) lVar.f319908e)));
        }
        return new ti5.w0(arrayList);
    }

    @Override // ti5.a2
    public ti5.n d(v2 v2Var) {
        if (v2Var != null) {
            return v2Var.h() ? this : new r0(this, v2.f(v2Var.g(), s0().g()));
        }
        i0(23);
        throw null;
    }

    @Override // ti5.r0
    public boolean d0() {
        return this.f392407d.d0();
    }

    @Override // ti5.m
    public ti5.m e() {
        ti5.m mVarE = this.f392407d.e();
        if (mVarE != null) {
            return mVarE;
        }
        i0(22);
        throw null;
    }

    @Override // ti5.g
    public List e0() {
        List listEmptyList = Collections.emptyList();
        if (listEmptyList != null) {
            return listEmptyList;
        }
        i0(17);
        throw null;
    }

    @Override // ti5.g, ti5.r0
    public ti5.t0 f() {
        ti5.t0 t0VarF = this.f392407d.f();
        if (t0VarF != null) {
            return t0VarF;
        }
        i0(26);
        throw null;
    }

    @Override // ti5.g
    public boolean f0() {
        return this.f392407d.f0();
    }

    @Override // ti5.j
    public c2 g() {
        c2 c2VarG = this.f392407d.g();
        if (this.f392408e.h()) {
            if (c2VarG != null) {
                return c2VarG;
            }
            i0(0);
            throw null;
        }
        if (this.f392412i == null) {
            v2 v2VarS0 = s0();
            Collection collectionA = c2VarG.a();
            ArrayList arrayList = new ArrayList(collectionA.size());
            Iterator it = collectionA.iterator();
            while (it.hasNext()) {
                arrayList.add(v2VarS0.k((kk5.o0) it.next(), d3.f291134f));
            }
            this.f392412i = new kk5.q(this, this.f392410g, arrayList, jk5.u.f280825e);
        }
        c2 c2Var = this.f392412i;
        if (c2Var != null) {
            return c2Var;
        }
        i0(1);
        throw null;
    }

    @Override // ti5.g
    public boolean g0() {
        return this.f392407d.g0();
    }

    @Override // ui5.a
    public ui5.k getAnnotations() {
        ui5.k annotations = this.f392407d.getAnnotations();
        if (annotations != null) {
            return annotations;
        }
        i0(19);
        throw null;
    }

    @Override // ti5.x0
    public sj5.g getName() {
        sj5.g name = this.f392407d.getName();
        if (name != null) {
            return name;
        }
        i0(20);
        throw null;
    }

    @Override // ti5.p
    public x1 getSource() {
        return x1.f364928a;
    }

    @Override // ti5.g, ti5.q, ti5.r0
    public ti5.g0 getVisibility() {
        ti5.g0 visibility = this.f392407d.getVisibility();
        if (visibility != null) {
            return visibility;
        }
        i0(27);
        throw null;
    }

    @Override // ti5.r0
    public boolean isExternal() {
        return this.f392407d.isExternal();
    }

    @Override // ti5.g
    public boolean isInline() {
        return this.f392407d.isInline();
    }

    @Override // ti5.g
    public ti5.h j() {
        ti5.h hVarJ = this.f392407d.j();
        if (hVarJ != null) {
            return hVarJ;
        }
        i0(25);
        throw null;
    }

    @Override // ti5.g
    public boolean j0() {
        return this.f392407d.j0();
    }

    @Override // ti5.g, ti5.j
    public kk5.z0 k() {
        kk5.r1 r1VarB;
        List listE = z2.e(g().getParameters());
        ui5.k annotations = getAnnotations();
        kotlin.jvm.internal.o.g(annotations, "annotations");
        if (annotations.isEmpty()) {
            kk5.r1.f291205e.getClass();
            r1VarB = kk5.r1.f291206f;
        } else {
            r1VarB = kk5.r1.f291205e.b(ph5.b0.c(new kk5.o(annotations)));
        }
        return kk5.r0.f(r1VarB, g(), listE, false, B());
    }

    @Override // ti5.r0
    public boolean k0() {
        return this.f392407d.k0();
    }

    @Override // ti5.g, ti5.k
    public List l() {
        s0();
        List list = this.f392411h;
        if (list != null) {
            return list;
        }
        i0(30);
        throw null;
    }

    @Override // ti5.g
    public dk5.s m0() {
        dk5.s sVarM0 = this.f392407d.m0();
        if (sVarM0 != null) {
            return sVarM0;
        }
        i0(15);
        throw null;
    }

    @Override // ti5.k
    public boolean q() {
        return this.f392407d.q();
    }

    public final v2 s0() {
        if (this.f392409f == null) {
            v2 v2Var = this.f392408e;
            if (v2Var.h()) {
                this.f392409f = v2Var;
            } else {
                List parameters = this.f392407d.g().getParameters();
                this.f392410g = new ArrayList(parameters.size());
                this.f392409f = kk5.z.b(parameters, v2Var.g(), this, this.f392410g);
                this.f392411h = ph5.n0.S(this.f392410g, new p0(this));
            }
        }
        return this.f392409f;
    }

    @Override // ti5.g
    public ti5.f t() {
        return this.f392407d.t();
    }

    @Override // ti5.g
    public boolean t0() {
        return this.f392407d.t0();
    }

    @Override // wi5.s0
    public dk5.s v(q2 q2Var, lk5.l lVar) {
        if (q2Var == null) {
            i0(5);
            throw null;
        }
        if (lVar == null) {
            i0(6);
            throw null;
        }
        dk5.s sVarV = this.f392407d.v(q2Var, lVar);
        if (!this.f392408e.h()) {
            return new dk5.c0(sVarV, s0());
        }
        if (sVarV != null) {
            return sVarV;
        }
        i0(7);
        throw null;
    }
}
