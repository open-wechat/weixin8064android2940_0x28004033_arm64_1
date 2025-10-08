package ik5;

import gk5.b1;
import gk5.v0;
import gk5.y0;
import gk5.z0;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kk5.c2;
import nj5.g2;
import nj5.h2;
import nj5.l1;
import nj5.v1;
import ti5.j2;
import ti5.r1;
import ti5.t0;
import ti5.u1;
import ti5.x1;
import wi5.i1;

/* loaded from: classes14.dex */
public final class x extends wi5.e implements ti5.m {
    public final jk5.y A;
    public final v0 B;
    public final ui5.k C;

    /* renamed from: h */
    public final nj5.o f270767h;

    /* renamed from: i */
    public final pj5.a f270768i;

    /* renamed from: m */
    public final x1 f270769m;

    /* renamed from: n */
    public final sj5.b f270770n;

    /* renamed from: o */
    public final t0 f270771o;

    /* renamed from: p */
    public final ti5.g0 f270772p;

    /* renamed from: q */
    public final ti5.h f270773q;

    /* renamed from: r */
    public final gk5.t f270774r;

    /* renamed from: s */
    public final dk5.t f270775s;

    /* renamed from: t */
    public final j f270776t;

    /* renamed from: u */
    public final u1 f270777u;

    /* renamed from: v */
    public final n f270778v;

    /* renamed from: w */
    public final ti5.m f270779w;

    /* renamed from: x */
    public final jk5.y f270780x;

    /* renamed from: y */
    public final jk5.x f270781y;

    /* renamed from: z */
    public final jk5.x f270782z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x(gk5.t outerContext, nj5.o classProto, pj5.g nameResolver, pj5.a metadataVersion, x1 sourceElement) {
        ti5.h hVar;
        dk5.t zVar;
        super(outerContext.f248040a.f248008a, gk5.t0.a(nameResolver, classProto.f312217h).j());
        kotlin.jvm.internal.o.g(outerContext, "outerContext");
        kotlin.jvm.internal.o.g(classProto, "classProto");
        kotlin.jvm.internal.o.g(nameResolver, "nameResolver");
        kotlin.jvm.internal.o.g(metadataVersion, "metadataVersion");
        kotlin.jvm.internal.o.g(sourceElement, "sourceElement");
        this.f270767h = classProto;
        this.f270768i = metadataVersion;
        this.f270769m = sourceElement;
        this.f270770n = gk5.t0.a(nameResolver, classProto.f312217h);
        z0 z0Var = z0.f248074a;
        this.f270771o = z0Var.a((nj5.l0) pj5.f.f327808e.c(classProto.f312216g));
        this.f270772p = b1.a(z0Var, (h2) pj5.f.f327807d.c(classProto.f312216g));
        nj5.n nVar = (nj5.n) pj5.f.f327809f.c(classProto.f312216g);
        switch (nVar == null ? -1 : y0.f248072b[nVar.ordinal()]) {
            case 1:
                hVar = ti5.h.f364884d;
                break;
            case 2:
                hVar = ti5.h.f364885e;
                break;
            case 3:
                hVar = ti5.h.f364886f;
                break;
            case 4:
                hVar = ti5.h.f364887g;
                break;
            case 5:
                hVar = ti5.h.f364888h;
                break;
            case 6:
            case 7:
                hVar = ti5.h.f364889i;
                break;
            default:
                hVar = ti5.h.f364884d;
                break;
        }
        this.f270773q = hVar;
        List list = classProto.f312219m;
        kotlin.jvm.internal.o.f(list, "getTypeParameterList(...)");
        v1 v1Var = classProto.K;
        kotlin.jvm.internal.o.f(v1Var, "getTypeTable(...)");
        pj5.k kVar = new pj5.k(v1Var);
        pj5.l lVar = pj5.m.f327833a;
        g2 g2Var = classProto.M;
        kotlin.jvm.internal.o.f(g2Var, "getVersionRequirementTable(...)");
        gk5.t tVarA = outerContext.a(this, list, nameResolver, kVar, lVar.a(g2Var), metadataVersion);
        this.f270774r = tVarA;
        ti5.h hVar2 = ti5.h.f364886f;
        gk5.q qVar = tVarA.f248040a;
        if (hVar == hVar2) {
            Boolean boolC = pj5.f.f327816m.c(classProto.f312216g);
            kotlin.jvm.internal.o.f(boolC, "get(...)");
            zVar = new dk5.z(qVar.f248008a, this, boolC.booleanValue() || kotlin.jvm.internal.o.b(qVar.f248026s.a(), Boolean.TRUE));
        } else {
            zVar = dk5.r.f212256b;
        }
        this.f270775s = zVar;
        this.f270776t = new j(this);
        this.f270777u = u1.f364917e.a(this, qVar.f248008a, ((lk5.v) qVar.f248024q).f298640c, new t(this));
        this.f270778v = hVar == hVar2 ? new n(this) : null;
        ti5.m mVar = outerContext.f248042c;
        this.f270779w = mVar;
        this.f270780x = ((jk5.u) qVar.f248008a).e(new u(this));
        this.f270781y = ((jk5.u) qVar.f248008a).b(new s(this));
        ((jk5.u) qVar.f248008a).e(new p(this));
        this.f270782z = ((jk5.u) qVar.f248008a).b(new v(this));
        this.A = ((jk5.u) qVar.f248008a).e(new w(this));
        pj5.g gVar = tVarA.f248041b;
        pj5.k kVar2 = tVarA.f248043d;
        x xVar = mVar instanceof x ? (x) mVar : null;
        this.B = new v0(classProto, gVar, kVar2, sourceElement, xVar != null ? xVar.B : null);
        this.C = !pj5.f.f327806c.c(classProto.f312216g).booleanValue() ? ui5.i.f373303a : new s0(qVar.f248008a, new o(this));
    }

