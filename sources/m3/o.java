package m3;

import java.lang.ref.WeakReference;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;

/* loaded from: classes14.dex */
public final class o implements ma.a {

    /* renamed from: d */
    public final WeakReference f302104d;

    /* renamed from: e */
    public final j f302105e = new n(this);

    public o(k kVar) {
        this.f302104d = new WeakReference(kVar);
    }

    @Override // ma.a
    public void addListener(Runnable runnable, Executor executor) {
        this.f302105e.addListener(runnable, executor);
    }

    @Override // java.util.concurrent.Future
    public boolean cancel(boolean z16) {
        k kVar = (k) this.f302104d.get();
        boolean zCancel = this.f302105e.cancel(z16);
        if (zCancel && kVar != null) {
            kVar.f302099a = null;
            kVar.f302100b = null;
            kVar.f302101c.i(null);
        }
        return zCancel;
    }

    @Override // java.util.concurrent.Future
    public Object get() {
        return this.f302105e.get();
    }

    @Override // java.util.concurrent.Future
    public boolean isCancelled() {
        return this.f302105e.f302096d instanceof c;
    }

    @Override // java.util.concurrent.Future
    public boolean isDone() {
        return this.f302105e.isDone();
    }

    public String toString() {
        return this.f302105e.toString();
    }

    @Override // java.util.concurrent.Future
    public Object get(long j16, TimeUnit timeUnit) {
        return this.f302105e.get(j16, timeUnit);
    }
}
