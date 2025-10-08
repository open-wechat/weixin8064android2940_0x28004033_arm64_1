package rd5;

import java.util.concurrent.Callable;

/* loaded from: classes11.dex */
public class k0 implements yd5.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ long f344516a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f344517b;

    public k0(t0 t0Var, long j16, String str) {
        this.f344516a = j16;
        this.f344517b = str;
    }

    @Override // yd5.a
    public Object a(Object obj) {
        Callable callable = (Callable) obj;
        de5.l lVarB = ud5.a.b(callable, this.f344516a, this.f344517b);
        if (callable instanceof de5.d) {
            ((de5.d) callable).f(lVarB);
        }
        return lVarB;
    }
}
