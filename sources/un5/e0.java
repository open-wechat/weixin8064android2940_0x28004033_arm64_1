package un5;

import java.util.concurrent.atomic.AtomicLong;

/* loaded from: classes14.dex */
public class e0 implements rn5.n {

    /* renamed from: d, reason: collision with root package name */
    public final AtomicLong f374459d = new AtomicLong(0);

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ rn5.n f374460e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ f0 f374461f;

    public e0(f0 f0Var, rn5.n nVar) {
        this.f374461f = f0Var;
        this.f374460e = nVar;
    }

    @Override // rn5.n
    public void d(long j16) {
        AtomicLong atomicLong;
        long j17;
        long jMin;
        if (j16 > 0) {
            if (this.f374461f.f374465i) {
                return;
            }
            do {
                atomicLong = this.f374459d;
                j17 = atomicLong.get();
                jMin = Math.min(j16, r2.f374467n.f374468a - j17);
                if (jMin == 0) {
                    return;
                }
            } while (!atomicLong.compareAndSet(j17, j17 + jMin));
            this.f374460e.d(jMin);
        }
    }
}
