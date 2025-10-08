package jk5;

import java.util.concurrent.locks.Lock;

/* loaded from: classes14.dex */
public class b implements z {

    /* renamed from: b, reason: collision with root package name */
    public final Lock f280803b;

    public b(Lock lock) {
        kotlin.jvm.internal.o.g(lock, "lock");
        this.f280803b = lock;
    }

    @Override // jk5.z
    public void lock() {
        this.f280803b.lock();
    }

    @Override // jk5.z
    public void unlock() {
        this.f280803b.unlock();
    }
}
