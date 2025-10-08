package com.tencent.matrix.lifecycle.supervisor;

/* loaded from: classes11.dex */
public final class f0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ g0 f34251d;

    public f0(g0 g0Var) {
        this.f34251d = g0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        vi.j.c(d0.f34247k.b(), "SubordinatePacemaker: callback when foreground", new Object[0]);
        this.f34251d.f34252d.invoke();
    }
}
