package com.tencent.mm.memory;

import com.tencent.mm.app.b0;
import com.tencent.mm.autogen.events.MMTrimMemoryEvent;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.sdk.platformtools.m2;
import java.lang.ref.WeakReference;
import java.util.NavigableMap;
import java.util.Vector;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.ConcurrentSkipListMap;

/* loaded from: classes11.dex */
public abstract class g {

    /* renamed from: a */
    public final NavigableMap f64952a = new ConcurrentSkipListMap();

    /* renamed from: b */
    public final Vector f64953b = new Vector();

    /* renamed from: c */
    public long f64954c = 0;

    public g() {
        new IListener<MMTrimMemoryEvent>(this) { // from class: com.tencent.mm.memory.BucketPool$MMTrimMemoryEventListener

            /* renamed from: d, reason: collision with root package name */
            public final WeakReference f64946d;

            {
                super(b0.f50648d);
                this.f64946d = new WeakReference(this);
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                g gVar = (g) this.f64946d.get();
                if (gVar == null) {
                    m2.j("MicroMsg.BucketPool", "received MMTrimMemoryEvent: BucketPool[%s] was gone", getClass().getName());
                    dead();
                } else if (qy1.d.g().l("clicfg_matrix_trim_memory_bucketpool_v2", true, false, true)) {
                    m2.e("MicroMsg.BucketPool", "received MMTrimMemoryEvent: BucketPool[%s]", getClass().getName());
                    NavigableMap navigableMap = gVar.f64952a;
                    if (navigableMap != null) {
                        ConcurrentSkipListMap concurrentSkipListMap = (ConcurrentSkipListMap) navigableMap;
                        m2.e("MicroMsg.BucketPool", "received MMTrimMemoryEvent: clear [pools][%s]", Integer.valueOf(concurrentSkipListMap.size()));
                        concurrentSkipListMap.clear();
                    }
                }
                return false;
            }
        }.alive();
    }

    public void a(f fVar) {
        Vector vector = this.f64953b;
        vector.add(fVar);
        m2.j("MicroMsg.BucketPool", "%s addPreload: %s", this, fVar);
        if (vector.size() > 0) {
            ot4.d.b(new e(this), "BucketPool_preload");
        }
    }

    public abstract Object b(Comparable comparable);

    public void c() {
        m2.j("MicroMsg.BucketPool", "freeAll: %s", getClass().getName());
        ((ConcurrentSkipListMap) this.f64952a).clear();
        this.f64954c = 0L;
    }

    public synchronized Object d(Comparable comparable) {
        d dVar = (d) ((ConcurrentSkipListMap) this.f64952a).get(comparable);
        if (dVar == null || ((ConcurrentLinkedQueue) dVar.f64949a).size() <= 0) {
            return null;
        }
        Object objPoll = ((ConcurrentLinkedQueue) dVar.f64949a).poll();
        ((ConcurrentSkipListMap) this.f64952a).put((Comparable) dVar.f64950b, dVar);
        long jE = e(objPoll);
        synchronized (this) {
            this.f64954c -= jE;
        }
        return objPoll;
    }

    public abstract long e(Object obj);

    public abstract Comparable f(Object obj);

    public abstract long g();

    public abstract long h();

    public abstract Comparable i(Comparable comparable);

    public abstract d j(Comparable comparable);

    public synchronized void k(Object obj) {
        if (obj == null) {
            return;
        }
        Comparable comparableF = f(obj);
        long jE = e(obj);
        if (jE > g()) {
            m2.e("MicroMsg.BucketPool", "release, reach maximum element size: %s, ignore this", Long.valueOf(jE));
            return;
        }
        if (this.f64954c + jE > h()) {
            m2.e("MicroMsg.BucketPool", "release, reach maximum size, just ignore %s %s", Long.valueOf(jE), Long.valueOf(this.f64954c));
            return;
        }
        d dVarJ = (d) ((ConcurrentSkipListMap) this.f64952a).get(comparableF);
        if (dVarJ == null) {
            dVarJ = j(comparableF);
        }
        ((ConcurrentLinkedQueue) dVarJ.f64949a).add(obj);
        ((ConcurrentSkipListMap) this.f64952a).put(comparableF, dVarJ);
        synchronized (this) {
            this.f64954c += jE;
        }
    }
}
