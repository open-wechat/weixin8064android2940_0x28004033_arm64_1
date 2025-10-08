package va3;

import bv4.n0;
import com.tencent.mm.feature.textstatus.StatusThirdShareFeatureService;
import com.tencent.mm.sdk.platformtools.m2;
import f74.d3;
import f74.k8;

/* loaded from: classes9.dex */
public final class o implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ p f380662d;

    public o(p pVar) {
        this.f380662d = pVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        p pVar = this.f380662d;
        if (pVar.f380672q) {
            m2.j(pVar.l(), "startTimerToReplace overTime and replace player", null);
            pVar.f380673r = true;
            ((StatusThirdShareFeatureService) ((ja0.g0) n0.c(ja0.g0.class))).Ba(true);
            ((bi1.a0) ((vt.b) ((wt.z) n0.c(wt.z.class))).fa()).m2();
            d3 d3Var = pVar.f380666h;
            if (d3Var != null) {
                ((k8) pVar.f380668m).sa().a0(d3Var);
            }
        }
    }
}
