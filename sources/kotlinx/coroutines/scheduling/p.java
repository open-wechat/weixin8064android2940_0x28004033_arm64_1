package kotlinx.coroutines.scheduling;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceArray;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* loaded from: classes12.dex */
public final class p {

    /* renamed from: b, reason: collision with root package name */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f293268b = AtomicReferenceFieldUpdater.newUpdater(p.class, Object.class, "lastScheduledTask");

    /* renamed from: c, reason: collision with root package name */
    public static final /* synthetic */ AtomicIntegerFieldUpdater f293269c = AtomicIntegerFieldUpdater.newUpdater(p.class, "producerIndex");

    /* renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ AtomicIntegerFieldUpdater f293270d = AtomicIntegerFieldUpdater.newUpdater(p.class, "consumerIndex");

    /* renamed from: e, reason: collision with root package name */
    public static final /* synthetic */ AtomicIntegerFieldUpdater f293271e = AtomicIntegerFieldUpdater.newUpdater(p.class, "blockingTasksInBuffer");

    /* renamed from: a, reason: collision with root package name */
    public final AtomicReferenceArray f293272a = new AtomicReferenceArray(128);
    private volatile /* synthetic */ Object lastScheduledTask = null;
    private volatile /* synthetic */ int producerIndex = 0;
    private volatile /* synthetic */ int consumerIndex = 0;
    private volatile /* synthetic */ int blockingTasksInBuffer = 0;

    public final j a(j jVar, boolean z16) {
        if (z16) {
            return b(jVar);
        }
        j jVar2 = (j) f293268b.getAndSet(this, jVar);
        if (jVar2 == null) {
            return null;
        }
        return b(jVar2);
    }

    public final j b(j jVar) {
        if (((l) jVar.taskContext).f293258a == 1) {
            f293271e.incrementAndGet(this);
        }
        if (this.producerIndex - this.consumerIndex == 127) {
            return jVar;
        }
        int i16 = this.producerIndex & 127;
        while (this.f293272a.get(i16) != null) {
            Thread.yield();
        }
        this.f293272a.lazySet(i16, jVar);
        f293269c.incrementAndGet(this);
        return null;
    }

    public final int c() {
        return this.lastScheduledTask != null ? (this.producerIndex - this.consumerIndex) + 1 : this.producerIndex - this.consumerIndex;
    }

    public final j d() {
        j jVar;
        while (true) {
            int i16 = this.consumerIndex;
            if (i16 - this.producerIndex == 0) {
                return null;
            }
            int i17 = i16 & 127;
            if (f293270d.compareAndSet(this, i16, i16 + 1) && (jVar = (j) this.f293272a.getAndSet(i17, null)) != null) {
                if (((l) jVar.taskContext).f293258a == 1) {
                    f293271e.decrementAndGet(this);
                }
                return jVar;
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:25:0x0048, code lost:
    
        return f(r9, true);
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final long e(kotlinx.coroutines.scheduling.p r9) {
        /*
            r8 = this;
            int r0 = r9.consumerIndex
            int r1 = r9.producerIndex
            java.util.concurrent.atomic.AtomicReferenceArray r2 = r9.f293272a
        L6:
            r3 = 1
            if (r0 == r1) goto L44
            r4 = r0 & 127(0x7f, float:1.78E-43)
            int r5 = r9.blockingTasksInBuffer
            if (r5 == 0) goto L44
            java.lang.Object r5 = r2.get(r4)
            kotlinx.coroutines.scheduling.j r5 = (kotlinx.coroutines.scheduling.j) r5
            if (r5 == 0) goto L41
            kotlinx.coroutines.scheduling.k r6 = r5.taskContext
            kotlinx.coroutines.scheduling.l r6 = (kotlinx.coroutines.scheduling.l) r6
            int r6 = r6.f293258a
            r7 = 0
            if (r6 != r3) goto L22
            r6 = r3
            goto L23
        L22:
            r6 = r7
        L23:
            if (r6 == 0) goto L41
        L25:
            r6 = 0
            boolean r6 = r2.compareAndSet(r4, r5, r6)
            if (r6 == 0) goto L2d
            goto L34
        L2d:
            java.lang.Object r6 = r2.get(r4)
            if (r6 == r5) goto L25
            r3 = r7
        L34:
            if (r3 == 0) goto L41
            java.util.concurrent.atomic.AtomicIntegerFieldUpdater r0 = kotlinx.coroutines.scheduling.p.f293271e
            r0.decrementAndGet(r9)
            r8.a(r5, r7)
            r0 = -1
            return r0
        L41:
            int r0 = r0 + 1
            goto L6
        L44:
            long r0 = r8.f(r9, r3)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.scheduling.p.e(kotlinx.coroutines.scheduling.p):long");
    }

    public final long f(p pVar, boolean z16) {
        j jVar;
        boolean z17;
        do {
            jVar = (j) pVar.lastScheduledTask;
            if (jVar != null) {
                z17 = true;
                if (z16) {
                    if (!(((l) jVar.taskContext).f293258a == 1)) {
                        return -2L;
                    }
                }
                ((g) n.f293264e).getClass();
                long jNanoTime = System.nanoTime() - jVar.submissionTime;
                long j16 = n.f293260a;
                if (jNanoTime >= j16) {
                    AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f293268b;
                    while (true) {
                        if (atomicReferenceFieldUpdater.compareAndSet(pVar, jVar, null)) {
                            break;
                        }
                        if (atomicReferenceFieldUpdater.get(pVar) != jVar) {
                            z17 = false;
                            break;
                        }
                    }
                } else {
                    return j16 - jNanoTime;
                }
            } else {
                return -2L;
            }
        } while (!z17);
        a(jVar, false);
        return -1L;
    }
}
