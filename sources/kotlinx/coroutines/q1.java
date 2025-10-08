package kotlinx.coroutines;

import java.util.concurrent.Future;

/* loaded from: classes6.dex */
public final class q1 implements r1 {

    /* renamed from: d, reason: collision with root package name */
    public final Future f293218d;

    public q1(Future future) {
        this.f293218d = future;
    }

    @Override // kotlinx.coroutines.r1
    public void dispose() {
        this.f293218d.cancel(false);
    }

    public String toString() {
        return "DisposableFutureHandle[" + this.f293218d + ']';
    }
}
