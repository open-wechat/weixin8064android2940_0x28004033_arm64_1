package ah1;

import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes7.dex */
public final class z0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ a1 f3537d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ long f3538e;

    public z0(a1 a1Var, long j16) {
        this.f3537d = a1Var;
        this.f3538e = j16;
    }

    @Override // java.lang.Runnable
    public final void run() {
        String str = this.f3537d.f3309a;
        StringBuilder sb6 = new StringBuilder("removeStateByPkgId pkgId=");
        long j16 = this.f3538e;
        sb6.append(j16);
        m2.j(str, sb6.toString(), null);
        ((ut.o1) bv4.n0.c(ut.o1.class)).ma(j16);
    }
}
