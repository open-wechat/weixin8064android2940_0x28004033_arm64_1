package nz4;

import android.app.Activity;

/* loaded from: classes13.dex */
public final class e2 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ g2 f315659d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e2(g2 g2Var) {
        super(1);
        this.f315659d = g2Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        com.tencent.mm.pluginsdk.model.l2 l2Var;
        jy4.e state = (jy4.e) obj;
        kotlin.jvm.internal.o.g(state, "state");
        jy4.j jVar = (jy4.j) state.a(jy4.j.class);
        g2 g2Var = this.f315659d;
        if (jVar != null) {
            g2Var.L3(jVar.f284754b);
        }
        if (((jy4.k) state.a(jy4.k.class)) != null && g2Var.f315672g) {
            g2Var.K3();
        }
        jy4.l lVar = (jy4.l) state.a(jy4.l.class);
        if (lVar != null) {
            if (!g2Var.f315672g || (l2Var = g2Var.f315670e) == null) {
                ((as.a) ((bs.v) bv4.n0.c(bs.v.class))).ma(g2Var.getActivity(), lVar.f284755b, lVar.f284756c, lVar.f284757d);
            } else {
                Activity context = g2Var.getContext();
                com.tencent.mm.pluginsdk.ui.otherway.s0 s0Var = (com.tencent.mm.pluginsdk.ui.otherway.s0) l2Var;
                kotlin.jvm.internal.o.g(context, "context");
                s0Var.f180566b.f178988k = null;
                s0Var.k(context);
            }
            ft4.f fVarD3 = g2Var.D3();
            if (fVarD3 != null) {
                jy4.n nVar = new jy4.n(com.tencent.mm.ui.report.l.f196544n);
                nVar.f284759c = false;
                fVarD3.v(nVar);
            }
        }
        return oh5.f0.f319900a;
    }
}
