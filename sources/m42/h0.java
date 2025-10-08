package m42;

import com.tencent.mm.sdk.platformtools.m2;
import nt0.kc;

/* loaded from: classes9.dex */
public final class h0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ g1 f302307d;

    public h0(g1 g1Var) {
        this.f302307d = g1Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        g1 g1Var = this.f302307d;
        g1Var.f302300u = g1Var.a();
        int iE = kc.e();
        a2.a(g1Var.i(), iE, false, 2, null);
        m2.j("FinderKaraInfoManager", "clickFindTab(" + Thread.currentThread().getName() + ") curTime=" + iE + " wxFriendCnt=" + g1Var.C, null);
    }
}
