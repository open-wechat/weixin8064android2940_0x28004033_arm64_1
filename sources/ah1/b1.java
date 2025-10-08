package ah1;

import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes6.dex */
public final class b1 implements ThreadFactory {

    /* renamed from: d, reason: collision with root package name */
    public final String f3317d;

    /* renamed from: e, reason: collision with root package name */
    public final AtomicInteger f3318e;

    public b1(String prefix) {
        kotlin.jvm.internal.o.g(prefix, "prefix");
        this.f3317d = prefix;
        this.f3318e = new AtomicInteger(0);
    }

    @Override // java.util.concurrent.ThreadFactory
    public Thread newThread(Runnable r16) {
        kotlin.jvm.internal.o.g(r16, "r");
        return new Thread(r16, this.f3317d + '-' + this.f3318e.incrementAndGet());
    }
}
