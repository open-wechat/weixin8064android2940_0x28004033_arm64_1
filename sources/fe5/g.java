package fe5;

import java.util.Objects;
import java.util.concurrent.Future;
import rd5.t0;

/* loaded from: classes6.dex */
public enum g implements a {
    INSTANCE;

    @Override // fe5.a
    public Future a(Runnable runnable) {
        return ((t0) t0.f344539d).B(runnable);
    }

    @Override // fe5.a
    public Future b(Runnable runnable, String str) {
        t0 t0Var = (t0) t0.f344539d;
        t0Var.getClass();
        Objects.requireNonNull(runnable);
        return t0Var.k(runnable, 0L, str);
    }

    @Override // fe5.a
    public Future c(Runnable runnable, long j16) {
        return ((t0) t0.f344539d).j(runnable, j16);
    }

    @Override // fe5.a
    public Future execute(Runnable runnable) {
        t0 t0Var = (t0) t0.f344539d;
        t0Var.getClass();
        Objects.requireNonNull(runnable);
        return t0Var.j(runnable, 0L);
    }
}
