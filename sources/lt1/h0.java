package lt1;

/* loaded from: classes4.dex */
public final class h0 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ l0 f300341d;

    /* renamed from: e */
    public final /* synthetic */ String f300342e;

    /* renamed from: f */
    public final /* synthetic */ long f300343f;

    /* renamed from: g */
    public final /* synthetic */ long f300344g;

    public h0(l0 l0Var, String str, long j16, long j17) {
        this.f300341d = l0Var;
        this.f300342e = str;
        this.f300343f = j16;
        this.f300344g = j17;
    }

    @Override // java.lang.Runnable
    public final void run() {
        aw0.f0 f0Var = this.f300341d.f300363f;
        kotlin.jvm.internal.o.d(f0Var);
        f0Var.onDataAvailable(this.f300342e, this.f300343f, this.f300344g);
    }
}
