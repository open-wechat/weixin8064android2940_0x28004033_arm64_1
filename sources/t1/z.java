package t1;

import j1.b5;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes12.dex */
public abstract class z {

    /* renamed from: a */
    public static final b5 f360213a = new b5();

    /* renamed from: b */
    public static final Object f360214b = new Object();

    /* renamed from: c */
    public static s f360215c;

    /* renamed from: d */
    public static int f360216d;

    /* renamed from: e */
    public static final q f360217e;

    /* renamed from: f */
    public static final List f360218f;

    /* renamed from: g */
    public static final List f360219g;

    /* renamed from: h */
    public static final AtomicReference f360220h;

    static {
        s sVar = s.f360190h;
        f360215c = sVar;
        f360216d = 1;
        f360217e = new q();
        f360218f = new ArrayList();
        f360219g = new ArrayList();
        int i16 = f360216d;
        f360216d = i16 + 1;
        d dVar = new d(i16, sVar);
        f360215c = f360215c.j(dVar.f360160b);
        AtomicReference atomicReference = new AtomicReference(dVar);
        f360220h = atomicReference;
        Object obj = atomicReference.get();
        kotlin.jvm.internal.o.f(obj, "currentGlobalSnapshot.get()");
    }

    public static final void a() {
        f(u.f360201d);
    }

    public static final di5.l b(di5.l lVar, di5.l lVar2) {
        return (lVar == null || lVar2 == null || kotlin.jvm.internal.o.b(lVar, lVar2)) ? lVar == null ? lVar2 : lVar : new x(lVar, lVar2);
    }

    public static final Map c(e eVar, e eVar2, s sVar) {
        a1 a1VarP;
        Set<z0> setU = eVar2.u();
        int iD = eVar.d();
        if (setU == null) {
            return null;
        }
        s sVarH = eVar2.e().j(eVar2.d()).h(eVar2.f360129i);
        HashMap map = null;
        for (z0 z0Var : setU) {
            a1 a1VarG = z0Var.g();
            a1 a1VarP2 = p(a1VarG, iD, sVar);
            if (a1VarP2 != null && (a1VarP = p(a1VarG, iD, sVarH)) != null && !kotlin.jvm.internal.o.b(a1VarP2, a1VarP)) {
                a1 a1VarP3 = p(a1VarG, eVar2.d(), eVar2.e());
                if (a1VarP3 == null) {
                    o();
                    throw null;
                }
                a1 a1VarE = z0Var.e(a1VarP, a1VarP2, a1VarP3);
                if (a1VarE == null) {
                    return null;
                }
                if (map == null) {
                    map = new HashMap();
                }
                map.put(a1VarP2, a1VarE);
            }
        }
        return map;
    }

    public static final void d(m mVar) {
        if (!f360215c.g(mVar.d())) {
            throw new IllegalStateException("Snapshot is not open".toString());
        }
    }

    public static final s e(s sVar, int i16, int i17) {
        kotlin.jvm.internal.o.g(sVar, "<this>");
        while (i16 < i17) {
            sVar = sVar.j(i16);
            i16++;
        }
        return sVar;
    }

    public static final Object f(di5.l lVar) {
        Object objT;
        List listT0;
        d previousGlobalSnapshot = (d) f360220h.get();
        Object obj = f360214b;
        synchronized (obj) {
            kotlin.jvm.internal.o.f(previousGlobalSnapshot, "previousGlobalSnapshot");
            objT = t(previousGlobalSnapshot, lVar);
        }
        Set set = previousGlobalSnapshot.f360128h;
        if (set != null) {
            synchronized (obj) {
                listT0 = ph5.n0.T0(f360218f);
            }
            ArrayList arrayList = (ArrayList) listT0;
            int size = arrayList.size();
            for (int i16 = 0; i16 < size; i16++) {
                ((di5.p) arrayList.get(i16)).invoke(set, previousGlobalSnapshot);
            }
        }
        return objT;
    }

    public static final m g(m mVar, di5.l lVar) {
        boolean z16 = mVar instanceof e;
        if (z16 || mVar == null) {
            return new d1(z16 ? (e) mVar : null, lVar, null, false);
        }
        return new e1(mVar, lVar, false);
    }

    public static final a1 h(a1 r16, m snapshot) {
        kotlin.jvm.internal.o.g(r16, "r");
        kotlin.jvm.internal.o.g(snapshot, "snapshot");
        a1 a1VarP = p(r16, snapshot.d(), snapshot.e());
        if (a1VarP != null) {
            return a1VarP;
        }
        o();
        throw null;
    }

