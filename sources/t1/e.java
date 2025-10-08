package t1;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes12.dex */
public class e extends m {

    /* renamed from: f */
    public final di5.l f360126f;

    /* renamed from: g */
    public final di5.l f360127g;

    /* renamed from: h */
    public Set f360128h;

    /* renamed from: i */
    public s f360129i;

    /* renamed from: j */
    public int[] f360130j;

    /* renamed from: k */
    public int f360131k;

    /* renamed from: l */
    public boolean f360132l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(int i16, s invalid, di5.l lVar, di5.l lVar2) {
        super(i16, invalid, null);
        kotlin.jvm.internal.o.g(invalid, "invalid");
        this.f360126f = lVar;
        this.f360127g = lVar2;
        this.f360129i = s.f360190h;
        this.f360130j = new int[0];
        this.f360131k = 1;
    }

    @Override // t1.m
    public void b() {
        z.f360215c = z.f360215c.e(d()).d(this.f360129i);
    }

    @Override // t1.m
    public void c() {
        if (this.f360161c) {
            return;
        }
        this.f360161c = true;
        synchronized (z.f360214b) {
            int i16 = this.f360162d;
            if (i16 >= 0) {
                z.s(i16);
                this.f360162d = -1;
            }
        }
        k(this);
    }

    @Override // t1.m
    public di5.l f() {
        return this.f360126f;
    }

    @Override // t1.m
    public boolean g() {
        return false;
    }

    @Override // t1.m
    public di5.l h() {
        return this.f360127g;
    }

    @Override // t1.m
    public void j(m snapshot) {
        kotlin.jvm.internal.o.g(snapshot, "snapshot");
        this.f360131k++;
    }

    @Override // t1.m
    public void k(m snapshot) {
        kotlin.jvm.internal.o.g(snapshot, "snapshot");
        int i16 = this.f360131k;
        if (!(i16 > 0)) {
            throw new IllegalArgumentException("Failed requirement.".toString());
        }
        int i17 = i16 - 1;
        this.f360131k = i17;
        if (i17 != 0 || this.f360132l) {
            return;
        }
        Set setU = u();
        if (setU != null) {
            if (!(true ^ this.f360132l)) {
                throw new IllegalStateException("Unsupported operation on a snapshot that has been applied".toString());
            }
            x(null);
            int iD = d();
            Iterator it = setU.iterator();
            while (it.hasNext()) {
                for (a1 a1VarG = ((z0) it.next()).g(); a1VarG != null; a1VarG = a1VarG.f360113b) {
                    int i18 = a1VarG.f360112a;
                    if (i18 == iD || ph5.n0.M(this.f360129i, Integer.valueOf(i18))) {
                        a1VarG.f360112a = 0;
                    }
                }
            }
        }
        a();
    }

    @Override // t1.m
    public void l() {
        if (this.f360132l || this.f360161c) {
            return;
        }
        s();
    }

    @Override // t1.m
    public void m(z0 state) {
        kotlin.jvm.internal.o.g(state, "state");
        Set setU = u();
        if (setU == null) {
            setU = new HashSet();
            x(setU);
        }
        setU.add(state);
    }

    @Override // t1.m
    public void n() {
        int length = this.f360130j.length;
        for (int i16 = 0; i16 < length; i16++) {
            z.s(this.f360130j[i16]);
        }
        int i17 = this.f360162d;
        if (i17 >= 0) {
            z.s(i17);
            this.f360162d = -1;
        }
    }

    @Override // t1.m
    public m r(di5.l lVar) {
        h hVar;
        if (!(!this.f360161c)) {
            throw new IllegalArgumentException("Cannot use a disposed snapshot".toString());
        }
        z();
        int iD = d();
        w(d());
        Object obj = z.f360214b;
        synchronized (obj) {
            int i16 = z.f360216d;
            z.f360216d = i16 + 1;
            z.f360215c = z.f360215c.j(i16);
            hVar = new h(i16, z.e(e(), iD + 1, i16), lVar, this);
        }
        if (!this.f360132l && !this.f360161c) {
            int iD2 = d();
            synchronized (obj) {
                int i17 = z.f360216d;
                z.f360216d = i17 + 1;
                p(i17);
                z.f360215c = z.f360215c.j(d());
            }
            q(z.e(e(), iD2 + 1, d()));
        }
        return hVar;
    }

    public final void s() {
        w(d());
        if (this.f360132l || this.f360161c) {
            return;
        }
        int iD = d();
        synchronized (z.f360214b) {
            int i16 = z.f360216d;
            z.f360216d = i16 + 1;
            p(i16);
            z.f360215c = z.f360215c.j(d());
        }
        q(z.e(e(), iD + 1, d()));
    }

