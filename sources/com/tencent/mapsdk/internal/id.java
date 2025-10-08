package com.tencent.mapsdk.internal;

import android.os.SystemClock;
import javax.microedition.khronos.opengles.GL10;

/* loaded from: classes15.dex */
public abstract class id {

    /* renamed from: a, reason: collision with root package name */
    public static final long f31316a = -1;

    /* renamed from: b, reason: collision with root package name */
    public static final int f31317b = 0;

    /* renamed from: c, reason: collision with root package name */
    public static final int f31318c = 1;

    /* renamed from: d, reason: collision with root package name */
    public static final int f31319d = 2;

    /* renamed from: e, reason: collision with root package name */
    protected long f31320e;

    /* renamed from: h, reason: collision with root package name */
    private boolean f31323h;

    /* renamed from: i, reason: collision with root package name */
    private long f31324i;

    /* renamed from: g, reason: collision with root package name */
    private long f31322g = -1;

    /* renamed from: f, reason: collision with root package name */
    protected int f31321f = 0;

    public id(long j16) {
        this.f31320e = j16;
    }

    private void a(long j16) {
        this.f31324i = j16;
    }

    private void e() {
        this.f31321f = 2;
    }

    private boolean f() {
        return this.f31321f == 1;
    }

    public abstract void a(GL10 gl10, long j16);

    public void b() {
        this.f31321f = 1;
        this.f31322g = -1L;
    }

    public boolean c() {
        return this.f31321f == 2;
    }

    public void d() {
        this.f31321f = 1;
        this.f31322g = -1L;
    }

    private void a(boolean z16) {
        this.f31323h = z16;
    }

    public final long a() {
        return this.f31320e;
    }

    public void a(GL10 gl10) {
        if (this.f31321f != 1) {
            return;
        }
        if (this.f31322g == -1) {
            this.f31322g = SystemClock.elapsedRealtime();
        }
        long jElapsedRealtime = SystemClock.elapsedRealtime() - this.f31322g;
        long j16 = this.f31324i;
        if (j16 - jElapsedRealtime > 0) {
            return;
        }
        long j17 = jElapsedRealtime - j16;
        if (j17 >= this.f31320e) {
            if (this.f31323h) {
                d();
            }
            this.f31321f = 2;
        }
        a(gl10, j17);
    }
}
