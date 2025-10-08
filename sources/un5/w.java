package un5;

import com.tencent.wcdb.core.Database;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicLong;

/* loaded from: classes14.dex */
public final class w extends rn5.r implements wn5.b {

    /* renamed from: i */
    public final AtomicLong f374511i;

    /* renamed from: m */
    public final rn5.r f374512m;

    /* renamed from: o */
    public final wn5.c f374514o;

    /* renamed from: q */
    public final tn5.a f374516q;

    /* renamed from: r */
    public final rn5.b f374517r;

    /* renamed from: h */
    public final ConcurrentLinkedQueue f374510h = new ConcurrentLinkedQueue();

    /* renamed from: n */
    public final AtomicBoolean f374513n = new AtomicBoolean(false);

    /* renamed from: p */
    public final j f374515p = j.f374470a;

    public w(rn5.r rVar, Long l16, tn5.a aVar, rn5.b bVar) {
        this.f374512m = rVar;
        this.f374511i = l16 != null ? new AtomicLong(l16.longValue()) : null;
        this.f374516q = aVar;
        this.f374514o = new wn5.c(this);
        this.f374517r = bVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:65:0x003d  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x0050 A[SYNTHETIC] */
    @Override // rn5.m
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void a(java.lang.Object r10) {
        /*
            r9 = this;
            java.util.concurrent.ConcurrentLinkedQueue r0 = r9.f374510h
            wn5.c r1 = r9.f374514o
            r2 = 1
            java.util.concurrent.atomic.AtomicLong r3 = r9.f374511i
            if (r3 != 0) goto La
            goto L5c
        La:
            long r4 = r3.get()
            r6 = 0
            int r6 = (r4 > r6 ? 1 : (r4 == r6 ? 0 : -1))
            if (r6 > 0) goto L52
            r6 = 0
            rn5.b r7 = r9.f374517r     // Catch: sn5.g -> L2c
            boolean r7 = r7.a()     // Catch: sn5.g -> L2c
            if (r7 == 0) goto L3d
            java.lang.Object r7 = r0.poll()     // Catch: sn5.g -> L2c
            if (r3 == 0) goto L28
            if (r7 == 0) goto L28
            r3.incrementAndGet()     // Catch: sn5.g -> L2c
        L28:
            if (r7 == 0) goto L3d
            r7 = r2
            goto L3e
        L2c:
            r7 = move-exception
            java.util.concurrent.atomic.AtomicBoolean r8 = r9.f374513n
            boolean r8 = r8.compareAndSet(r6, r2)
            if (r8 == 0) goto L3d
            r9.c()
            rn5.r r8 = r9.f374512m
            r8.onError(r7)
        L3d:
            r7 = r6
        L3e:
            tn5.a r8 = r9.f374516q
            if (r8 == 0) goto L4e
            r8.call()     // Catch: java.lang.Throwable -> L46
            goto L4e
        L46:
            r2 = move-exception
            sn5.f.b(r2)
            r1.b(r2)
            goto L50
        L4e:
            if (r7 != 0) goto L52
        L50:
            r2 = r6
            goto L5c
        L52:
            r6 = 1
            long r6 = r4 - r6
            boolean r4 = r3.compareAndSet(r4, r6)
            if (r4 == 0) goto La
        L5c:
            if (r2 != 0) goto L5f
            return
        L5f:
            un5.j r2 = r9.f374515p
            r2.getClass()
            if (r10 != 0) goto L68
            java.lang.Object r10 = un5.j.f374472c
        L68:
            r0.offer(r10)
            r1.a()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: un5.w.a(java.lang.Object):void");
    }

    @Override // rn5.m
    public void d() {
        if (this.f374513n.get()) {
            return;
        }
        wn5.c cVar = this.f374514o;
        cVar.f394032e = true;
        cVar.a();
    }

    @Override // rn5.r
    public void f() {
        g(Database.DictDefaultMatchValue);
    }

    @Override // rn5.m
    public void onError(Throwable th6) {
        if (this.f374513n.get()) {
            return;
        }
        this.f374514o.b(th6);
    }
}
