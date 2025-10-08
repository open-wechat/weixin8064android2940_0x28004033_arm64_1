package com.tencent.mapsdk.internal;

import android.os.SystemClock;
import android.view.animation.Interpolator;
import android.view.animation.LinearInterpolator;
import com.tencent.map.lib.models.GeoPoint;

/* loaded from: classes11.dex */
public abstract class im {

    /* renamed from: a, reason: collision with root package name */
    protected long f31341a = 1500;

    /* renamed from: b, reason: collision with root package name */
    public boolean f31342b = false;

    /* renamed from: c, reason: collision with root package name */
    protected long f31343c = 0;

    /* renamed from: d, reason: collision with root package name */
    public boolean f31344d = false;

    /* renamed from: e, reason: collision with root package name */
    public boolean f31345e = false;

    /* renamed from: f, reason: collision with root package name */
    public Interpolator f31346f = new LinearInterpolator();

    /* renamed from: g, reason: collision with root package name */
    protected a f31347g = null;

    /* renamed from: h, reason: collision with root package name */
    protected b f31348h = null;

    public interface a {
        void a();

        void b();
    }

    public interface b {
        void a(float f16);

        void a(float f16, float f17);

        void a(float f16, float f17, float f18, float f19);

        void a(int i16, int i17);

        void b(float f16);
    }

    private Interpolator c() {
        return this.f31346f;
    }

    private static long d() {
        return SystemClock.uptimeMillis();
    }

    private void e() {
        this.f31342b = false;
    }

    private boolean f() {
        return this.f31342b;
    }

    private boolean g() {
        return this.f31344d;
    }

    private boolean h() {
        return this.f31345e;
    }

    public abstract void a(float f16, Interpolator interpolator);

    public final void a(a aVar) {
        this.f31347g = aVar;
    }

    public final void b() {
        a aVar;
        if (!this.f31342b) {
            if (!this.f31344d || this.f31345e || (aVar = this.f31347g) == null) {
                return;
            }
            aVar.b();
            return;
        }
        float fUptimeMillis = (SystemClock.uptimeMillis() - this.f31343c) / this.f31341a;
        if (fUptimeMillis <= 1.0f) {
            a(fUptimeMillis, this.f31346f);
            return;
        }
        this.f31342b = false;
        a(1.0f, this.f31346f);
        a aVar2 = this.f31347g;
        if (aVar2 != null) {
            aVar2.b();
        }
        this.f31345e = true;
    }

    public void a(b bVar) {
        this.f31348h = bVar;
    }

    private void a(Interpolator interpolator) {
        this.f31346f = interpolator;
    }

    public void a(long j16) {
        this.f31341a = j16;
    }

    public final long a() {
        return this.f31341a;
    }

    public boolean a(GeoPoint geoPoint, GeoPoint geoPoint2) {
        if (this.f31341a <= 0) {
            return false;
        }
        this.f31344d = true;
        this.f31343c = SystemClock.uptimeMillis();
        this.f31342b = true;
        a aVar = this.f31347g;
        if (aVar != null) {
            aVar.a();
        }
        return true;
    }
}
