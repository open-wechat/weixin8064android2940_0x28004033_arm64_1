package rs4;

/* loaded from: classes11.dex */
public class l0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ long f349302d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ m0 f349303e;

    public l0(m0 m0Var, long j16) {
        this.f349303e = m0Var;
        this.f349302d = j16;
    }

    @Override // java.lang.Runnable
    public void run() {
        long jMax = Math.max(0L, this.f349302d);
        m0 m0Var = this.f349303e;
        m0Var.f349308c += jMax;
        m0Var.a(false);
    }
}
