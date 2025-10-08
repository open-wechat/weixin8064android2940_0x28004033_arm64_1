package go3;

import com.tencent.mm.sdk.platformtools.r4;

/* loaded from: classes13.dex */
public final class e2 {

    /* renamed from: a, reason: collision with root package name */
    public r4 f254871a;

    /* renamed from: b, reason: collision with root package name */
    public long f254872b;

    /* renamed from: c, reason: collision with root package name */
    public long f254873c;

    /* renamed from: d, reason: collision with root package name */
    public long f254874d;

    /* renamed from: e, reason: collision with root package name */
    public float f254875e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f254876f;

    /* renamed from: g, reason: collision with root package name */
    public int f254877g;

    /* renamed from: h, reason: collision with root package name */
    public boolean f254878h;

    /* renamed from: i, reason: collision with root package name */
    public boolean f254879i;

    /* renamed from: j, reason: collision with root package name */
    public float f254880j;

    /* renamed from: k, reason: collision with root package name */
    public long f254881k;

    /* renamed from: l, reason: collision with root package name */
    public long f254882l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f254883m;

    /* renamed from: n, reason: collision with root package name */
    public boolean f254884n;

    /* renamed from: o, reason: collision with root package name */
    public boolean f254885o;

    public e2() {
        this.f254873c = 3000L;
        this.f254874d = 1000L;
        this.f254875e = 2.0f;
        this.f254880j = 0.8f;
        r4 r4VarM = r4.M(rg0.j1.b().j() + "_scan_code_retry");
        this.f254871a = r4VarM;
        long j16 = r4VarM != null ? r4VarM.getLong("scan_code_retry_timeout", 3000L) : 3000L;
        this.f254872b = j16;
        this.f254877g = 1;
        this.f254873c = 3000L;
        this.f254874d = 1000L;
        this.f254875e = 200 / 100.0f;
        long jMax = Math.max(1000L, j16);
        this.f254872b = jMax;
        this.f254872b = Math.min(this.f254873c, jMax);
        float f16 = 80 / 100.0f;
        this.f254880j = f16;
        this.f254880j = Math.min(1.0f, f16);
        int i16 = this.f254877g;
        if (i16 == 1) {
            this.f254878h = true;
            this.f254879i = false;
        } else if (i16 == 2) {
            this.f254878h = false;
            this.f254879i = true;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ScanRetryManager", "init retryType: %d, maxTimeout: %d, minTimeout: %d, timeout: %d, timeoutFactor config: %d, factor: %f, textureScaleFactor: %d, factor: %f, canRetry: %b, %b", Integer.valueOf(i16), Long.valueOf(this.f254873c), Long.valueOf(this.f254874d), Long.valueOf(this.f254872b), 200, Float.valueOf(this.f254875e), 80, Float.valueOf(this.f254880j), Boolean.valueOf(this.f254878h), Boolean.valueOf(this.f254879i));
    }
}
