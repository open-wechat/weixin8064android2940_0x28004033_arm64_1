package io1;

import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes6.dex */
public final class g0 implements ThreadFactory {

    /* renamed from: d, reason: collision with root package name */
    public final String f271517d;

    /* renamed from: e, reason: collision with root package name */
    public final AtomicInteger f271518e;

    public g0(String prefix) {
        kotlin.jvm.internal.o.g(prefix, "prefix");
        this.f271517d = prefix;
        this.f271518e = new AtomicInteger(0);
    }

    @Override // java.util.concurrent.ThreadFactory
    public Thread newThread(Runnable r16) {
        kotlin.jvm.internal.o.g(r16, "r");
        return new Thread(r16, this.f271517d + '-' + this.f271518e.incrementAndGet());
    }
}
