package kotlinx.coroutines;

import java.util.concurrent.Executor;

/* loaded from: classes12.dex */
public final class o1 implements Executor {

    /* renamed from: d */
    public final o0 f293210d;

    public o1(o0 o0Var) {
        this.f293210d = o0Var;
    }

    @Override // java.util.concurrent.Executor
    public void execute(Runnable runnable) {
        this.f293210d.t(th5.m.f364638d, runnable);
    }

    public String toString() {
        return this.f293210d.toString();
    }
}
