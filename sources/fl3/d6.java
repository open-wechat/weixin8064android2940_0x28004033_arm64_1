package fl3;

import c75.r;
import com.tencent.mm.R;
import com.tencent.mm.plugin.mvvmlist.MvvmList;
import com.tencent.mm.view.recyclerview.WxLinearLayoutManager;
import com.tencent.mm.view.recyclerview.WxRecyclerView;
import fl3.z5;

/* loaded from: classes.dex */
public final /* synthetic */ class d6 extends kotlin.jvm.internal.m implements di5.l {
    public d6(Object obj) {
        super(1, obj, f6.class, "observeState", "observeState(Lcom/tencent/mm/plugin/repairer/ui/demo/RepairerSvgDemoState;)V", 0);
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        g6 p06 = (g6) obj;
        kotlin.jvm.internal.o.g(p06, "p0");
        f6 f6Var = (f6) this.receiver;
        f6Var.getClass();
        ft4.d dVar = p06.f233567d;
        if (dVar != null && (dVar instanceof w5)) {
            w5 w5Var = (w5) dVar;
            oh5.g gVar = f6Var.f231362d;
            hl.i2 i2Var = (hl.i2) ((oh5.n) gVar).getValue();
            if (i2Var.f262697b == null) {
                i2Var.f262697b = (WxRecyclerView) i2Var.f262696a.findViewById(R.id.lqa);
            }
            i2Var.f262697b.setLayoutManager(new WxLinearLayoutManager(f6Var.getActivity()));
            f6Var.f231363e = new pb3.t0(new MvvmList(new q5(w5Var.f231510b), new pb3.n0(), f6Var.getActivity(), null, null, 24, null), new c75.s() { // from class: com.tencent.mm.plugin.repairer.ui.demo.RepairerSvgDemoListUIC$buildItemConvertFactory$1
                @Override // c75.s
                public r getItemConvert(int type) {
                    return new z5();
                }
            }, false);
            hl.i2 i2Var2 = (hl.i2) ((oh5.n) gVar).getValue();
            if (i2Var2.f262697b == null) {
                i2Var2.f262697b = (WxRecyclerView) i2Var2.f262696a.findViewById(R.id.lqa);
            }
            i2Var2.f262697b.setAdapter(f6Var.f231363e);
            pb3.t0 t0Var = f6Var.f231363e;
            if (t0Var != null) {
                t0Var.A = new b6(f6Var);
            }
        }
        return oh5.f0.f319900a;
    }
}
