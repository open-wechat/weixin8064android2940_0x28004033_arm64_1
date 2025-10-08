package rd5;

/* loaded from: classes11.dex */
public class r0 implements yd5.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ long f344536a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f344537b;

    public r0(t0 t0Var, long j16, String str) {
        this.f344536a = j16;
        this.f344537b = str;
    }

    @Override // yd5.a
    public Object a(Object obj) {
        Runnable runnable = (Runnable) obj;
        de5.l lVarA = ud5.a.a(runnable, this.f344536a, this.f344537b);
        if (runnable instanceof de5.d) {
            ((de5.d) runnable).f(lVarA);
        }
        return lVarA;
    }
}
