package qe2;

import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import md2.k4;
import wq4.im1;
import wq4.ur1;

/* loaded from: classes.dex */
public final class k1 implements androidx.lifecycle.k0 {

    /* renamed from: d */
    public final /* synthetic */ a2 f336202d;

    public k1(a2 a2Var) {
        this.f336202d = a2Var;
    }

    @Override // androidx.lifecycle.k0
    public void onChanged(Object obj) {
        im1 im1Var = (im1) obj;
        a2 a2Var = this.f336202d;
        if (!a2Var.f336084t.isShown()) {
            com.tencent.mm.sdk.platformtools.m2.j("FinderLiveLotteryPanelWidget", "updateLotteryList but invisible!", null);
            return;
        }
        RecyclerView recyclerView = a2Var.f336084t;
        kotlin.jvm.internal.o.f(recyclerView, "access$getLotteryList$p(...)");
        kotlin.jvm.internal.o.d(im1Var);
        com.tencent.mm.plugin.finder.live.plugin.i basePlugin = a2Var.getBasePlugin();
        boolean z16 = basePlugin != null && ((zd2.v0) basePlugin.P0(zd2.v0.class)).P;
        j1 j1Var = a2Var.f336087w;
        j1Var.getClass();
        LinkedList list = im1Var.getList(1);
        ArrayList arrayList = j1Var.f336192d;
        arrayList.clear();
        if (!k4.f304092a.o()) {
            kotlin.jvm.internal.o.d(list);
            ah0.v.c0(list, i1.f336183d);
        }
        if (!(list == null || list.isEmpty())) {
            arrayList.addAll(list);
        }
        Iterator it = arrayList.iterator();
        int i16 = 0;
        while (true) {
            if (!it.hasNext()) {
                i16 = -1;
                break;
            } else {
                if (((ur1) it.next()).getInteger(0) == im1Var.getInteger(2)) {
                    break;
                } else {
                    i16++;
                }
            }
        }
        if (i16 >= 0 && i16 < j1Var.getItemCount()) {
            k4 k4Var = k4.f304092a;
            recyclerView.getViewTreeObserver().addOnGlobalLayoutListener(new md2.z2(recyclerView, i16, 0));
        } else {
            com.tencent.mm.sdk.platformtools.m2.j("FinderLiveLotteryPanelListAdapter", "updateLotteryList haveJoinLive:" + z16 + ", locationPos:" + i16 + ",location_id:" + im1Var.getInteger(2) + ", itemCount:" + j1Var.getItemCount() + ',', null);
        }
        j1Var.f336193e = z16;
        j1Var.notifyDataSetChanged();
    }
}
