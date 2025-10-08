package com.tencent.mapsdk.internal;

import android.os.SystemClock;
import android.view.animation.Interpolator;
import android.view.animation.LinearInterpolator;

/* loaded from: classes11.dex */
public class ib {

    /* renamed from: b, reason: collision with root package name */
    public boolean f31308b;

    /* renamed from: d, reason: collision with root package name */
    public boolean f31310d;

    /* renamed from: g, reason: collision with root package name */
    private boolean f31313g;

    /* renamed from: h, reason: collision with root package name */
    private boolean f31314h;

    /* renamed from: a, reason: collision with root package name */
    protected long f31307a = 1500;

    /* renamed from: c, reason: collision with root package name */
    protected long f31309c = 0;

    /* renamed from: i, reason: collision with root package name */
    private Interpolator f31315i = new LinearInterpolator();

    /* renamed from: e, reason: collision with root package name */
    protected a f31311e = null;

    /* renamed from: f, reason: collision with root package name */
    protected b f31312f = null;

    public static abstract class a {
        private static void a() {
        }

        private static void b() {
        }

        public void a(float f16) {
        }
    }

    public interface b {
        void a();

        void b();

        void c();

        void d();

        void e();
    }

    private Interpolator c() {
        return this.f31315i;
    }

    private static long d() {
        return SystemClock.uptimeMillis();
    }

    private void e() {
        this.f31308b = false;
    }

    private boolean f() {
        return this.f31308b;
    }

    private boolean g() {
        return this.f31313g;
    }

    private boolean h() {
        return this.f31314h;
    }

    private boolean i() {
        return this.f31310d;
    }

    public final void a(a aVar) {
        this.f31311e = aVar;
    }

    public final void b() {
        if (!this.f31308b && this.f31314h && this.f31309c == 0) {
            this.f31309c = SystemClock.uptimeMillis();
            this.f31308b = true;
        }
        long jUptimeMillis = SystemClock.uptimeMillis();
        float interpolation = (jUptimeMillis - this.f31309c) / this.f31307a;
        if (interpolation > 1.0f) {
            if (this.f31313g) {
                this.f31309c = jUptimeMillis;
            } else {
                this.f31308b = false;
            }
            interpolation = 1.0f;
        }
        Interpolator interpolator = this.f31315i;
        if (interpolator != null) {
            interpolation = interpolator.getInterpolation(interpolation);
        }
        a(interpolation);
        if (this.f31308b) {
            return;
        }
        this.f31310d = true;
    }

    private void a(b bVar) {
        this.f31312f = bVar;
    }

    private void a(Interpolator interpolator) {
        this.f31315i = interpolator;
    }

    public final void a(long j16) {
        this.f31307a = j16;
    }

    public final boolean a() {
        return a(false);
    }

    public final boolean a(boolean z16) {
        if (this.f31307a <= 0 || this.f31314h) {
            return false;
        }
        this.f31314h = true;
        this.f31313g = z16;
        return true;
    }

    public void a(float f16) {
        a aVar = this.f31311e;
        if (aVar != null) {
            aVar.a(f16);
        }
    }

    private float b(float f16) {
        Interpolator interpolator = this.f31315i;
        return interpolator != null ? interpolator.getInterpolation(f16) : f16;
    }
}
