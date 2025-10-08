package w63;

/* loaded from: classes13.dex */
public class a0 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ Runnable f389189d;

    /* renamed from: e */
    public final /* synthetic */ k0 f389190e;

    public a0(k0 k0Var, Runnable runnable) {
        this.f389190e = k0Var;
        this.f389189d = runnable;
    }

    @Override // java.lang.Runnable
    public void run() {
        k0.z(this.f389190e, this.f389189d);
    }
}
