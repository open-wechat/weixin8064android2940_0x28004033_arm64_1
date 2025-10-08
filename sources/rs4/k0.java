package rs4;

/* loaded from: classes11.dex */
public class k0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ long f349299d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ m0 f349300e;

    public k0(m0 m0Var, long j16) {
        this.f349300e = m0Var;
        this.f349299d = j16;
    }

    @Override // java.lang.Runnable
    public void run() {
        long jMax = Math.max(0L, this.f349299d);
        m0 m0Var = this.f349300e;
        m0Var.f349307b += jMax;
        m0Var.a(false);
    }
}
