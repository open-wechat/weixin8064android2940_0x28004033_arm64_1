package pl3;

import c75.r;
import com.tencent.mm.R;
import com.tencent.mm.plugin.mvvmlist.MvvmList;
import com.tencent.mm.repairer.config.matrix.RepairerConfigBatteryCanary;
import com.tencent.mm.view.recyclerview.WxLinearLayoutManager;
import com.tencent.mm.view.recyclerview.WxRecyclerView;
import java.util.LinkedList;
import ll3.c;
import wq4.ad5;

/* loaded from: classes10.dex */
public final class h3 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ i3 f328215d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h3(i3 i3Var) {
        super(1);
        this.f328215d = i3Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        MvvmList mvvmList;
        ol3.b state = (ol3.b) obj;
        kotlin.jvm.internal.o.g(state, "state");
        ft4.d dVar = state.f233567d;
        i3 i3Var = this.f328215d;
        if (dVar != null && (dVar instanceof ol3.a)) {
            ol3.a aVar = (ol3.a) dVar;
            WxRecyclerView wxRecyclerView = (WxRecyclerView) i3Var.findViewById(R.id.lqa);
            if (wxRecyclerView != null) {
                wxRecyclerView.setLayoutManager(new WxLinearLayoutManager(i3Var.getActivity()));
            }
            MvvmList mvvmList2 = new MvvmList(new el3.b(aVar.f320519b, state.f320520e), new pb3.n0(), i3Var.getActivity(), null, null, 24, null);
            if (wxRecyclerView != null) {
                pb3.t0 t0Var = new pb3.t0(mvvmList2, new c75.s() { // from class: com.tencent.mm.plugin.repairer.ui.uic.RepairerListUIC$buildItemCoverts$1
                    @Override // c75.s
                    public r getItemConvert(int type) {
                        return new c();
                    }
                }, false);
                t0Var.A = i3Var.f328238i;
                wxRecyclerView.setAdapter(t0Var);
            }
            i3Var.f328233d = mvvmList2;
            i3Var.f328234e = new o55.r(i3Var.getActivity());
            if (pg.d.c()) {
                if (!(ah.o.f3238l.f3243e != null) && new RepairerConfigBatteryCanary().n().contains(String.valueOf(0))) {
                    v55.c1.f378898a.o("RepairerConfig_Matrix_Battery_Top_Thread_Int_Int", 0);
                }
            }
        }
        ft4.d dVar2 = state.f233567d;
        if (dVar2 != null && (dVar2 instanceof ol3.e) && wk5.n0.K(((ol3.e) dVar2).f320523b) && (mvvmList = i3Var.f328233d) != null) {
            MvvmList.q(mvvmList, null, 1, null);
        }
        ft4.d dVar3 = state.f233567d;
        if (dVar3 != null && (dVar3 instanceof ol3.c)) {
            LinkedList linkedList = new LinkedList();
            int i16 = 0;
            for (Object obj2 : ((ol3.c) dVar3).f320522b) {
                int i17 = i16 + 1;
                if (i16 < 0) {
                    ph5.c0.p();
                    throw null;
                }
                ad5 ad5Var = (ad5) obj2;
                linkedList.add(new ll3.d(i16, 1, ad5Var, el3.b.f221989g.a(ad5Var)));
                i16 = i17;
            }
            MvvmList mvvmList3 = i3Var.f328233d;
            if (mvvmList3 != null) {
                MvvmList.v(mvvmList3, linkedList, false, 2, null);
            }
        }
        return oh5.f0.f319900a;
    }
}
