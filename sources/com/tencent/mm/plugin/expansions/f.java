package com.tencent.mm.plugin.expansions;

import java.util.concurrent.CountDownLatch;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* loaded from: classes11.dex */
public final class f implements Future {

    /* renamed from: d, reason: collision with root package name */
    public final CountDownLatch f94203d = new CountDownLatch(1);

    /* renamed from: e, reason: collision with root package name */
    public Object f94204e;

    @Override // java.util.concurrent.Future
    public boolean cancel(boolean z16) {
        return false;
    }

    @Override // java.util.concurrent.Future
    public Object get() throws InterruptedException {
        this.f94203d.await();
        return this.f94204e;
    }

    @Override // java.util.concurrent.Future
    public boolean isCancelled() {
        return false;
    }

    @Override // java.util.concurrent.Future
    public boolean isDone() {
        return this.f94203d.getCount() == 0;
    }

    @Override // java.util.concurrent.Future
    public Object get(long j16, TimeUnit timeUnit) throws TimeoutException {
        if (this.f94203d.await(j16, timeUnit)) {
            return this.f94204e;
        }
        throw new TimeoutException();
    }
}
