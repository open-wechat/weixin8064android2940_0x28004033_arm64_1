package h90;

import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes7.dex */
public final class r0 extends com.tencent.matrix.lifecycle.h {

    /* renamed from: a */
    public final /* synthetic */ t0 f260098a;

    public r0(t0 t0Var) {
        this.f260098a = t0Var;
    }

    @Override // com.tencent.matrix.lifecycle.h
    public void onEnterForeground() {
        m2.j("MuteModeService", "onEnterForeground", null);
        if (js4.d.b() && js4.d.g()) {
            t0 t0Var = this.f260098a;
            t0Var.aa();
            t0Var.ma();
            t0Var.sa(0);
            if (js4.d.h()) {
                js4.d.m(false);
                zs4.b.g(q0.f260097d);
            }
        }
    }

    @Override // com.tencent.matrix.lifecycle.h
    public void onExitForeground() {
        m2.j("MuteModeService", "onExitForeground", null);
        t0 t0Var = this.f260098a;
        t0Var.ya();
        if (js4.d.b() && js4.d.g() && js4.d.h()) {
            t0Var.fa(false);
        }
        if (js4.d.b() && js4.d.g()) {
            t0Var.ga();
        }
    }
}
