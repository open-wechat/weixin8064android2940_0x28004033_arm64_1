package t5;

import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;
import kotlinx.coroutines.b3;
import kotlinx.coroutines.q2;

/* loaded from: classes11.dex */
public final class u implements ma.a {

    /* renamed from: d, reason: collision with root package name */
    public final e6.m f361525d;

    public u(q2 job, e6.m underlying, int i16, kotlin.jvm.internal.i iVar) {
        underlying = (i16 & 2) != 0 ? new e6.m() : underlying;
        kotlin.jvm.internal.o.g(job, "job");
        kotlin.jvm.internal.o.g(underlying, "underlying");
        this.f361525d = underlying;
        ((b3) job).N(new t(this));
    }

    @Override // ma.a
    public void addListener(Runnable runnable, Executor executor) {
        this.f361525d.addListener(runnable, executor);
    }

    @Override // java.util.concurrent.Future
    public boolean cancel(boolean z16) {
        return this.f361525d.cancel(z16);
    }

    @Override // java.util.concurrent.Future
    public Object get() {
        return this.f361525d.get();
    }

    @Override // java.util.concurrent.Future
    public boolean isCancelled() {
        return this.f361525d.f218953d instanceof e6.c;
    }

    @Override // java.util.concurrent.Future
    public boolean isDone() {
        return this.f361525d.isDone();
    }

    @Override // java.util.concurrent.Future
    public Object get(long j16, TimeUnit timeUnit) {
        return this.f361525d.get(j16, timeUnit);
    }
}
