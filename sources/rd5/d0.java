package rd5;

import java.util.concurrent.Callable;

/* loaded from: classes11.dex */
public class d0 implements yd5.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ long f344486a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f344487b;

    public d0(t0 t0Var, long j16, String str) {
        this.f344486a = j16;
        this.f344487b = str;
    }

    @Override // yd5.a
    public Object a(Object obj) {
        Callable callable = (Callable) obj;
        de5.l lVarB = ud5.a.b(callable, this.f344486a, this.f344487b);
        if (callable instanceof de5.d) {
            ((de5.d) callable).f(lVarB);
        }
        return lVarB;
    }
}
