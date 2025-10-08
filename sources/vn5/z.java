package vn5;

import java.util.concurrent.Future;

/* loaded from: classes14.dex */
public final class z implements rn5.s {

    /* renamed from: d, reason: collision with root package name */
    public final Future f385199d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ c0 f385200e;

    public z(c0 c0Var, Future future) {
        this.f385200e = c0Var;
        this.f385199d = future;
    }

    @Override // rn5.s
    public boolean b() {
        return this.f385199d.isCancelled();
    }

    @Override // rn5.s
    public void c() {
        Object obj = this.f385200e.get();
        Thread threadCurrentThread = Thread.currentThread();
        Future future = this.f385199d;
        if (obj != threadCurrentThread) {
            future.cancel(true);
        } else {
            future.cancel(false);
        }
    }
}
