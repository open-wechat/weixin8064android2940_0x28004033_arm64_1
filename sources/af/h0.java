package af;

/* loaded from: classes8.dex */
public class h0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ j0 f2804d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ k0 f2805e;

    public h0(k0 k0Var, j0 j0Var) {
        this.f2805e = k0Var;
        this.f2804d = j0Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.f2804d.f2818a.onFrameAvailable(this.f2805e.f2822a);
    }
}
