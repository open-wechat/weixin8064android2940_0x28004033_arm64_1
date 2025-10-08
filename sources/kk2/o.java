package kk2;

import com.tencent.mm.sdk.platformtools.m2;
import j23.e0;
import p23.q0;
import p23.r0;

/* loaded from: classes8.dex */
public final class o implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ x f290867d;

    public o(x xVar) {
        this.f290867d = xVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        m2.j("MagicRewardFeatureService", "auto destroy task triggered", null);
        x xVar = this.f290867d;
        xVar.getClass();
        m2.j("MagicRewardFeatureService", "destroy", null);
        e0 e0Var = xVar.f290882d;
        if (e0Var != null) {
            r0 r0Var = (r0) e0Var;
            r0Var.y(new q0(r0Var, xVar));
            r0Var.n();
            xVar.ma(null);
            xVar.ga(n.f290866d);
        }
    }
}
