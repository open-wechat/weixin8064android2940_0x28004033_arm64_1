package rd5;

import java.util.concurrent.TimeUnit;

/* loaded from: classes11.dex */
public class z implements yd5.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ long f344551a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ long f344552b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ boolean f344553c;

    public z(t0 t0Var, long j16, long j17, boolean z16) {
        this.f344551a = j16;
        this.f344552b = j17;
        this.f344553c = z16;
    }

    @Override // yd5.a
    public Object a(Object obj) {
        Runnable runnable = (Runnable) obj;
        TimeUnit timeUnit = TimeUnit.NANOSECONDS;
        TimeUnit timeUnit2 = TimeUnit.MILLISECONDS;
        long jConvert = timeUnit.convert(this.f344552b, timeUnit2);
        de5.l lVar = new de5.l(runnable, ud5.a.d(this.f344551a, timeUnit2), this.f344553c ? -jConvert : jConvert, ud5.a.c(runnable));
        if (runnable instanceof de5.d) {
            ((de5.d) runnable).f(lVar);
        }
        return lVar;
    }
}
