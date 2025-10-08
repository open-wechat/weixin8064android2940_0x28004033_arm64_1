package m42;

import com.tencent.mm.plugin.finder.storage.ad0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.storage.r2;
import com.tencent.mm.storage.y2;
import nt0.kc;
import pp2.ia;

/* loaded from: classes9.dex */
public final class s0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ g1 f302390d;

    public s0(g1 g1Var) {
        this.f302390d = g1Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        g1 g1Var = this.f302390d;
        g1Var.m().f();
        g1Var.p().f();
        g1Var.o().f();
        g1Var.i().f();
        g1Var.j().f();
        g1Var.f().c();
        g1Var.C = g1Var.s();
        g1Var.B = ((ad0) ((ia) bv4.n0.c(ia.class))).isTeenMode();
        g1Var.f302300u = g1Var.a();
        r2 r2VarD = rg0.j1.u().d();
        y2 y2Var = y2.USERINFO_FINDER_REDDOT_KARA_START_TIME_INT_SYNC;
        if (r2VarD.r(y2Var, 0) <= 0) {
            int iE = kc.e();
            rg0.j1.u().d().x(y2Var, Integer.valueOf(iE));
            m2.j("FinderKaraInfoManager", "saveKaraStartTime " + iE, null);
        }
        m2.j("FinderKaraInfoManager", "init(" + Thread.currentThread().getName() + ") wxFriendCnt=" + g1Var.C + " finderRedDotBusinessCnt=" + g1Var.f302300u, null);
    }
}
