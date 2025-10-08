package jk;

import java.util.concurrent.Executor;
import rd5.t0;

/* loaded from: classes11.dex */
public final class q implements Executor {
    public q(w wVar) {
    }

    @Override // java.util.concurrent.Executor
    public void execute(Runnable runnable) {
        if (runnable != null) {
            ((t0) t0.f344539d).B(runnable);
        }
    }
}