    public static final m i() {
        m mVar = (m) f360213a.a();
        if (mVar != null) {
            return mVar;
        }
        Object obj = f360220h.get();
        kotlin.jvm.internal.o.f(obj, "currentGlobalSnapshot.get()");
        return (m) obj;
    }

    public static final di5.l j(di5.l lVar, di5.l lVar2, boolean z16) {
        if (!z16) {
            lVar2 = null;
        }
        return (lVar == null || lVar2 == null || kotlin.jvm.internal.o.b(lVar, lVar2)) ? lVar == null ? lVar2 : lVar : new w(lVar, lVar2);
    }

    /* JADX WARN: Removed duplicated region for block: B:74:0x0053  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0056  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0064 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final t1.a1 k(t1.a1 r12, t1.z0 r13) {
        /*
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.o.g(r12, r0)
            java.lang.String r0 = "state"
            kotlin.jvm.internal.o.g(r13, r0)
            t1.a1 r0 = r13.g()
            int r1 = t1.z.f360216d
            t1.q r2 = t1.z.f360217e
            int r3 = r2.f360171a
            r4 = 0
            if (r3 <= 0) goto L1b
            int[] r1 = r2.f360172b
            r1 = r1[r4]
        L1b:
            int r1 = r1 + (-1)
            r2 = 0
            r3 = r2
        L1f:
            if (r0 == 0) goto L67
            int r5 = r0.f360112a
            if (r5 != 0) goto L26
            goto L60
        L26:
            if (r5 == 0) goto L53
            if (r5 > r1) goto L53
            int r5 = r5 + 0
            r6 = 1
            r7 = 0
            r9 = 1
            r11 = 64
            if (r5 < 0) goto L41
            if (r5 >= r11) goto L41
            long r9 = r9 << r5
            long r9 = r9 & r7
            int r5 = (r9 > r7 ? 1 : (r9 == r7 ? 0 : -1))
            if (r5 == 0) goto L3f
        L3d:
            r5 = r6
            goto L50
        L3f:
            r5 = r4
            goto L50
        L41:
            if (r5 < r11) goto L3f
            r11 = 128(0x80, float:1.8E-43)
            if (r5 >= r11) goto L3f
            int r5 = r5 + (-64)
            long r9 = r9 << r5
            long r9 = r9 & r7
            int r5 = (r9 > r7 ? 1 : (r9 == r7 ? 0 : -1))
            if (r5 == 0) goto L3f
            goto L3d
        L50:
            if (r5 != 0) goto L53
            goto L54
        L53:
            r6 = r4
        L54:
            if (r6 == 0) goto L64
            if (r3 != 0) goto L5a
            r3 = r0
            goto L64
        L5a:
            int r1 = r0.f360112a
            int r2 = r3.f360112a
            if (r1 >= r2) goto L62
        L60:
            r2 = r0
            goto L67
        L62:
            r2 = r3
            goto L67
        L64:
            t1.a1 r0 = r0.f360113b
            goto L1f
        L67:
            r0 = 2147483647(0x7fffffff, float:NaN)
            if (r2 == 0) goto L6f
            r2.f360112a = r0
            goto L7e
        L6f:
            t1.a1 r2 = r12.b()
            r2.f360112a = r0
            t1.a1 r12 = r13.g()
            r2.f360113b = r12
            r13.d(r2)
        L7e:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: t1.z.k(t1.a1, t1.z0):t1.a1");
    }

    public static final a1 l(a1 a1Var, z0 state, m snapshot) {
        kotlin.jvm.internal.o.g(a1Var, "<this>");
        kotlin.jvm.internal.o.g(state, "state");
        kotlin.jvm.internal.o.g(snapshot, "snapshot");
        a1 a1VarK = k(a1Var, state);
        a1VarK.a(a1Var);
        a1VarK.f360112a = snapshot.d();
        return a1VarK;
    }

    public static final void m(m snapshot, z0 state) {
        kotlin.jvm.internal.o.g(snapshot, "snapshot");
        kotlin.jvm.internal.o.g(state, "state");
        di5.l lVarH = snapshot.h();
        if (lVarH != null) {
            lVarH.invoke(state);
        }
    }

    public static final a1 n(a1 a1Var, z0 state, m snapshot, a1 candidate) {
        kotlin.jvm.internal.o.g(a1Var, "<this>");
        kotlin.jvm.internal.o.g(state, "state");
        kotlin.jvm.internal.o.g(snapshot, "snapshot");
        kotlin.jvm.internal.o.g(candidate, "candidate");
        if (snapshot.g()) {
            snapshot.m(state);
        }
        int iD = snapshot.d();
        if (candidate.f360112a == iD) {
            return candidate;
        }
        a1 a1VarK = k(a1Var, state);
        a1VarK.f360112a = iD;
        snapshot.m(state);
        return a1VarK;
    }

    public static final Void o() {
        throw new IllegalStateException("Reading a state that was created after the snapshot was taken or in a snapshot that has not yet been applied".toString());
    }

    public static final a1 p(a1 a1Var, int i16, s sVar) {
        a1 a1Var2 = null;
        while (a1Var != null) {
            int i17 = a1Var.f360112a;
            if (((i17 == 0 || i17 > i16 || sVar.g(i17)) ? false : true) && (a1Var2 == null || a1Var2.f360112a < a1Var.f360112a)) {
                a1Var2 = a1Var;
            }
            a1Var = a1Var.f360113b;
        }
        if (a1Var2 != null) {
            return a1Var2;
        }
        return null;
    }

    public static final a1 q(a1 a1Var, z0 state) {
        kotlin.jvm.internal.o.g(a1Var, "<this>");
        kotlin.jvm.internal.o.g(state, "state");
        return r(a1Var, state, i());
    }

    public static final a1 r(a1 a1Var, z0 state, m snapshot) {
        kotlin.jvm.internal.o.g(a1Var, "<this>");
        kotlin.jvm.internal.o.g(state, "state");
        kotlin.jvm.internal.o.g(snapshot, "snapshot");
        di5.l lVarF = snapshot.f();
        if (lVarF != null) {
            lVarF.invoke(state);
        }
        a1 a1VarP = p(a1Var, snapshot.d(), snapshot.e());
        if (a1VarP != null) {
            return a1VarP;
        }
        o();
        throw null;
    }

    public static final void s(int i16) {
        int i17;
        q qVar = f360217e;
        int i18 = qVar.f360174d[i16];
        qVar.b(i18, qVar.f360171a - 1);
        qVar.f360171a--;
        int[] iArr = qVar.f360172b;
        int i19 = iArr[i18];
        int i26 = i18;
        while (i26 > 0) {
            int i27 = ((i26 + 1) >> 1) - 1;
            if (iArr[i27] <= i19) {
                break;
            }
            qVar.b(i27, i26);
            i26 = i27;
        }
        int[] iArr2 = qVar.f360172b;
        int i28 = qVar.f360171a >> 1;
        while (i18 < i28) {
            int i29 = (i18 + 1) << 1;
            int i36 = i29 - 1;
            if (i29 < qVar.f360171a && (i17 = iArr2[i29]) < iArr2[i36]) {
                if (i17 >= iArr2[i18]) {
                    break;
                }
                qVar.b(i29, i18);
                i18 = i29;
            } else {
                if (iArr2[i36] >= iArr2[i18]) {
                    break;
                }
                qVar.b(i36, i18);
                i18 = i36;
            }
        }
        qVar.f360174d[i16] = qVar.f360175e;
        qVar.f360175e = i16;
    }

    public static final Object t(m mVar, di5.l lVar) {
        Object objInvoke = lVar.invoke(f360215c.e(mVar.d()));
        synchronized (f360214b) {
            int i16 = f360216d;
            f360216d = i16 + 1;
            s sVarE = f360215c.e(mVar.d());
            f360215c = sVarE;
            f360220h.set(new d(i16, sVarE));
            mVar.c();
            f360215c = f360215c.j(i16);
        }
        return objInvoke;
    }

    public static final a1 u(a1 a1Var, z0 state, m snapshot) {
        kotlin.jvm.internal.o.g(a1Var, "<this>");
        kotlin.jvm.internal.o.g(state, "state");
        kotlin.jvm.internal.o.g(snapshot, "snapshot");
        if (snapshot.g()) {
            snapshot.m(state);
        }
        a1 a1VarP = p(a1Var, snapshot.d(), snapshot.e());
        if (a1VarP == null) {
            o();
            throw null;
        }
        if (a1VarP.f360112a == snapshot.d()) {
            return a1VarP;
        }
        a1 a1VarL = l(a1VarP, state, snapshot);
        snapshot.m(state);
        return a1VarL;
    }
}
