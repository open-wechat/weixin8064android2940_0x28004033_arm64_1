package pl3;

import c75.r;
import com.tencent.mm.R;
import com.tencent.mm.plugin.mvvmlist.MvvmList;
import com.tencent.mm.view.recyclerview.WxLinearLayoutManager;
import com.tencent.mm.view.recyclerview.WxRecyclerView;
import java.util.LinkedList;
import ll3.c;
import wq4.ad5;

/* loaded from: classes10.dex */
public final class c3 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ d3 f328174d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c3(d3 d3Var) {
        super(1);
        this.f328174d = d3Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        MvvmList mvvmList;
        ol3.b state = (ol3.b) obj;
        kotlin.jvm.internal.o.g(state, "state");
        ft4.d dVar = state.f233567d;
        d3 d3Var = this.f328174d;
        if (dVar != null && (dVar instanceof ol3.a)) {
            ol3.a aVar = (ol3.a) dVar;
            WxRecyclerView wxRecyclerView = (WxRecyclerView) d3Var.findViewById(R.id.lqa);
            if (wxRecyclerView != null) {
                wxRecyclerView.setLayoutManager(new WxLinearLayoutManager(d3Var.getActivity()));
            }
            MvvmList mvvmList2 = new MvvmList(new el3.d(aVar.f320519b), new pb3.n0(), d3Var.getActivity(), null, null, 24, null);
            if (wxRecyclerView != null) {
                pb3.t0 t0Var = new pb3.t0(mvvmList2, new c75.s() { // from class: com.tencent.mm.plugin.repairer.ui.uic.RepairerItemSettingListUIC$buildItemCoverts$1
                    @Override // c75.s
                    public r getItemConvert(int type) {
                        return new c();
                    }
                }, false);
                t0Var.A = d3Var.f328180e;
                wxRecyclerView.setAdapter(t0Var);
            }
            d3Var.f328179d = mvvmList2;
        }
        ft4.d dVar2 = state.f233567d;
        if (dVar2 != null && (dVar2 instanceof ol3.e) && wk5.n0.K(((ol3.e) dVar2).f320523b) && (mvvmList = d3Var.f328179d) != null) {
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
            MvvmList mvvmList3 = d3Var.f328179d;
            if (mvvmList3 != null) {
                MvvmList.v(mvvmList3, linkedList, false, 2, null);
            }
        }
        return oh5.f0.f319900a;
    }
}
