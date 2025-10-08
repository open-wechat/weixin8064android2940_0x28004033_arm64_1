package rd5;

import java.util.concurrent.Callable;

/* loaded from: classes11.dex */
public class b0 implements yd5.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ long f344476a;

    public b0(t0 t0Var, long j16) {
        this.f344476a = j16;
    }

    @Override // yd5.a
    public Object a(Object obj) {
        Callable callable = (Callable) obj;
        de5.l lVarB = ud5.a.b(callable, this.f344476a, null);
        if (callable instanceof de5.d) {
            ((de5.d) callable).f(lVarB);
        }
        return lVarB;
    }
}
