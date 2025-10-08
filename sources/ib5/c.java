package ib5;

import android.os.AsyncTask;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes11.dex */
public class c implements Executor {

    /* renamed from: d, reason: collision with root package name */
    public final Executor f269220d;

    public c() {
        AtomicInteger atomicInteger = d.f269221a;
        this.f269220d = AsyncTask.THREAD_POOL_EXECUTOR;
    }

    @Override // java.util.concurrent.Executor
    public void execute(Runnable runnable) {
        if (runnable != null) {
            this.f269220d.execute(new d.a(runnable));
        }
    }
}
