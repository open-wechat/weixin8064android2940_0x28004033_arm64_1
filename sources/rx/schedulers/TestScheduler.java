package rx.schedulers;

import ao5.a;
import ao5.d;
import ao5.e;
import java.util.PriorityQueue;
import java.util.Queue;
import java.util.concurrent.TimeUnit;
import rn5.p;
import rn5.q;

/* loaded from: classes14.dex */
public class TestScheduler extends q {

    /* renamed from: g */
    public static long f350579g;

    /* renamed from: e */
    public final Queue f350580e = new PriorityQueue(11, new a());

    /* renamed from: f */
    public long f350581f;

    public final void a(long j16) {
        while (true) {
            Queue queue = this.f350580e;
            if (queue.isEmpty()) {
                break;
            }
            e eVar = (e) ((PriorityQueue) queue).peek();
            long j17 = eVar.f8320a;
            if (j17 > j16) {
                break;
            }
            if (j17 == 0) {
                j17 = this.f350581f;
            }
            this.f350581f = j17;
            queue.remove();
            if (!eVar.f8322c.b()) {
                eVar.f8321b.call();
            }
        }
        this.f350581f = j16;
    }

    public void advanceTimeBy(long j16, TimeUnit timeUnit) {
        advanceTimeTo(this.f350581f + timeUnit.toNanos(j16), TimeUnit.NANOSECONDS);
    }

    public void advanceTimeTo(long j16, TimeUnit timeUnit) {
        a(timeUnit.toNanos(j16));
    }

    @Override // rn5.q
    public p createWorker() {
        return new d(this);
    }

    @Override // rn5.q
    public long now() {
        return TimeUnit.NANOSECONDS.toMillis(this.f350581f);
    }

    public void triggerActions() {
        a(this.f350581f);
    }
}
