package kotlinx.coroutines.scheduling;

import java.util.concurrent.Executor;
import kotlinx.coroutines.e2;
import kotlinx.coroutines.internal.m0;
import kotlinx.coroutines.internal.n0;
import kotlinx.coroutines.o0;

/* loaded from: classes12.dex */
public final class d extends e2 implements Executor {

    /* renamed from: e, reason: collision with root package name */
    public static final d f293253e = new d();

    /* renamed from: f, reason: collision with root package name */
    public static final o0 f293254f;

    static {
        o oVar = o.f293267e;
        int i16 = n0.f293160a;
        if (64 >= i16) {
            i16 = 64;
        }
        f293254f = oVar.y(m0.b("kotlinx.coroutines.io.parallelism", i16, 0, 0, 12, null));
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        throw new IllegalStateException("Cannot be invoked on Dispatchers.IO".toString());
    }

    @Override // java.util.concurrent.Executor
    public void execute(Runnable runnable) {
        t(th5.m.f364638d, runnable);
    }

    @Override // kotlinx.coroutines.o0
    public void t(th5.l lVar, Runnable runnable) {
        f293254f.t(lVar, runnable);
    }

    @Override // kotlinx.coroutines.o0
    public String toString() {
        return "Dispatchers.IO";
    }

    @Override // kotlinx.coroutines.o0
    public void u(th5.l lVar, Runnable runnable) {
        f293254f.u(lVar, runnable);
    }

    @Override // kotlinx.coroutines.o0
    public o0 y(int i16) {
        return o.f293267e.y(i16);
    }

    @Override // kotlinx.coroutines.e2
    public Executor z() {
        return this;
    }
}
