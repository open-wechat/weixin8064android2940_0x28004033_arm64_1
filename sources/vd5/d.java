package vd5;

import android.os.SystemClock;
import de5.l;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import rd5.o;
import rd5.q;
import rd5.t0;

/* loaded from: classes11.dex */
public class d implements g {

    /* renamed from: c, reason: collision with root package name */
    public final h f381175c;

    /* renamed from: a, reason: collision with root package name */
    public ConcurrentHashMap f381173a = null;

    /* renamed from: b, reason: collision with root package name */
    public final AtomicLong f381174b = new AtomicLong(0);

    /* renamed from: d, reason: collision with root package name */
    public volatile long f381176d = 0;

    /* JADX WARN: Removed duplicated region for block: B:42:0x011a  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x012d A[LOOP:0: B:45:0x0127->B:47:0x012d, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0192  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public d(android.content.Context r23, rd5.c r24) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 406
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: vd5.d.<init>(android.content.Context, rd5.c):void");
    }

    @Override // zd5.a
    public void a(l lVar) {
        lVar.getClass();
        l.f210801w.a(lVar.i());
    }

    @Override // zd5.a
    public void b(l lVar) {
    }

    @Override // zd5.a
    public void c(l lVar) {
        lVar.getClass();
        l.f210801w.c(lVar.i());
    }

    @Override // zd5.a
    public void d(l lVar) {
        int i16;
        ae5.h hVarI = lVar.i();
        ((be5.a) l.f210801w).getClass();
        AtomicInteger atomicInteger = hVarI.f2762b.f2760c;
        do {
            i16 = atomicInteger.get();
        } while (!atomicInteger.compareAndSet(i16, i16 + 1));
    }

    @Override // zd5.a
    public void e(l lVar, long j16, long j17) {
        boolean z16;
        lVar.getClass();
        l.f210801w.c(lVar.i());
        long[] jArr = lVar.f210807h == q.COMPLETE ? new long[]{lVar.f210806g, lVar.f210804e} : new long[2];
        String key = lVar.getKey();
        long j18 = jArr[0];
        long j19 = jArr[1];
        c cVar = new c(key, j18, j19, lVar.f210814r.getName());
        b bVar = (b) i().get(key);
        if (bVar == null) {
            bVar = new b(key);
            i().put(key, bVar);
        }
        bVar.f381166j.add(cVar);
        bVar.f381162f += j18;
        bVar.f381163g += j19;
        int size = bVar.f381166j.size();
        float f16 = bVar.f381164h;
        float f17 = cVar.f381172f;
        if (f16 > f17) {
            z16 = size <= 5000;
            if (!z16) {
                bVar.f381158b += f16;
            }
            bVar.f381164h = f17;
        } else {
            z16 = true;
        }
        float f18 = bVar.f381165i;
        if (f18 < f17) {
            z16 = size <= 5000;
            if (!z16) {
                bVar.f381158b += f18;
            }
            bVar.f381165i = f17;
        }
        if (z16) {
            bVar.f381158b += f17;
        }
        bVar.f381159c = bVar.f381158b / (size - (size <= 5000 ? 0 : 2));
        float f19 = size;
        bVar.f381160d = (long) ((bVar.f381162f * 1.0f) / f19);
        bVar.f381161e = (long) ((bVar.f381163g * 1.0f) / f19);
        if (this.f381174b.incrementAndGet() < 5000 || System.currentTimeMillis() - this.f381176d < 600000) {
            return;
        }
        this.f381174b.set(0L);
        this.f381176d = System.currentTimeMillis();
        ((t0) t0.f344539d).p(new a(this));
    }

    @Override // zd5.a
    public void f(l lVar) {
        lVar.getClass();
        l.f210801w.c(lVar.i());
    }

    @Override // zd5.a
    public void g(l lVar) {
        lVar.getClass();
        l.f210801w.c(lVar.i());
    }

    @Override // de5.a
    public boolean h(String str) {
        b bVar;
        if (str == null || (bVar = (b) i().get(str)) == null) {
            return true;
        }
        return !bVar.a();
    }

    public final ConcurrentHashMap i() {
        if (this.f381173a == null) {
            synchronized (this) {
                if (this.f381173a == null) {
                    this.f381173a = new ConcurrentHashMap();
                }
            }
        }
        return this.f381173a;
    }

    @Override // vd5.g
    public void j() {
        k(i());
    }

    public final synchronized void k(ConcurrentHashMap concurrentHashMap) {
        if (concurrentHashMap.size() <= 0) {
            return;
        }
        long jUptimeMillis = SystemClock.uptimeMillis();
        try {
            ((f) this.f381175c).b(concurrentHashMap.values());
            o.f344523c.i("Experience", "[persistCache] successfully! size=" + concurrentHashMap.size() + " cost:" + (SystemClock.uptimeMillis() - jUptimeMillis), new Object[0]);
            concurrentHashMap.clear();
        } catch (Exception e16) {
            o.f344523c.e("Experience", "%s", e16.toString());
        }
    }
}
