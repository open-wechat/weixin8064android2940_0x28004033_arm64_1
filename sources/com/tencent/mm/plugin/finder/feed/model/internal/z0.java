package com.tencent.mm.plugin.finder.feed.model.internal;

import android.os.SystemClock;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.ReentrantLock;

/* loaded from: classes2.dex */
public final class z0 implements s0 {

    /* renamed from: a, reason: collision with root package name */
    public final long f102208a;

    /* renamed from: b, reason: collision with root package name */
    public volatile boolean f102209b;

    /* renamed from: c, reason: collision with root package name */
    public volatile IResponse f102210c;

    /* renamed from: d, reason: collision with root package name */
    public final ReentrantLock f102211d;

    /* renamed from: e, reason: collision with root package name */
    public final Condition f102212e;

    public z0(long j16, int i16, kotlin.jvm.internal.i iVar) {
        this.f102208a = (i16 & 1) != 0 ? 0L : j16;
        ReentrantLock reentrantLock = new ReentrantLock();
        this.f102211d = reentrantLock;
        this.f102212e = reentrantLock.newCondition();
    }

    public final boolean a() {
        try {
            this.f102211d.lock();
            boolean z16 = this.f102210c != null;
            this.f102210c = null;
            return z16;
        } finally {
            this.f102211d.unlock();
        }
    }

    public void b(di5.l call) {
        kotlin.jvm.internal.o.g(call, "call");
        this.f102211d.lock();
        try {
            if (this.f102209b) {
                long jUptimeMillis = SystemClock.uptimeMillis();
                this.f102212e.await(1L, TimeUnit.MINUTES);
                long jUptimeMillis2 = this.f102208a - (SystemClock.uptimeMillis() - jUptimeMillis);
                if (jUptimeMillis2 > 0) {
                    this.f102212e.await(jUptimeMillis2, TimeUnit.MILLISECONDS);
                }
            } else if (this.f102210c != null) {
                long j16 = this.f102208a;
                if (j16 > 0) {
                    this.f102212e.await(j16, TimeUnit.MILLISECONDS);
                }
            }
            this.f102211d.unlock();
            IResponse iResponse = this.f102210c;
            this.f102210c = null;
            call.invoke(iResponse);
        } catch (Throwable th6) {
            this.f102211d.unlock();
            throw th6;
        }
    }

    public void c(di5.a call) {
        kotlin.jvm.internal.o.g(call, "call");
        this.f102211d.lock();
        try {
            this.f102209b = true;
            this.f102211d.unlock();
            call.invoke();
        } catch (Throwable th6) {
            this.f102211d.unlock();
            throw th6;
        }
    }

    public void d(IResponse response) {
        kotlin.jvm.internal.o.g(response, "response");
        this.f102211d.lock();
        try {
            this.f102210c = response;
            this.f102212e.signalAll();
        } finally {
            this.f102209b = false;
            this.f102211d.unlock();
        }
    }
}
