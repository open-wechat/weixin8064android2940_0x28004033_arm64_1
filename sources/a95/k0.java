package a95;

import java.util.concurrent.Executor;

/* loaded from: classes13.dex */
public final class k0 implements Executor {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ a1 f1878d;

    public k0(a1 a1Var) {
        this.f1878d = a1Var;
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        kotlinx.coroutines.l.d((kotlinx.coroutines.x0) this.f1878d.f1814d.f236925h.getValue(), null, null, new j0(runnable, null), 3, null);
    }
}
