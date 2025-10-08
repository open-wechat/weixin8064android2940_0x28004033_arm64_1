package bg0;

/* loaded from: classes9.dex */
public final class i0 implements uf0.b {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f15297a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f15298b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ boolean f15299c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ long f15300d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ long f15301e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f15302f;

    public i0(String str, int i16, boolean z16, long j16, long j17, int i17) {
        this.f15297a = str;
        this.f15298b = i16;
        this.f15299c = z16;
        this.f15300d = j16;
        this.f15301e = j17;
        this.f15302f = i17;
    }

    @Override // uf0.b
    public final Object getData() {
        return Integer.valueOf(cg0.b.f23557c.x0(null, this.f15297a, this.f15298b, this.f15299c, this.f15300d, this.f15301e, this.f15302f, -1));
    }
}
