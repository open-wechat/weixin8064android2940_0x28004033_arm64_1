package kotlinx.coroutines.scheduling;

import com.tencent.wcdb.core.Database;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;

/* loaded from: classes12.dex */
public final class a extends Thread {

    /* renamed from: n, reason: collision with root package name */
    public static final /* synthetic */ AtomicIntegerFieldUpdater f293228n = AtomicIntegerFieldUpdater.newUpdater(a.class, "workerCtl");

    /* renamed from: d, reason: collision with root package name */
    public final p f293229d;

    /* renamed from: e, reason: collision with root package name */
    public b f293230e;

    /* renamed from: f, reason: collision with root package name */
    public long f293231f;

    /* renamed from: g, reason: collision with root package name */
    public long f293232g;

    /* renamed from: h, reason: collision with root package name */
    public int f293233h;

    /* renamed from: i, reason: collision with root package name */
    public boolean f293234i;
    private volatile int indexInArray;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ c f293235m;
    private volatile Object nextParkedWorker;
    volatile /* synthetic */ int workerCtl;

    public a(c cVar, int i16) {
        this.f293235m = cVar;
        setDaemon(true);
        this.f293229d = new p();
        this.f293230e = b.DORMANT;
        this.workerCtl = 0;
        this.nextParkedWorker = c.f293245q;
        this.f293233h = hi5.e.f262034d.c();
        g(i16);
    }

    public final j b(boolean z16) {
        boolean z17;
        j jVarD;
        j jVarF;
        j jVarF2;
        boolean z18;
        b bVar = this.f293230e;
        b bVar2 = b.CPU_ACQUIRED;
        if (bVar == bVar2) {
            z17 = true;
        } else {
            c cVar = this.f293235m;
            while (true) {
                long j16 = cVar.controlState;
                if (((int) ((9223367638808264704L & j16) >> 42)) == 0) {
                    z18 = false;
                    break;
                }
                if (c.f293243o.compareAndSet(cVar, j16, j16 - 4398046511104L)) {
                    z18 = true;
                    break;
                }
            }
            if (z18) {
                this.f293230e = bVar2;
                z17 = true;
            } else {
                z17 = false;
            }
        }
        if (!z17) {
            if (z16) {
                p pVar = this.f293229d;
                pVar.getClass();
                jVarD = (j) p.f293268b.getAndSet(pVar, null);
                if (jVarD == null) {
                    jVarD = pVar.d();
                }
                if (jVarD == null) {
                    jVarD = (j) this.f293235m.f293251i.d();
                }
            } else {
                jVarD = (j) this.f293235m.f293251i.d();
            }
            return jVarD == null ? j(true) : jVarD;
        }
        if (z16) {
            boolean z19 = e(this.f293235m.f293246d * 2) == 0;
            if (z19 && (jVarF2 = f()) != null) {
                return jVarF2;
            }
            p pVar2 = this.f293229d;
            pVar2.getClass();
            j jVar = (j) p.f293268b.getAndSet(pVar2, null);
            j jVarD2 = jVar == null ? pVar2.d() : jVar;
            if (jVarD2 != null) {
                return jVarD2;
            }
            if (!z19 && (jVarF = f()) != null) {
                return jVarF;
            }
        } else {
            j jVarF3 = f();
            if (jVarF3 != null) {
                return jVarF3;
            }
        }
        return j(false);
    }

    public final int c() {
        return this.indexInArray;
    }

    public final Object d() {
        return this.nextParkedWorker;
    }

    public final int e(int i16) {
        int i17 = this.f293233h;
        int i18 = i17 ^ (i17 << 13);
        int i19 = i18 ^ (i18 >> 17);
        int i26 = i19 ^ (i19 << 5);
        this.f293233h = i26;
        int i27 = i16 - 1;
        return (i27 & i16) == 0 ? i26 & i27 : (i26 & Integer.MAX_VALUE) % i16;
    }

    public final j f() {
        int iE = e(2);
        c cVar = this.f293235m;
        if (iE == 0) {
            j jVar = (j) cVar.f293250h.d();
            return jVar != null ? jVar : (j) cVar.f293251i.d();
        }
        j jVar2 = (j) cVar.f293251i.d();
        return jVar2 != null ? jVar2 : (j) cVar.f293250h.d();
    }

    public final void g(int i16) {
        StringBuilder sb6 = new StringBuilder();
        sb6.append(this.f293235m.f293249g);
        sb6.append("-worker-");
        sb6.append(i16 == 0 ? "TERMINATED" : String.valueOf(i16));
        setName(sb6.toString());
        this.indexInArray = i16;
    }

    public final void h(Object obj) {
        this.nextParkedWorker = obj;
    }

    public final boolean i(b bVar) {
        b bVar2 = this.f293230e;
        boolean z16 = bVar2 == b.CPU_ACQUIRED;
        if (z16) {
            c.f293243o.addAndGet(this.f293235m, 4398046511104L);
        }
        if (bVar2 != bVar) {
            this.f293230e = bVar;
        }
        return z16;
    }

    public final j j(boolean z16) {
        long jF;
        int i16 = (int) (this.f293235m.controlState & 2097151);
        if (i16 < 2) {
            return null;
        }
        int iE = e(i16);
        c cVar = this.f293235m;
        long jMin = Database.DictDefaultMatchValue;
        for (int i17 = 0; i17 < i16; i17++) {
            iE++;
            if (iE > i16) {
                iE = 1;
            }
            a aVar = (a) cVar.f293252m.b(iE);
            if (aVar != null && aVar != this) {
                if (z16) {
                    jF = this.f293229d.e(aVar.f293229d);
                } else {
                    p pVar = this.f293229d;
                    p pVar2 = aVar.f293229d;
                    pVar.getClass();
                    j jVarD = pVar2.d();
                    if (jVarD != null) {
                        pVar.a(jVarD, false);
                        jF = -1;
                    } else {
                        jF = pVar.f(pVar2, false);
                    }
                }
                if (jF == -1) {
                    p pVar3 = this.f293229d;
                    pVar3.getClass();
                    j jVar = (j) p.f293268b.getAndSet(pVar3, null);
                    return jVar == null ? pVar3.d() : jVar;
                }
                if (jF > 0) {
                    jMin = Math.min(jMin, jF);
                }
            }
        }
        if (jMin == Database.DictDefaultMatchValue) {
            jMin = 0;
        }
        this.f293232g = jMin;
        return null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:111:0x0002, code lost:
    
        continue;
     */
    @Override // java.lang.Thread, java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void run() {
        /*
            Method dump skipped, instructions count: 339
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.scheduling.a.run():void");
    }
}
