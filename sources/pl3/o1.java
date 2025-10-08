package pl3;

import c75.r;
import com.tencent.mm.plugin.mvvmlist.MvvmList;
import com.tencent.mm.view.recyclerview.WxLinearLayoutManager;
import pl3.k1;

/* loaded from: classes.dex */
public final /* synthetic */ class o1 extends kotlin.jvm.internal.m implements di5.l {
    public o1(Object obj) {
        super(1, obj, q1.class, "observeState", "observeState(Lcom/tencent/mm/plugin/repairer/ui/uic/RepairerFileState;)V", 0);
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        v1 p06 = (v1) obj;
        kotlin.jvm.internal.o.g(p06, "p0");
        q1 q1Var = (q1) this.receiver;
        q1Var.getClass();
        ft4.d dVar = p06.f233567d;
        if (dVar != null && (dVar instanceof h1)) {
            oh5.g gVar = q1Var.f328287d;
            ((hl.u1) ((oh5.n) gVar).getValue()).a().setLayoutManager(new WxLinearLayoutManager(q1Var.getActivity()));
            q1Var.f328288e = new pb3.t0(new MvvmList(new c1(p06.f328322f, p06.f328323g), new pb3.n0(), q1Var.getActivity(), null, null, 24, null), new c75.s() { // from class: com.tencent.mm.plugin.repairer.ui.uic.RepairerFileListUIC$buildItemConvertFactory$1
                @Override // c75.s
                public r getItemConvert(int type) {
                    return new k1();
                }
            }, false);
            ((hl.u1) ((oh5.n) gVar).getValue()).a().setAdapter(q1Var.f328288e);
            pb3.t0 t0Var = q1Var.f328288e;
            if (t0Var != null) {
                t0Var.A = new m1(q1Var);
            }
        }
        return oh5.f0.f319900a;
    }
}
