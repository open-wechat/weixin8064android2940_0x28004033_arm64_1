package et;

import com.tencent.mm.R;
import com.tencent.mm.feature.appmsg.ui.uic.RecordDetailItemConvertFactory;
import com.tencent.mm.plugin.mvvmlist.MvvmList;
import com.tencent.mm.view.recyclerview.WxLinearLayoutManager;
import com.tencent.mm.view.recyclerview.WxRecyclerView;
import hl.m1;
import oh5.f0;
import pb3.n0;
import pb3.t0;
import xn4.w;

/* loaded from: classes7.dex */
public final /* synthetic */ class n extends kotlin.jvm.internal.m implements di5.l {
    public n(Object obj) {
        super(1, obj, p.class, "observeState", "observeState(Lcom/tencent/mm/feature/appmsg/record/detail/RecordDetailState;)V", 0);
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        rs.e p06 = (rs.e) obj;
        kotlin.jvm.internal.o.g(p06, "p0");
        p pVar = (p) this.receiver;
        pVar.getClass();
        ft4.d dVar = p06.f233567d;
        if (dVar != null && (dVar instanceof rs.a)) {
            oh5.g gVar = pVar.f223714d;
            m1 m1Var = (m1) ((oh5.n) gVar).getValue();
            if (m1Var.f262800b == null) {
                m1Var.f262800b = (WxRecyclerView) m1Var.f262799a.findViewById(R.id.lqa);
            }
            m1Var.f262800b.setLayoutManager(new WxLinearLayoutManager(pVar.getActivity()));
            w wVar = p06.f348876f;
            if (wVar == null) {
                wVar = new w();
            }
            MvvmList mvvmList = new MvvmList(new bt.d(wVar), new n0(), pVar.getActivity(), null, null, 24, null);
            pVar.f223715e = new t0(mvvmList, new RecordDetailItemConvertFactory(p06.f348875e, mvvmList), false);
            m1 m1Var2 = (m1) ((oh5.n) gVar).getValue();
            if (m1Var2.f262800b == null) {
                m1Var2.f262800b = (WxRecyclerView) m1Var2.f262799a.findViewById(R.id.lqa);
            }
            m1Var2.f262800b.setAdapter(pVar.f223715e);
            t0 t0Var = pVar.f223715e;
            if (t0Var != null) {
                t0Var.A = new l(pVar);
            }
        }
        return f0.f319900a;
    }
}
