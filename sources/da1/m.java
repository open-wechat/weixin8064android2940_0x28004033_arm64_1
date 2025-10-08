package da1;

import java.util.Objects;
import java.util.concurrent.Executor;
import rd5.t0;
import rd5.u0;

/* loaded from: classes.dex */
public class m implements Executor {
    @Override // java.util.concurrent.Executor
    public void execute(Runnable runnable) {
        u0 u0Var = t0.f344539d;
        Objects.requireNonNull(runnable);
        ((t0) u0Var).g(runnable);
    }

    public String toString() {
        return "ThreadPoolExecutor@" + hashCode();
    }
}
