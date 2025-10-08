package pl3;

import c75.r;
import com.tencent.mm.plugin.mvvmlist.MvvmList;
import com.tencent.mm.view.recyclerview.WxLinearLayoutManager;
import pl3.h0;

/* loaded from: classes.dex */
public final /* synthetic */ class l0 extends kotlin.jvm.internal.m implements di5.l {
    public l0(Object obj) {
        super(1, obj, n0.class, "observeState", "observeState(Lcom/tencent/mm/plugin/repairer/ui/uic/RepairerBlockDetectState;)V", 0);
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        o0 p06 = (o0) obj;
        kotlin.jvm.internal.o.g(p06, "p0");
        n0 n0Var = (n0) this.receiver;
        n0Var.getClass();
        ft4.d dVar = p06.f233567d;
        if (dVar != null && (dVar instanceof e0)) {
            oh5.g gVar = n0Var.f328262d;
            ((hl.p1) ((oh5.n) gVar).getValue()).b().setLayoutManager(new WxLinearLayoutManager(n0Var.getActivity()));
            n0Var.f328263e = new pb3.t0(new MvvmList(new t(((e0) dVar).f328184b), new pb3.n0(), n0Var.getActivity(), null, null, 24, null), new c75.s() { // from class: com.tencent.mm.plugin.repairer.ui.uic.RepairerBlockDetectListUIC$buildItemConvertFactory$1
                @Override // c75.s
                public r getItemConvert(int type) {
                    return new h0();
                }
            }, false);
            ((hl.p1) ((oh5.n) gVar).getValue()).b().setAdapter(n0Var.f328263e);
            pb3.t0 t0Var = n0Var.f328263e;
            if (t0Var != null) {
                t0Var.A = new j0(n0Var);
            }
        }
        return oh5.f0.f319900a;
    }
}
