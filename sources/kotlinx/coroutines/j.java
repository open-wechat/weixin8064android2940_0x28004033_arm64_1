package kotlinx.coroutines;

import java.util.concurrent.locks.LockSupport;

/* loaded from: classes12.dex */
public final class j extends a {

    /* renamed from: f, reason: collision with root package name */
    public final Thread f293191f;

    /* renamed from: g, reason: collision with root package name */
    public final v1 f293192g;

    public j(th5.l lVar, Thread thread, v1 v1Var) {
        super(lVar, true, true);
        this.f293191f = thread;
        this.f293192g = v1Var;
    }

    @Override // kotlinx.coroutines.b3
    public void r(Object obj) {
        Thread threadCurrentThread = Thread.currentThread();
        Thread thread = this.f293191f;
        if (kotlin.jvm.internal.o.b(threadCurrentThread, thread)) {
            return;
        }
        LockSupport.unpark(thread);
    }
}
