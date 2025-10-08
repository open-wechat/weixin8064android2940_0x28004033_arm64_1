package vn5;

import java.util.concurrent.ThreadFactory;

/* loaded from: classes14.dex */
public final class w extends rn5.q {

    /* renamed from: e, reason: collision with root package name */
    public final ThreadFactory f385190e;

    public w(ThreadFactory threadFactory) {
        this.f385190e = threadFactory;
    }

    @Override // rn5.q
    public rn5.p createWorker() {
        return new y(this.f385190e);
    }
}
