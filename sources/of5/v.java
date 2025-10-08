package of5;

import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import kotlinx.coroutines.e2;

/* loaded from: classes9.dex */
public final class v extends e2 {

    /* renamed from: e, reason: collision with root package name */
    public final oh5.g f319429e = oh5.h.a(u.f319428d);

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        ((ExecutorService) ((oh5.n) this.f319429e).getValue()).shutdown();
    }

    @Override // kotlinx.coroutines.o0
    public void t(th5.l context, Runnable block) {
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(block, "block");
        ((ExecutorService) ((oh5.n) this.f319429e).getValue()).execute(block);
    }

    @Override // kotlinx.coroutines.e2
    public Executor z() {
        return (ExecutorService) ((oh5.n) this.f319429e).getValue();
    }
}
