package lt1;

/* loaded from: classes4.dex */
public final class i0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ l0 f300346d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f300347e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f300348f;

    public i0(l0 l0Var, String str, int i16) {
        this.f300346d = l0Var;
        this.f300347e = str;
        this.f300348f = i16;
    }

    @Override // java.lang.Runnable
    public final void run() {
        aw0.f0 f0Var = this.f300346d.f300363f;
        kotlin.jvm.internal.o.d(f0Var);
        f0Var.n(this.f300347e, this.f300348f);
    }
}
