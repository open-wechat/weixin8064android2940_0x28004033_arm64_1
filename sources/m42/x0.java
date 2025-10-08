package m42;

import com.tencent.mm.sdk.platformtools.m2;
import nt0.kc;

/* loaded from: classes9.dex */
public final class x0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ g1 f302422d;

    public x0(g1 g1Var) {
        this.f302422d = g1Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int iE = kc.e();
        a2.a(this.f302422d.m(), iE, false, 2, null);
        m2.j("FinderKaraInfoManager", "openWx(" + Thread.currentThread().getName() + ") curTime=" + iE, null);
    }
}