    public p t() {
        Map mapC;
        oh5.l lVar;
        Set setU = u();
        if (setU != null) {
            AtomicReference atomicReference = z.f360220h;
            Object obj = atomicReference.get();
            kotlin.jvm.internal.o.f(obj, "currentGlobalSnapshot.get()");
            mapC = z.c((e) obj, this, z.f360215c.e(((d) atomicReference.get()).f360160b));
        } else {
            mapC = null;
        }
        synchronized (z.f360214b) {
            z.d(this);
            if (setU == null || setU.size() == 0) {
                b();
                d previousGlobalSnapshot = (d) z.f360220h.get();
                kotlin.jvm.internal.o.f(previousGlobalSnapshot, "previousGlobalSnapshot");
                z.t(previousGlobalSnapshot, v.f360202d);
                Set set = previousGlobalSnapshot.f360128h;
                lVar = (set == null || !(set.isEmpty() ^ true)) ? new oh5.l(ph5.p0.f327427d, null) : new oh5.l(ph5.n0.T0(z.f360218f), set);
            } else {
                d dVar = (d) z.f360220h.get();
                p pVarV = v(z.f360216d, mapC, z.f360215c.e(dVar.f360160b));
                if (!kotlin.jvm.internal.o.b(pVarV, o.f360168a)) {
                    return pVarV;
                }
                b();
                z.t(dVar, v.f360202d);
                Set set2 = dVar.f360128h;
                x(null);
                dVar.f360128h = null;
                lVar = new oh5.l(ph5.n0.T0(z.f360218f), set2);
            }
            List list = (List) lVar.f319907d;
            Set set3 = (Set) lVar.f319908e;
            this.f360132l = true;
            if (set3 != null && (!set3.isEmpty())) {
                int size = list.size();
                for (int i16 = 0; i16 < size; i16++) {
                    ((di5.p) list.get(i16)).invoke(set3, this);
                }
            }
            if (setU != null && (!setU.isEmpty())) {
                int size2 = list.size();
                for (int i17 = 0; i17 < size2; i17++) {
                    ((di5.p) list.get(i17)).invoke(setU, this);
                }
            }
            synchronized (z.f360214b) {
                n();
            }
            return o.f360168a;
        }
    }

    public Set u() {
        return this.f360128h;
    }

    public final p v(int i16, Map map, s invalidSnapshots) {
        a1 a1VarP;
        a1 a1VarE;
        kotlin.jvm.internal.o.g(invalidSnapshots, "invalidSnapshots");
        s sVarH = e().j(d()).h(this.f360129i);
        Set<z0> setU = u();
        kotlin.jvm.internal.o.d(setU);
        ArrayList arrayList = null;
        ArrayList arrayList2 = null;
        for (z0 z0Var : setU) {
            a1 a1VarG = z0Var.g();
            a1 a1VarP2 = z.p(a1VarG, i16, invalidSnapshots);
            if (a1VarP2 != null && (a1VarP = z.p(a1VarG, d(), sVarH)) != null && !kotlin.jvm.internal.o.b(a1VarP2, a1VarP)) {
                a1 a1VarP3 = z.p(a1VarG, d(), e());
                if (a1VarP3 == null) {
                    z.o();
                    throw null;
                }
                if (map == null || (a1VarE = (a1) map.get(a1VarP2)) == null) {
                    a1VarE = z0Var.e(a1VarP, a1VarP2, a1VarP3);
                }
                if (a1VarE == null) {
                    return new n(this);
                }
                if (!kotlin.jvm.internal.o.b(a1VarE, a1VarP3)) {
                    if (kotlin.jvm.internal.o.b(a1VarE, a1VarP2)) {
                        if (arrayList == null) {
                            arrayList = new ArrayList();
                        }
                        arrayList.add(new oh5.l(z0Var, a1VarP2.b()));
                        if (arrayList2 == null) {
                            arrayList2 = new ArrayList();
                        }
                        arrayList2.add(z0Var);
                    } else {
                        if (arrayList == null) {
                            arrayList = new ArrayList();
                        }
                        arrayList.add(!kotlin.jvm.internal.o.b(a1VarE, a1VarP) ? new oh5.l(z0Var, a1VarE) : new oh5.l(z0Var, a1VarP.b()));
                    }
                }
            }
        }
        if (arrayList != null) {
            s();
            int size = arrayList.size();
            for (int i17 = 0; i17 < size; i17++) {
                oh5.l lVar = (oh5.l) arrayList.get(i17);
                z0 z0Var2 = (z0) lVar.f319907d;
                a1 a1Var = (a1) lVar.f319908e;
                a1Var.f360112a = d();
                synchronized (z.f360214b) {
                    a1Var.f360113b = z0Var2.g();
                    z0Var2.d(a1Var);
                }
            }
        }
        if (arrayList2 != null) {
            setU.removeAll(arrayList2);
        }
        return o.f360168a;
    }

    public final void w(int i16) {
        synchronized (z.f360214b) {
            this.f360129i = this.f360129i.j(i16);
        }
    }

    public void x(Set set) {
        this.f360128h = set;
    }

    public e y(di5.l lVar, di5.l lVar2) {
        f fVar;
        if (!(!this.f360161c)) {
            throw new IllegalArgumentException("Cannot use a disposed snapshot".toString());
        }
        z();
        w(d());
        Object obj = z.f360214b;
        synchronized (obj) {
            int i16 = z.f360216d;
            z.f360216d = i16 + 1;
            z.f360215c = z.f360215c.j(i16);
            s sVarE = e();
            q(sVarE.j(i16));
            fVar = new f(i16, z.e(sVarE, d() + 1, i16), z.j(lVar, this.f360126f, true), z.b(lVar2, this.f360127g), this);
        }
        if (!this.f360132l && !this.f360161c) {
            int iD = d();
            synchronized (obj) {
                int i17 = z.f360216d;
                z.f360216d = i17 + 1;
                p(i17);
                z.f360215c = z.f360215c.j(d());
            }
            q(z.e(e(), iD + 1, d()));
        }
        return fVar;
    }

    public final void z() {
        boolean z16 = true;
        if (this.f360132l) {
            if (!(this.f360162d >= 0)) {
                z16 = false;
            }
        }
        if (!z16) {
            throw new IllegalStateException("Unsupported operation on a disposed or applied snapshot".toString());
        }
    }
}
