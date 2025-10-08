package bg0;

/* loaded from: classes9.dex */
public class o1 implements uf0.b {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f15348a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f15349b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f15350c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ long f15351d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ long f15352e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f15353f;

    public o1(s1 s1Var, String str, int i16, int i17, long j16, long j17, int i18) {
        this.f15348a = str;
        this.f15349b = i16;
        this.f15350c = i17;
        this.f15351d = j16;
        this.f15352e = j17;
        this.f15353f = i18;
    }

    @Override // uf0.b
    public Object getData() {
        return Integer.valueOf(cg0.b.f23556b.G0(this.f15348a, this.f15349b, this.f15350c, this.f15351d, this.f15352e, this.f15353f, -1));
    }
}
