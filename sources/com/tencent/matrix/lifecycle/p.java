package com.tencent.matrix.lifecycle;

import java.util.concurrent.Executor;

/* loaded from: classes6.dex */
public final class p {

    /* renamed from: a, reason: collision with root package name */
    public final Executor f34182a;

    /* renamed from: b, reason: collision with root package name */
    public final int f34183b;

    /* renamed from: c, reason: collision with root package name */
    public final long f34184c;

    /* renamed from: d, reason: collision with root package name */
    public final di5.p f34185d;

    /* renamed from: e, reason: collision with root package name */
    public final di5.q f34186e;

    public p(Executor executor, int i16, long j16, di5.p onHeavyTaskDetected, di5.q onWorkerBlocked) {
        kotlin.jvm.internal.o.g(onHeavyTaskDetected, "onHeavyTaskDetected");
        kotlin.jvm.internal.o.g(onWorkerBlocked, "onWorkerBlocked");
        this.f34182a = executor;
        this.f34183b = i16;
        this.f34184c = j16;
        this.f34185d = onHeavyTaskDetected;
        this.f34186e = onWorkerBlocked;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof p)) {
            return false;
        }
        p pVar = (p) obj;
        return kotlin.jvm.internal.o.b(this.f34182a, pVar.f34182a) && this.f34183b == pVar.f34183b && this.f34184c == pVar.f34184c && kotlin.jvm.internal.o.b(this.f34185d, pVar.f34185d) && kotlin.jvm.internal.o.b(this.f34186e, pVar.f34186e);
    }

    public int hashCode() {
        Executor executor = this.f34182a;
        int iHashCode = (((executor != null ? executor.hashCode() : 0) * 31) + this.f34183b) * 31;
        long j16 = this.f34184c;
        int i16 = (iHashCode + ((int) (j16 ^ (j16 >>> 32)))) * 31;
        di5.p pVar = this.f34185d;
        int iHashCode2 = (i16 + (pVar != null ? pVar.hashCode() : 0)) * 31;
        di5.q qVar = this.f34186e;
        return iHashCode2 + (qVar != null ? qVar.hashCode() : 0);
    }

    public String toString() {
        return "LifecycleThreadConfig(externalExecutor=" + this.f34182a + ", maxPoolSize=" + this.f34183b + ", keepAliveSeconds=" + this.f34184c + ", onHeavyTaskDetected=" + this.f34185d + ", onWorkerBlocked=" + this.f34186e + ")";
    }

    public /* synthetic */ p(Executor executor, int i16, long j16, di5.p pVar, di5.q qVar, int i17, kotlin.jvm.internal.i iVar) {
        this((i17 & 1) != 0 ? null : executor, (i17 & 2) != 0 ? 5 : i16, (i17 & 4) != 0 ? 30L : j16, (i17 & 8) != 0 ? n.f34117d : pVar, (i17 & 16) != 0 ? o.f34118d : qVar);
    }
}
