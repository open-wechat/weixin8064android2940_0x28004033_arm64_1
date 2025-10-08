package bg0;

/* loaded from: classes9.dex */
public final class d0 implements uf0.b {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f15241a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ boolean f15242b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ long f15243c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ long f15244d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f15245e;

    public d0(int i16, boolean z16, long j16, long j17, int i17) {
        this.f15241a = i16;
        this.f15242b = z16;
        this.f15243c = j16;
        this.f15244d = j17;
        this.f15245e = i17;
    }

    @Override // uf0.b
    public final Object getData() {
        return Integer.valueOf(cg0.b.f23558d.x0(this.f15241a, this.f15242b, this.f15243c, this.f15244d, this.f15245e, -1));
    }
}
