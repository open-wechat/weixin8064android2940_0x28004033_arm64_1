package i9;

import android.os.ConditionVariable;
import java.io.File;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.NavigableSet;
import java.util.TreeSet;

/* loaded from: classes8.dex */
public final class r implements c {

    /* renamed from: a, reason: collision with root package name */
    public final File f268462a;

    /* renamed from: b, reason: collision with root package name */
    public final j f268463b;

    /* renamed from: c, reason: collision with root package name */
    public final HashMap f268464c;

    /* renamed from: d, reason: collision with root package name */
    public final o f268465d;

    /* renamed from: e, reason: collision with root package name */
    public final HashMap f268466e;

    /* renamed from: f, reason: collision with root package name */
    public long f268467f;

    /* renamed from: g, reason: collision with root package name */
    public a f268468g;

    public r(File file, j jVar) {
        this(file, jVar, new o(file, null, false));
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x00ba  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00c5 A[PHI: r10
  0x00c5: PHI (r10v6 java.io.DataInputStream) = 
  (r10v2 java.io.DataInputStream)
  (r10v3 java.io.DataInputStream)
  (r10v9 java.io.DataInputStream)
  (r10v8 java.io.DataInputStream)
  (r10v8 java.io.DataInputStream)
 binds: [B:44:0x00bf, B:47:0x00c3, B:30:0x00a8, B:13:0x003e, B:9:0x0033] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00cb  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00e2  */
    /* JADX WARN: Removed duplicated region for block: B:85:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static void l(i9.r r18) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 279
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: i9.r.l(i9.r):void");
    }

    @Override // i9.c
    public synchronized void a(k kVar) {
        j9.a.d(kVar == this.f268464c.remove(kVar.f268438d));
        notifyAll();
    }

    @Override // i9.c
    public synchronized long b(String str) {
        n nVarB;
        nVarB = this.f268465d.b(str);
        return nVarB == null ? -1L : nVarB.f268448d;
    }

    @Override // i9.c
    public synchronized NavigableSet c(String str, b bVar) {
        ArrayList arrayList = (ArrayList) this.f268466e.get(str);
        if (arrayList == null) {
            arrayList = new ArrayList();
            this.f268466e.put(str, arrayList);
        }
        arrayList.add(bVar);
        return k(str);
    }

    @Override // i9.c
    public k d(String str, long j16) {
        s sVarI;
        synchronized (this) {
            while (true) {
                sVarI = i(str, j16);
                if (sVarI == null) {
                    wait();
                }
            }
        }
        return sVarI;
    }

    @Override // i9.c
    public synchronized File e(String str, long j16, long j17) {
        File file;
        n nVarA;
        j9.a.d(this.f268464c.containsKey(str));
        if (!this.f268462a.exists()) {
            p();
            this.f268462a.mkdirs();
        }
        p pVar = (p) this.f268463b;
        while (pVar.f268459f + j17 > pVar.f268457d) {
            TreeSet treeSet = pVar.f268458e;
            if (treeSet.isEmpty()) {
                break;
            }
            try {
                g((k) treeSet.first());
            } catch (a unused) {
            }
        }
        file = this.f268462a;
        o oVar = this.f268465d;
        nVarA = (n) oVar.f268449a.get(str);
        if (nVarA == null) {
            nVarA = oVar.a(str, -1L);
        }
        return s.c(file, nVarA.f268445a, j16, System.currentTimeMillis());
    }

    @Override // i9.c
    public synchronized void f(String str, long j16) {
        o oVar = this.f268465d;
        n nVarB = oVar.b(str);
        if (nVarB == null) {
            oVar.a(str, j16);
        } else if (nVarB.f268448d != j16) {
            nVarB.f268448d = j16;
            oVar.f268455g = true;
        }
        this.f268465d.d();
    }

    @Override // i9.c
    public synchronized void g(k kVar) {
        o(kVar, true);
    }

    @Override // i9.c
    public synchronized long h() {
        return this.f268467f;
    }

    @Override // i9.c
    public synchronized long i0(String str, long j16, long j17) {
        n nVarB;
        nVarB = this.f268465d.b(str);
        return nVarB != null ? nVarB.a(j16, j17) : -j17;
    }

    @Override // i9.c
    public synchronized void j(File file) {
        s sVarB = s.b(file, this.f268465d);
        boolean z16 = true;
        j9.a.d(sVarB != null);
        j9.a.d(this.f268464c.containsKey(sVarB.f268438d));
        if (file.exists()) {
            if (file.length() == 0) {
                file.delete();
                return;
            }
            Long lValueOf = Long.valueOf(b(sVarB.f268438d));
            if (lValueOf.longValue() != -1) {
                if (sVarB.f268439e + sVarB.f268440f > lValueOf.longValue()) {
                    z16 = false;
                }
                j9.a.d(z16);
            }
            m(sVarB);
            this.f268465d.d();
            notifyAll();
        }
    }

    @Override // i9.c
    public synchronized NavigableSet k(String str) {
        n nVarB;
        nVarB = this.f268465d.b(str);
        return (nVarB == null || nVarB.f268447c.isEmpty()) ? null : new TreeSet((Collection) nVarB.f268447c);
    }

    public final void m(s sVar) {
        String str = sVar.f268438d;
        o oVar = this.f268465d;
        n nVarA = (n) oVar.f268449a.get(str);
        if (nVarA == null) {
            nVarA = oVar.a(str, -1L);
        }
        nVarA.f268447c.add(sVar);
        this.f268467f += sVar.f268440f;
        ArrayList arrayList = (ArrayList) this.f268466e.get(sVar.f268438d);
        if (arrayList != null) {
            int size = arrayList.size();
            while (true) {
                size--;
                if (size < 0) {
                    break;
                } else {
                    ((b) arrayList.get(size)).a(this, sVar);
                }
            }
        }
        ((p) this.f268463b).a(this, sVar);
    }

    public final void n(k kVar) {
        ArrayList arrayList = (ArrayList) this.f268466e.get(kVar.f268438d);
        if (arrayList != null) {
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                ((b) arrayList.get(size)).c(this, kVar);
            }
        }
        ((p) this.f268463b).c(this, kVar);
    }

    public final void o(k kVar, boolean z16) {
        boolean z17;
        String str = kVar.f268438d;
        o oVar = this.f268465d;
        n nVarB = oVar.b(str);
        if (nVarB != null) {
            TreeSet treeSet = nVarB.f268447c;
            if (treeSet.remove(kVar)) {
                kVar.f268442h.delete();
                z17 = true;
            } else {
                z17 = false;
            }
            if (z17) {
                this.f268467f -= kVar.f268440f;
                if (z16) {
                    try {
                        if (treeSet.isEmpty()) {
                            n nVar = (n) oVar.f268449a.remove(nVarB.f268446b);
                            if (nVar != null) {
                                j9.a.d(nVar.f268447c.isEmpty());
                                oVar.f268450b.remove(nVar.f268445a);
                                oVar.f268455g = true;
                            }
                            oVar.d();
                        }
                    } finally {
                        n(kVar);
                    }
                }
            }
        }
    }

    public final void p() throws Throwable {
        LinkedList linkedList = new LinkedList();
        o oVar = this.f268465d;
        Iterator it = oVar.f268449a.values().iterator();
        while (it.hasNext()) {
            Iterator it5 = ((n) it.next()).f268447c.iterator();
            while (it5.hasNext()) {
                k kVar = (k) it5.next();
                if (!kVar.f268442h.exists()) {
                    linkedList.add(kVar);
                }
            }
        }
        Iterator it6 = linkedList.iterator();
        while (it6.hasNext()) {
            o((k) it6.next(), false);
        }
        oVar.c();
        oVar.d();
    }

    @Override // i9.c
    /* renamed from: q, reason: merged with bridge method [inline-methods] */
    public synchronized s i(String str, long j16) {
        s sVarB;
        s sVar;
        a aVar = this.f268468g;
        if (aVar != null) {
            throw aVar;
        }
        n nVarB = this.f268465d.b(str);
        if (nVarB == null) {
            sVar = new s(str, j16, -1L, -9223372036854775807L, null);
        } else {
            while (true) {
                sVarB = nVarB.b(j16);
                if (!sVarB.f268441g || sVarB.f268442h.exists()) {
                    break;
                }
                p();
            }
            sVar = sVarB;
        }
        if (!sVar.f268441g) {
            if (this.f268464c.containsKey(str)) {
                return null;
            }
            this.f268464c.put(str, sVar);
            return sVar;
        }
        s sVarC = this.f268465d.b(str).c(sVar);
        ArrayList arrayList = (ArrayList) this.f268466e.get(sVar.f268438d);
        if (arrayList != null) {
            int size = arrayList.size();
            while (true) {
                size--;
                if (size < 0) {
                    break;
                }
                ((b) arrayList.get(size)).b(this, sVar, sVarC);
            }
        }
        ((p) this.f268463b).b(this, sVar, sVarC);
        return sVarC;
    }

    public r(File file, j jVar, o oVar) {
        this.f268467f = 0L;
        this.f268462a = file;
        this.f268463b = jVar;
        this.f268464c = new HashMap();
        this.f268465d = oVar;
        this.f268466e = new HashMap();
        ConditionVariable conditionVariable = new ConditionVariable();
        new q(this, "SimpleCache.initialize()", conditionVariable).start();
        conditionVariable.block();
    }
}
