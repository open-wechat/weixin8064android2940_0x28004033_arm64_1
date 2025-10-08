package sz2;

import android.content.Context;
import com.tencent.mm.plugin.mvvmlist.MvvmList;
import com.tencent.mm.view.recyclerview.WxRecyclerView;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class p2 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ t2 f359950d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p2(t2 t2Var) {
        super(1);
        this.f359950d = t2Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        ArrayList arrayList;
        x25.l0 state = (x25.l0) obj;
        kotlin.jvm.internal.o.g(state, "state");
        ft4.d dVar = state.f233567d;
        t2 t2Var = this.f359950d;
        if (dVar != null && (dVar instanceof x25.c)) {
            t2Var.f359980e.clear();
            t2Var.f359980e.addAll(state.f419610o);
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SelectLabelRemoveContactUIC", "showRemoveTipsBottomSheet() called", null);
            com.tencent.mm.ui.widget.dialog.i1 i1Var = new com.tencent.mm.ui.widget.dialog.i1((Context) t2Var.getContext(), 1, true);
            i1Var.f198461i = new q2(1, t2Var);
            i1Var.f198469q = new r2(1, t2Var);
            i1Var.u();
        }
        ft4.d dVar2 = state.f233567d;
        if (dVar2 != null && (dVar2 instanceof x25.b)) {
            if (t2Var.f359985m) {
                t2Var.f359985m = false;
            } else {
                WxRecyclerView wxRecyclerViewK = ((hl.i1) ((oh5.n) t2Var.f359979d).getValue()).k();
                kotlin.jvm.internal.o.f(wxRecyclerViewK, "getSelectContactRv(...)");
                MvvmList mvvmListA = pb3.u0.a(wxRecyclerViewK);
                kz2.q.f294672a.a(0, 2, 1, 23, t2Var.f359981f, t2Var.I3(), 0, 0, (mvvmListA == null || (arrayList = mvvmListA.f143239o) == null) ? 0 : arrayList.size(), 0);
                t2Var.f359984i = 0;
                t2Var.f359983h = 0;
                t2Var.f359982g = false;
            }
        }
        ft4.d dVar3 = state.f233567d;
        if (dVar3 != null && (dVar3 instanceof x25.w0)) {
            t2Var.f359983h++;
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Mvvm.SelectContactReportUIC", "onCreate: UnSelectUserActionFromFooterView " + ((x25.w0) dVar3).f419656b, null);
        }
        ft4.d dVar4 = state.f233567d;
        if (dVar4 != null && (dVar4 instanceof x25.k)) {
            t2Var.f359982g = true;
        }
        if (dVar4 != null && (dVar4 instanceof x25.x0)) {
            t2Var.f359984i += Math.abs(((x25.x0) dVar4).f419661b);
        }
        return oh5.f0.f319900a;
    }
}
