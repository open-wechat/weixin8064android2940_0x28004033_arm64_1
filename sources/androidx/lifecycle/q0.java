package androidx.lifecycle;

import android.os.Handler;

/* loaded from: classes11.dex */
public class q0 implements y {

    /* renamed from: o, reason: collision with root package name */
    public static final q0 f7315o = new q0();

    /* renamed from: h, reason: collision with root package name */
    public Handler f7320h;

    /* renamed from: d, reason: collision with root package name */
    public int f7316d = 0;

    /* renamed from: e, reason: collision with root package name */
    public int f7317e = 0;

    /* renamed from: f, reason: collision with root package name */
    public boolean f7318f = true;

    /* renamed from: g, reason: collision with root package name */
    public boolean f7319g = true;

    /* renamed from: i, reason: collision with root package name */
    public final b0 f7321i = new b0(this);

    /* renamed from: m, reason: collision with root package name */
    public final Runnable f7322m = new m0(this);

    /* renamed from: n, reason: collision with root package name */
    public final r0 f7323n = new n0(this);

    public void a() {
        int i16 = this.f7317e + 1;
        this.f7317e = i16;
        if (i16 == 1) {
            if (!this.f7318f) {
                this.f7320h.removeCallbacks(this.f7322m);
            } else {
                this.f7321i.f(m.ON_RESUME);
                this.f7318f = false;
            }
        }
    }

    @Override // androidx.lifecycle.y
    public o getLifecycle() {
        return this.f7321i;
    }
}
