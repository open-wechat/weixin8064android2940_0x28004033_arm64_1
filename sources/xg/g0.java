package xg;

/* loaded from: classes10.dex */
public final class g0 extends wg.f {

    /* renamed from: b, reason: collision with root package name */
    public boolean f423279b;

    /* renamed from: c, reason: collision with root package name */
    public long f423280c;

    /* renamed from: d, reason: collision with root package name */
    public long f423281d;

    /* renamed from: e, reason: collision with root package name */
    public final String f423282e;

    public g0() {
        super(true);
        this.f423282e = "Matrix.battery.ChargeStats#" + hashCode();
    }

    @Override // wg.f, wg.g
    public boolean d(wg.c batteryState, boolean z16) {
        kotlin.jvm.internal.o.g(batteryState, "batteryState");
        boolean z17 = this.f423279b;
        String str = this.f423282e;
        if (z16 != z17) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            if (z16) {
                vi.j.c(str, "onChargingChanged: " + z16 + ", start collect", new Object[0]);
                this.f423280c = jCurrentTimeMillis;
            } else {
                long j16 = this.f423280c;
                if (1 <= j16 && jCurrentTimeMillis > j16) {
                    long j17 = jCurrentTimeMillis - j16;
                    vi.j.c(str, "onChargingChanged: " + z16 + " +" + j17 + "ms", new Object[0]);
                    this.f423281d = this.f423281d + j17;
                } else {
                    vi.j.c(str, "onChargingChanged: " + z16 + " +$0ms, last=" + dh.m.c(this.f423280c, null, 2, null) + ", curr=" + dh.m.c(jCurrentTimeMillis, null, 2, null), new Object[0]);
                }
                this.f423280c = 0L;
            }
            this.f423279b = z16;
        } else {
            vi.j.f(str, "repeat status: " + z16, new Object[0]);
        }
        return !this.f391855a;
    }

    public final void h() {
        if (wg.t.f391875k == null) {
            synchronized ("Matrix.battery.LifeCycle") {
                z = wg.t.f391875k != null;
            }
        }
        if (!z) {
            throw new RuntimeException("BatteryEventDelegate is not initialized");
        }
        if (wg.t.f391875k == null) {
            synchronized ("Matrix.battery.LifeCycle") {
                if (wg.t.f391875k == null) {
                    throw new IllegalStateException("Call #init() first!".toString());
                }
            }
        }
        wg.t tVar = wg.t.f391875k;
        kotlin.jvm.internal.o.d(tVar);
        tVar.p(this);
        vi.j.c(this.f423282e, "finish", new Object[0]);
    }

    public final void i() {
        wg.e eVar = wg.t.f391877m;
        if (!eVar.b()) {
            throw new RuntimeException("BatteryEventDelegate is not initialized");
        }
        boolean zD = eVar.a().c().d();
        this.f423279b = zD;
        this.f423280c = zD ? System.currentTimeMillis() : 0L;
        eVar.a().b(this);
        vi.j.c(this.f423282e, "start: sticky=" + this.f423279b, new Object[0]);
    }

    public final int j(long j16, int i16) {
        if (j16 <= 0) {
            throw new IllegalArgumentException("durationMs must > 0");
        }
        int iB = fi5.d.b((this.f423281d * 100.0f) / j16);
        String str = this.f423282e;
        vi.j.c(str, "correctify charging ratio: " + i16 + ">>" + iB, new Object[0]);
        if (iB < i16 || iB < 0 || 100 < iB) {
            vi.j.f(str, "collectedMs=" + this.f423281d + ", durationMs=" + j16, new Object[0]);
        }
        return iB < i16 ? i16 : iB;
    }
}
