package ml3;

import c75.r;
import com.tencent.mm.plugin.mvvmlist.MvvmList;
import com.tencent.mm.view.recyclerview.WxLinearLayoutManager;
import hl.a2;
import ml3.j;
import oh5.f0;
import pb3.n0;
import pb3.t0;

/* loaded from: classes.dex */
public final /* synthetic */ class o extends kotlin.jvm.internal.m implements di5.l {
    public o(Object obj) {
        super(1, obj, q.class, "observeState", "observeState(Lcom/tencent/mm/plugin/repairer/ui/monitor/RepairerMonitorState;)V", 0);
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        r p06 = (r) obj;
        kotlin.jvm.internal.o.g(p06, "p0");
        q qVar = (q) this.receiver;
        qVar.getClass();
        ft4.d dVar = p06.f233567d;
        if (dVar != null && (dVar instanceof g)) {
            g gVar = (g) dVar;
            oh5.g gVar2 = qVar.f305805d;
            ((a2) ((oh5.n) gVar2).getValue()).a().setLayoutManager(new WxLinearLayoutManager(qVar.getActivity()));
            qVar.f305806e = new t0(new MvvmList(new b(gVar.f305795b), new n0(), qVar.getActivity(), null, null, 24, null), new c75.s() { // from class: com.tencent.mm.plugin.repairer.ui.monitor.RepairerMonitorListUIC$buildItemConvertFactory$1
                @Override // c75.s
                public r getItemConvert(int type) {
                    return new j();
                }
            }, false);
            ((a2) ((oh5.n) gVar2).getValue()).a().setAdapter(qVar.f305806e);
            t0 t0Var = qVar.f305806e;
            if (t0Var != null) {
                t0Var.A = new l(qVar);
            }
            ((a2) ((oh5.n) gVar2).getValue()).a().post(new m(qVar, gVar));
        }
        return f0.f319900a;
    }
}
