package wd5;

import rd5.o;

/* loaded from: classes11.dex */
public final class c implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Runnable f391264d;

    public c(Runnable runnable) {
        this.f391264d = runnable;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.f391264d.run();
        o.f344522b.b(Thread.currentThread(), Thread.currentThread().getName(), Thread.currentThread().getId());
    }
}
