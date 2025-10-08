package va3;

import bv4.n0;
import com.tencent.mm.feature.textstatus.StatusThirdShareFeatureService;
import com.tencent.mm.sdk.platformtools.m2;
import f74.d3;
import f74.k8;

/* loaded from: classes9.dex */
public final class f0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ g0 f380624d;

    public f0(g0 g0Var) {
        this.f380624d = g0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        g0 g0Var = this.f380624d;
        if (g0Var.f380640w) {
            m2.j(g0Var.m(), "startTimerToReplace overTime and replace player", null);
            d3 d3Var = g0Var.f380630m;
            if (d3Var != null) {
                g0Var.f380633p = true;
                ((StatusThirdShareFeatureService) ((ja0.g0) n0.c(ja0.g0.class))).Ba(true);
                ((bi1.a0) ((vt.b) ((wt.z) n0.c(wt.z.class))).fa()).m2();
                ((k8) g0Var.n()).sa().a0(d3Var);
            }
        }
    }
}
