package je;

import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes4.dex */
public final class c {

    /* renamed from: a, reason: collision with root package name */
    public final Runnable f279551a;

    /* renamed from: b, reason: collision with root package name */
    public final AtomicInteger f279552b;

    public c(Runnable runnable, int i16) {
        this.f279551a = runnable;
        if (!(i16 > 0)) {
            throw new IllegalArgumentException("count <= 0".toString());
        }
        this.f279552b = new AtomicInteger(i16);
    }

    public final void a() {
        Runnable runnable;
        if (this.f279552b.decrementAndGet() != 0 || (runnable = this.f279551a) == null) {
            return;
        }
        runnable.run();
    }
}
