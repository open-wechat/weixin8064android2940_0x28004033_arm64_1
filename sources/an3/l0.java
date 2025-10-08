package an3;

/* loaded from: classes6.dex */
public final class l0 {

    /* renamed from: a, reason: collision with root package name */
    public boolean f4688a;

    /* renamed from: b, reason: collision with root package name */
    public boolean f4689b;

    /* renamed from: c, reason: collision with root package name */
    public boolean f4690c;

    /* renamed from: d, reason: collision with root package name */
    public long f4691d = -1;

    /* renamed from: e, reason: collision with root package name */
    public long f4692e = -1;

    /* renamed from: f, reason: collision with root package name */
    public long f4693f = -1;

    /* renamed from: g, reason: collision with root package name */
    public boolean f4694g;

    public l0(m0 m0Var) {
    }

    public final void a() {
        if (!this.f4694g && this.f4691d >= 0 && this.f4693f > 0 && this.f4692e > 0) {
            this.f4694g = true;
            com.tencent.mm.plugin.report.service.g0.INSTANCE.c(20835, Integer.valueOf(this.f4688a ? 1 : 0), Integer.valueOf(this.f4690c ? 1 : 0), Long.valueOf(this.f4691d), Long.valueOf(this.f4692e), Long.valueOf(this.f4693f), Integer.valueOf(this.f4689b ? 1 : 0));
        }
    }
}
