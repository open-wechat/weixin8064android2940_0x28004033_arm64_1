package vn5;

import java.util.concurrent.Executor;

/* loaded from: classes14.dex */
public final class q extends rn5.q {

    /* renamed from: e */
    public final Executor f385178e;

    public q(Executor executor) {
        this.f385178e = executor;
    }

    @Override // rn5.q
    public rn5.p createWorker() {
        return new p(this.f385178e);
    }
}
