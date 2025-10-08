package ao5;

import rn5.p;
import rx.schedulers.TestScheduler;

/* loaded from: classes14.dex */
public final class e {

    /* renamed from: a, reason: collision with root package name */
    public final long f8320a;

    /* renamed from: b, reason: collision with root package name */
    public final tn5.a f8321b;

    /* renamed from: c, reason: collision with root package name */
    public final p f8322c;

    /* renamed from: d, reason: collision with root package name */
    public final long f8323d;

    public e(p pVar, long j16, tn5.a aVar) {
        long j17 = TestScheduler.f350579g;
        TestScheduler.f350579g = 1 + j17;
        this.f8323d = j17;
        this.f8320a = j16;
        this.f8321b = aVar;
        this.f8322c = pVar;
    }

    public String toString() {
        return String.format("TimedAction(time = %d, action = %s)", Long.valueOf(this.f8320a), this.f8321b.toString());
    }
}
