package fe5;

import android.os.Handler;
import android.os.Looper;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;

/* loaded from: classes11.dex */
public class i implements Future {

    /* renamed from: e, reason: collision with root package name */
    public static final Handler f228436e = new Handler(Looper.getMainLooper());

    /* renamed from: d, reason: collision with root package name */
    public final Future f228437d;

    public i(Future future) {
        this.f228437d = future;
    }

    @Override // java.util.concurrent.Future
    public boolean cancel(boolean z16) {
        if (z16) {
            f228436e.postAtFrontOfQueue(new h(new UnsupportedOperationException("Cannot cancel a main thread FutureTask with parameter 'mayInterruptIfRunning' equals to true.")));
        }
        return this.f228437d.cancel(z16);
    }

    @Override // java.util.concurrent.Future
    public Object get() {
        return this.f228437d.get();
    }

    @Override // java.util.concurrent.Future
    public boolean isCancelled() {
        return this.f228437d.isCancelled();
    }

    @Override // java.util.concurrent.Future
    public boolean isDone() {
        return this.f228437d.isDone();
    }

    @Override // java.util.concurrent.Future
    public Object get(long j16, TimeUnit timeUnit) {
        return this.f228437d.get(j16, timeUnit);
    }
}
