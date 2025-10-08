package de5;

import java.util.concurrent.Future;

/* loaded from: classes13.dex */
public abstract class b implements Runnable, d, g, j {

    /* renamed from: d, reason: collision with root package name */
    public Future f210798d;

    @Override // de5.f
    public boolean a() {
        return !(this instanceof ce0.f);
    }

    public boolean b() {
        Future future = this.f210798d;
        if (future == null || future.isDone()) {
            return false;
        }
        return this.f210798d.cancel(false);
    }

    public boolean c(boolean z16) {
        Future future = this.f210798d;
        if (future == null || future.isDone()) {
            return false;
        }
        return this.f210798d.cancel(z16);
    }

    public boolean d() {
        Future future = this.f210798d;
        if (future == null) {
            return false;
        }
        return future.isDone();
    }

    @Override // de5.d
    public void f(Future future) {
        this.f210798d = future;
    }
}
