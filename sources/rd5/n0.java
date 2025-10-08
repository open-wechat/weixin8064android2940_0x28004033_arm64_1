package rd5;

/* loaded from: classes11.dex */
public class n0 implements yd5.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ long f344520a;

    public n0(t0 t0Var, long j16) {
        this.f344520a = j16;
    }

    @Override // yd5.a
    public Object a(Object obj) {
        Runnable runnable = (Runnable) obj;
        de5.l lVarA = ud5.a.a(runnable, this.f344520a, null);
        if (runnable instanceof de5.d) {
            ((de5.d) runnable).f(lVarA);
        }
        return lVarA;
    }
}
