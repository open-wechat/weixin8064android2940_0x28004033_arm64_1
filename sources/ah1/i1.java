package ah1;

/* loaded from: classes7.dex */
public final class i1 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f3387d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ long f3388e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ long f3389f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ long f3390g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ t1 f3391h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ long f3392i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ long f3393m;

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ int f3394n;

    public i1(String str, long j16, long j17, long j18, t1 t1Var, long j19, long j26, int i16) {
        this.f3387d = str;
        this.f3388e = j16;
        this.f3389f = j17;
        this.f3390g = j18;
        this.f3391h = t1Var;
        this.f3392i = j19;
        this.f3393m = j26;
        this.f3394n = i16;
    }

    @Override // java.lang.Runnable
    public final void run() {
        v55.i1.a("getChatPackageAsync " + this.f3387d, new h1(this.f3388e, this.f3387d, this.f3389f, this.f3390g, this.f3391h, this.f3392i, this.f3393m, this.f3394n));
    }
}
