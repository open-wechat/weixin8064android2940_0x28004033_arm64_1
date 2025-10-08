package rd5;

/* loaded from: classes11.dex */
public class x implements yd5.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ long f344548a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f344549b;

    public x(t0 t0Var, long j16, String str) {
        this.f344548a = j16;
        this.f344549b = str;
    }

    @Override // yd5.a
    public Object a(Object obj) {
        Runnable runnable = (Runnable) obj;
        de5.l lVarA = ud5.a.a(runnable, this.f344548a, this.f344549b);
        if (runnable instanceof de5.d) {
            ((de5.d) runnable).f(lVarA);
        }
        return lVarA;
    }
}
