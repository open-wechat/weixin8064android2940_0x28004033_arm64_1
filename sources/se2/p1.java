package se2;

import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.t2;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.LinkedList;
import qb2.dd;
import qb2.e4;
import qe2.z2;
import wq4.as1;
import wq4.mm1;
import wq4.tr1;

/* loaded from: classes3.dex */
public final class p1 extends t2 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ u1 f355089d;

    public p1(u1 u1Var) {
        this.f355089d = u1Var;
    }

    @Override // androidx.recyclerview.widget.t2
    public void onScrollStateChanged(RecyclerView recyclerView, int i16) {
        as1 as1Var;
        LinkedList list;
        tr1 tr1Var;
        ArrayList arrayList = new ArrayList();
        arrayList.add(recyclerView);
        arrayList.add(Integer.valueOf(i16));
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/lottery/card/VisitorLotteryCardWinnerListWidget$initWinnerListView$3$1", "androidx/recyclerview/widget/RecyclerView$OnScrollListener", "onScrollStateChanged", "(Landroidx/recyclerview/widget/RecyclerView;I)V", this, array);
        kotlin.jvm.internal.o.g(recyclerView, "recyclerView");
        RecyclerView.LayoutManager layoutManager = recyclerView.getLayoutManager();
        kotlin.jvm.internal.o.e(layoutManager, "null cannot be cast to non-null type androidx.recyclerview.widget.LinearLayoutManager");
        int iX = ((LinearLayoutManager) layoutManager).x();
        u1 u1Var = this.f355089d;
        if (u1Var.f355129l != null) {
            i0 i0Var = u1Var.f355118a;
            mm1 mm1Var = ((z2) i0Var.P0(z2.class)).f336341o;
            if (!(mm1Var != null && mm1Var.getInteger(3) == 1) || iX < 0 || iX < r0.getItemCount() - 10) {
                ah0.v.V(new t1(u1Var, 8));
            } else {
                xd2.x xVar = ((z2) i0Var.P0(z2.class)).f336339m;
                String string = (xVar == null || (tr1Var = xVar.f422778d) == null) ? null : tr1Var.getString(0);
                if (!u1Var.f355130m) {
                    StringBuilder sb6 = new StringBuilder("load more lotteryId:");
                    sb6.append(string);
                    sb6.append(",product size:");
                    mm1 mm1Var2 = ((z2) i0Var.P0(z2.class)).f336341o;
                    sb6.append((mm1Var2 == null || (as1Var = (as1) mm1Var2.getCustom(4)) == null || (list = as1Var.getList(0)) == null) ? null : Integer.valueOf(list.size()));
                    m2.j(u1Var.f355122e, sb6.toString(), null);
                    u1Var.f355130m = true;
                    ah0.v.V(new t1(u1Var, 0));
                    dd ddVarV0 = i0Var.V0();
                    if (ddVarV0 != null) {
                        if (string == null) {
                            string = "";
                        }
                        mm1 mm1Var3 = ((z2) i0Var.P0(z2.class)).f336341o;
                        ((e4) ddVarV0).K(string, mm1Var3 != null ? mm1Var3.getByteString(2) : null, new m1(u1Var));
                    }
                }
            }
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/lottery/card/VisitorLotteryCardWinnerListWidget$initWinnerListView$3$1", "androidx/recyclerview/widget/RecyclerView$OnScrollListener", "onScrollStateChanged", "(Landroidx/recyclerview/widget/RecyclerView;I)V");
    }

    @Override // androidx.recyclerview.widget.t2
    public void onScrolled(RecyclerView recyclerView, int i16, int i17) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(recyclerView);
        arrayList.add(Integer.valueOf(i16));
        arrayList.add(Integer.valueOf(i17));
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/lottery/card/VisitorLotteryCardWinnerListWidget$initWinnerListView$3$1", "androidx/recyclerview/widget/RecyclerView$OnScrollListener", "onScrolled", "(Landroidx/recyclerview/widget/RecyclerView;II)V", this, array);
        ie0.a.h(this, "com/tencent/mm/plugin/finder/lottery/card/VisitorLotteryCardWinnerListWidget$initWinnerListView$3$1", "androidx/recyclerview/widget/RecyclerView$OnScrollListener", "onScrolled", "(Landroidx/recyclerview/widget/RecyclerView;II)V");
    }
}
