package bg0;

/* loaded from: classes9.dex */
public final class b0 implements uf0.b {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f15212a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ boolean f15213b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ long f15214c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ long f15215d;

    public b0(int i16, boolean z16, long j16, long j17) {
        this.f15212a = i16;
        this.f15213b = z16;
        this.f15214c = j16;
        this.f15215d = j17;
    }

    @Override // uf0.b
    public final Object getData() {
        return Integer.valueOf(cg0.b.f23558d.x0(this.f15212a, this.f15213b, this.f15214c, this.f15215d, -1, -1));
    }
}