    @Override // wi5.s0
    public dk5.s N(lk5.l kotlinTypeRefiner) {
        kotlin.jvm.internal.o.g(kotlinTypeRefiner, "kotlinTypeRefiner");
        u1 u1Var = this.f270777u;
        u1Var.getClass();
        ak5.f.j(u1Var.f364919a);
        return (dk5.s) jk5.b0.a(u1Var.f364922d, u1Var, u1.f364918f[0]);
    }

    @Override // ti5.g
    public Collection P() {
        return (Collection) ((jk5.o) this.f270781y).invoke();
    }

    @Override // ti5.g
    public Collection R() {
        return (Collection) ((jk5.o) this.f270782z).invoke();
    }

    @Override // ti5.g
    public j2 b0() {
        return (j2) this.A.invoke();
    }

    @Override // ti5.r0
    public boolean d0() {
        return false;
    }

    @Override // ti5.m
    public ti5.m e() {
        return this.f270779w;
    }

    @Override // wi5.e, ti5.g
    public List e0() {
        gk5.t tVar = this.f270774r;
        pj5.k typeTable = tVar.f248043d;
        nj5.o oVar = this.f270767h;
        kotlin.jvm.internal.o.g(oVar, "<this>");
        kotlin.jvm.internal.o.g(typeTable, "typeTable");
        List list = oVar.f312225s;
        if (!(!list.isEmpty())) {
            list = null;
        }
        if (list == null) {
            List<Integer> list2 = oVar.f312226t;
            kotlin.jvm.internal.o.f(list2, "getContextReceiverTypeIdList(...)");
            ArrayList arrayList = new ArrayList(ph5.d0.q(list2, 10));
            for (Integer num : list2) {
                kotlin.jvm.internal.o.d(num);
                arrayList.add(typeTable.a(num.intValue()));
            }
            list = arrayList;
        }
        ArrayList arrayList2 = new ArrayList(ph5.d0.q(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            kk5.o0 o0VarG = tVar.f248047h.g((l1) it.next());
            r1 r1VarO = O();
            ek5.b bVar = new ek5.b(this, o0VarG, null, null);
            int i16 = ui5.k.Z0;
            arrayList2.add(new i1(r1VarO, bVar, ui5.i.f373303a));
        }
        return arrayList2;
    }

    @Override // ti5.g, ti5.r0
    public t0 f() {
        return this.f270771o;
    }

    @Override // ti5.g
    public boolean f0() {
        return pj5.f.f327809f.c(this.f270767h.f312216g) == nj5.n.COMPANION_OBJECT;
    }

    @Override // ti5.j
    public c2 g() {
        return this.f270776t;
    }

    @Override // ti5.g
    public boolean g0() {
        Boolean boolC = pj5.f.f327815l.c(this.f270767h.f312216g);
        kotlin.jvm.internal.o.f(boolC, "get(...)");
        return boolC.booleanValue();
    }

    @Override // ui5.a
    public ui5.k getAnnotations() {
        return this.C;
    }

    @Override // ti5.p
    public x1 getSource() {
        return this.f270769m;
    }

    @Override // ti5.g, ti5.q, ti5.r0
    public ti5.g0 getVisibility() {
        return this.f270772p;
    }

    @Override // ti5.r0
    public boolean isExternal() {
        Boolean boolC = pj5.f.f327812i.c(this.f270767h.f312216g);
        kotlin.jvm.internal.o.f(boolC, "get(...)");
        return boolC.booleanValue();
    }

    @Override // ti5.g
    public boolean isInline() {
        int i16;
        Boolean boolC = pj5.f.f327814k.c(this.f270767h.f312216g);
        kotlin.jvm.internal.o.f(boolC, "get(...)");
        if (!boolC.booleanValue()) {
            return false;
        }
        pj5.a aVar = this.f270768i;
        int i17 = aVar.f327796b;
        return i17 < 1 || (i17 <= 1 && ((i16 = aVar.f327797c) < 4 || (i16 <= 4 && aVar.f327798d <= 1)));
    }

    @Override // ti5.g
    public ti5.h j() {
        return this.f270773q;
    }

    @Override // ti5.g
    public boolean j0() {
        Boolean boolC = pj5.f.f327814k.c(this.f270767h.f312216g);
        kotlin.jvm.internal.o.f(boolC, "get(...)");
        return boolC.booleanValue() && this.f270768i.a(1, 4, 2);
    }

    @Override // ti5.r0
    public boolean k0() {
        Boolean boolC = pj5.f.f327813j.c(this.f270767h.f312216g);
        kotlin.jvm.internal.o.f(boolC, "get(...)");
        return boolC.booleanValue();
    }

    @Override // ti5.g, ti5.k
    public List l() {
        return this.f270774r.f248047h.b();
    }

    @Override // ti5.g
    public dk5.s m0() {
        return this.f270775s;
    }

    @Override // ti5.k
    public boolean q() {
        Boolean boolC = pj5.f.f327810g.c(this.f270767h.f312216g);
        kotlin.jvm.internal.o.f(boolC, "get(...)");
        return boolC.booleanValue();
    }

    @Override // ti5.g
    public ti5.f t() {
        return (ti5.f) this.f270780x.invoke();
    }

    @Override // ti5.g
    public boolean t0() {
        Boolean boolC = pj5.f.f327811h.c(this.f270767h.f312216g);
        kotlin.jvm.internal.o.f(boolC, "get(...)");
        return boolC.booleanValue();
    }

    public String toString() {
        StringBuilder sb6 = new StringBuilder("deserialized ");
        sb6.append(k0() ? "expect " : "");
        sb6.append("class ");
        sb6.append(getName());
        return sb6.toString();
    }

    public final h u0() {
        lk5.l kotlinTypeRefiner = ((lk5.v) this.f270774r.f248040a.f248024q).f298640c;
        u1 u1Var = this.f270777u;
        u1Var.getClass();
        kotlin.jvm.internal.o.g(kotlinTypeRefiner, "kotlinTypeRefiner");
        ak5.f.j(u1Var.f364919a);
        return (h) ((dk5.s) jk5.b0.a(u1Var.f364922d, u1Var, u1.f364918f[0]));
    }

    /* JADX WARN: Code restructure failed: missing block: B:40:0x0035, code lost:
    
        r3 = null;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final kk5.z0 v0(sj5.g r8) {
        /*
            r7 = this;
            ik5.h r0 = r7.u0()
            bj5.d r1 = bj5.d.f16557m
            java.util.Collection r8 = r0.e(r8, r1)
            java.lang.Iterable r8 = (java.lang.Iterable) r8
            java.util.Iterator r8 = r8.iterator()
            r0 = 0
            r1 = 0
            r3 = r0
            r2 = r1
        L14:
            boolean r4 = r8.hasNext()
            if (r4 == 0) goto L33
            java.lang.Object r4 = r8.next()
            r5 = r4
            ti5.o1 r5 = (ti5.o1) r5
            ti5.r1 r5 = r5.a0()
            r6 = 1
            if (r5 != 0) goto L2a
            r5 = r6
            goto L2b
        L2a:
            r5 = r1
        L2b:
            if (r5 == 0) goto L14
            if (r2 == 0) goto L30
            goto L35
        L30:
            r3 = r4
            r2 = r6
            goto L14
        L33:
            if (r2 != 0) goto L36
        L35:
            r3 = r0
        L36:
            ti5.o1 r3 = (ti5.o1) r3
            if (r3 == 0) goto L3e
            kk5.o0 r0 = r3.getType()
        L3e:
            kk5.z0 r0 = (kk5.z0) r0
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: ik5.x.v0(sj5.g):kk5.z0");
    }
}
