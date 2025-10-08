package bg0;

/* loaded from: classes9.dex */
public final class g0 implements uf0.b {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f15271a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f15272b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ boolean f15273c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ long f15274d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ long f15275e;

    public g0(String str, int i16, boolean z16, long j16, long j17) {
        this.f15271a = str;
        this.f15272b = i16;
        this.f15273c = z16;
        this.f15274d = j16;
        this.f15275e = j17;
    }

    @Override // uf0.b
    public final Object getData() {
        return Integer.valueOf(cg0.b.f23557c.x0(null, this.f15271a, this.f15272b, this.f15273c, this.f15274d, this.f15275e, -1, -1));
    }
}
