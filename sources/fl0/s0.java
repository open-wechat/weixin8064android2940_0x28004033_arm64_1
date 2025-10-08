package fl0;

/* loaded from: classes11.dex */
public final class s0 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ u0 f231174d;

    /* renamed from: e */
    public final /* synthetic */ String f231175e;

    /* renamed from: f */
    public final /* synthetic */ String f231176f;

    /* renamed from: g */
    public final /* synthetic */ long f231177g;

    /* renamed from: h */
    public final /* synthetic */ long f231178h;

    public s0(u0 u0Var, String str, String str2, long j16, long j17) {
        this.f231174d = u0Var;
        this.f231175e = str;
        this.f231176f = str2;
        this.f231177g = j16;
        this.f231178h = j17;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f231174d.c().lock(new r0(this.f231174d, this.f231175e, this.f231176f, this.f231177g, this.f231178h));
    }
}
