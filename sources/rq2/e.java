package rq2;

import a10.s0;
import bv4.n0;
import com.tencent.mm.sdk.platformtools.m2;
import rd5.t0;
import rd5.u0;

/* loaded from: classes11.dex */
public final class e extends com.tencent.matrix.lifecycle.g {

    /* renamed from: b */
    public final /* synthetic */ o f348562b;

    public e(o oVar) {
        this.f348562b = oVar;
    }

    @Override // com.tencent.matrix.lifecycle.g
    public void a() {
        s0 s0Var;
        bd0.q qVar;
        m2.j(this.f348562b.f348591j, "deepBackgroundCallback onEnterDeepBackground", null);
        o oVar = this.f348562b;
        oVar.f348600s = true;
        if (oVar.f348592k && (qVar = (s0Var = (s0) ((b10.y) n0.c(b10.y.class))).f385e) != null) {
            qVar.h(s0Var.f396s);
        }
        u0 u0Var = t0.f344539d;
        d dVar = new d(this.f348562b);
        t0 t0Var = (t0) u0Var;
        t0Var.getClass();
        t0Var.w(dVar, 10000L, null);
    }

    @Override // com.tencent.matrix.lifecycle.g
    public void b() {
        o oVar = this.f348562b;
        m2.j(oVar.f348591j, "deepBackgroundCallback onExitBackground", null);
        oVar.f348600s = false;
    }
}
