package lt1;

/* loaded from: classes4.dex */
public final class k0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ l0 f300356d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f300357e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ long f300358f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ long f300359g;

    public k0(l0 l0Var, String str, long j16, long j17) {
        this.f300356d = l0Var;
        this.f300357e = str;
        this.f300358f = j16;
        this.f300359g = j17;
    }

    @Override // java.lang.Runnable
    public final void run() {
        aw0.f0 f0Var = this.f300356d.f300363f;
        kotlin.jvm.internal.o.d(f0Var);
        f0Var.f(this.f300357e, this.f300358f, this.f300359g);
    }
}
