package v55;

import java.util.Collection;
import java.util.concurrent.ForkJoinPool;
import java.util.concurrent.Future;

/* loaded from: classes8.dex */
public class x implements ForkJoinPool.ManagedBlocker {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Collection f378998a;

    public x(Collection collection) {
        this.f378998a = collection;
    }

    @Override // java.util.concurrent.ForkJoinPool.ManagedBlocker
    public boolean block() {
        for (Future future : this.f378998a) {
            if (future != null) {
                try {
                    future.get();
                } catch (InterruptedException unused) {
                } catch (Throwable th6) {
                    throw new IllegalStateException(th6);
                }
            }
        }
        return true;
    }

    @Override // java.util.concurrent.ForkJoinPool.ManagedBlocker
    public boolean isReleasable() {
        for (Future future : this.f378998a) {
            if (future != null && !future.isCancelled() && !future.isDone()) {
                return false;
            }
        }
        return true;
    }
}
