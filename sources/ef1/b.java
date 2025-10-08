package ef1;

import java.util.concurrent.Executor;

/* loaded from: classes6.dex */
public final class b implements Executor {

    /* renamed from: d, reason: collision with root package name */
    public static final b f220818d = new b();

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        runnable.run();
    }
}
