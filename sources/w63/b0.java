package w63;

/* loaded from: classes13.dex */
public class b0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Runnable f389193d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ k0 f389194e;

    public b0(k0 k0Var, Runnable runnable) {
        this.f389194e = k0Var;
        this.f389193d = runnable;
    }

    @Override // java.lang.Runnable
    public void run() {
        k0.z(this.f389194e, this.f389193d);
    }
}
