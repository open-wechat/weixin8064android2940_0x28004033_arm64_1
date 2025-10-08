package jo1;

import java.util.concurrent.Future;
import java.util.concurrent.FutureTask;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.TimeUnit;

/* loaded from: classes11.dex */
public final class f implements Future {

    /* renamed from: d, reason: collision with root package name */
    public final LinkedBlockingQueue f281563d = new LinkedBlockingQueue(1);

    /* renamed from: e, reason: collision with root package name */
    public final FutureTask f281564e = new FutureTask(new e(this));

    public final boolean a(Object obj) {
        boolean zOffer = this.f281563d.offer(new c(obj));
        if (zOffer) {
            this.f281564e.run();
        }
        return zOffer;
    }

    @Override // java.util.concurrent.Future
    public boolean cancel(boolean z16) {
        boolean zOffer = this.f281563d.offer(b.f281560a);
        if (zOffer) {
            this.f281564e.cancel(z16);
        }
        return zOffer;
    }

    @Override // java.util.concurrent.Future
    public Object get() {
        return this.f281564e.get();
    }

    @Override // java.util.concurrent.Future
    public boolean isCancelled() {
        return kotlin.jvm.internal.o.b(this.f281563d.peek(), b.f281560a);
    }

    @Override // java.util.concurrent.Future
    public boolean isDone() {
        return !this.f281563d.isEmpty();
    }

    @Override // java.util.concurrent.Future
    public Object get(long j16, TimeUnit unit) {
        kotlin.jvm.internal.o.g(unit, "unit");
        return this.f281564e.get(j16, unit);
    }
}
