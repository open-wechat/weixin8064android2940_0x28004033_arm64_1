package com.tencent.liteav.base.b;

import android.os.SystemClock;

/* loaded from: classes11.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    private long f27819a = 0;

    /* renamed from: b, reason: collision with root package name */
    private final long f27820b;

    public a(long j16) {
        this.f27820b = j16;
    }

    public final boolean a() {
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        long j16 = this.f27819a;
        if (j16 != 0 && jElapsedRealtime - j16 <= this.f27820b) {
            return false;
        }
        this.f27819a = SystemClock.elapsedRealtime();
        return true;
    }
}
