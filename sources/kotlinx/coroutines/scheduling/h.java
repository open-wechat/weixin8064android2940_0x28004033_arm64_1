package kotlinx.coroutines.scheduling;

import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import kotlinx.coroutines.e2;

/* loaded from: classes12.dex */
public abstract class h extends e2 {

    /* renamed from: e, reason: collision with root package name */
    public final c f293257e;

    public h(int i16, int i17, long j16, String str) {
        this.f293257e = new c(i16, i17, j16, str);
    }

    @Override // kotlinx.coroutines.o0
    public void t(th5.l lVar, Runnable runnable) {
        AtomicLongFieldUpdater atomicLongFieldUpdater = c.f293242n;
        this.f293257e.b(runnable, n.f293265f, false);
    }

    @Override // kotlinx.coroutines.o0
    public void u(th5.l lVar, Runnable runnable) {
        AtomicLongFieldUpdater atomicLongFieldUpdater = c.f293242n;
        this.f293257e.b(runnable, n.f293265f, true);
    }

    @Override // kotlinx.coroutines.e2
    public Executor z() {
        return this.f293257e;
    }
}
