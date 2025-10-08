package bg0;

/* loaded from: classes9.dex */
public final class e0 implements uf0.b {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f15252a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ boolean f15253b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ long f15254c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ long f15255d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f15256e;

    public e0(int i16, boolean z16, long j16, long j17, int i17) {
        this.f15252a = i16;
        this.f15253b = z16;
        this.f15254c = j16;
        this.f15255d = j17;
        this.f15256e = i17;
    }

    @Override // uf0.b
    public final Object getData() {
        return Integer.valueOf(cg0.b.f23558d.x0(this.f15252a, this.f15253b, this.f15254c, this.f15255d, -1, this.f15256e));
    }
}
