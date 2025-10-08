package cl3;

import com.tencent.mm.plugin.mvvmlist.MvvmList;
import com.tencent.mm.plugin.repairer.ui.RepairerFileListUI;
import com.tencent.mm.vfs.w6;
import com.tencent.mm.view.recyclerview.WxRecyclerView;

/* loaded from: classes.dex */
public final class q0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ RepairerFileListUI f24930d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q0(RepairerFileListUI repairerFileListUI) {
        super(0);
        this.f24930d = repairerFileListUI;
    }

    @Override // di5.a
    public Object invoke() {
        pl3.v1 v1Var;
        RepairerFileListUI repairerFileListUI = this.f24930d;
        ft4.f stateCenter = repairerFileListUI.getStateCenter();
        if (stateCenter != null && (v1Var = (pl3.v1) stateCenter.getState()) != null) {
            w6.f(v1Var.f328322f);
        }
        int i16 = RepairerFileListUI.g;
        WxRecyclerView wxRecyclerViewA = repairerFileListUI.M6().a();
        kotlin.jvm.internal.o.f(wxRecyclerViewA, "getRecyclerView(...)");
        MvvmList mvvmListA = pb3.u0.a(wxRecyclerViewA);
        if (mvvmListA != null) {
            mvvmListA.u(ph5.p0.f327427d, true);
        }
        ah0.v.V(new p0(repairerFileListUI));
        return oh5.f0.f319900a;
    }
}
