package wd5;

import rd5.o;

/* loaded from: classes11.dex */
public final class a implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ Runnable f391263d;

    public a(Runnable runnable) {
        this.f391263d = runnable;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.f391263d.run();
        o.f344522b.b(Thread.currentThread(), Thread.currentThread().getName(), Thread.currentThread().getId());
    }
}
