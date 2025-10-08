package uc4;

import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.c2;
import androidx.recyclerview.widget.h3;
import androidx.recyclerview.widget.z0;
import com.tencent.mm.plugin.vlog.ui.widget.VLogThumbView;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.Objects;
import qb4.e0;

/* loaded from: classes10.dex */
public final class r extends z0 {

    /* renamed from: c */
    public final /* synthetic */ VLogThumbView f372141c;

    public r(VLogThumbView vLogThumbView) {
        this.f372141c = vLogThumbView;
    }

    @Override // androidx.recyclerview.widget.z0
    public int c(RecyclerView recyclerView, h3 viewHolder) {
        kotlin.jvm.internal.o.g(recyclerView, "recyclerView");
        kotlin.jvm.internal.o.g(viewHolder, "viewHolder");
        if (this.f372141c.D) {
            return z0.g(15, 0);
        }
        return 0;
    }

    @Override // androidx.recyclerview.widget.z0
    public boolean i(RecyclerView recyclerView, h3 viewHolder, h3 target) {
        kotlin.jvm.internal.o.g(recyclerView, "recyclerView");
        kotlin.jvm.internal.o.g(viewHolder, "viewHolder");
        kotlin.jvm.internal.o.g(target, "target");
        VLogThumbView vLogThumbView = this.f372141c;
        if (!vLogThumbView.D || viewHolder.getItemViewType() != target.getItemViewType()) {
            return false;
        }
        int adapterPosition = viewHolder.getAdapterPosition();
        int adapterPosition2 = target.getAdapterPosition();
        LinkedList linkedList = vLogThumbView.C;
        ((cc4.a) linkedList.get(adapterPosition)).f22835i = adapterPosition2;
        ((cc4.a) linkedList.get(adapterPosition2)).f22835i = adapterPosition;
        c2 adapter = recyclerView.getAdapter();
        if (adapter != null) {
            adapter.notifyItemMoved(adapterPosition, adapterPosition2);
        }
        Collections.swap(linkedList, adapterPosition, adapterPosition2);
        u sortCallback = vLogThumbView.getSortCallback();
        if (sortCallback != null) {
            Collections.swap(((e0) sortCallback).f335264a.H.f165672u, adapterPosition - 1, adapterPosition2 - 1);
        }
        return true;
    }

    @Override // androidx.recyclerview.widget.z0
    public void k(h3 h3Var, int i16) {
        VLogThumbView vLogThumbView = this.f372141c;
        if (vLogThumbView.D) {
            Objects.toString(h3Var);
            LinkedList linkedList = vLogThumbView.C;
            if (h3Var != null) {
                RecyclerView.LayoutManager layoutManager = vLogThumbView.getRecyclerView().getLayoutManager();
                kotlin.jvm.internal.o.e(layoutManager, "null cannot be cast to non-null type androidx.recyclerview.widget.LinearLayoutManager");
                LinearLayoutManager linearLayoutManager = (LinearLayoutManager) layoutManager;
                int adapterPosition = h3Var.getAdapterPosition();
                int iB = ((int) vLogThumbView.f166089u) - (is4.a.b(vLogThumbView.getRecyclerView().getContext(), 56) / 2);
                ArrayList arrayList = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList.add(Integer.valueOf(iB));
                arrayList.add(Integer.valueOf(adapterPosition));
                Collections.reverse(arrayList);
                ie0.a.d(linearLayoutManager, arrayList.toArray(), "com/tencent/mm/plugin/vlog/ui/widget/VLogThumbView$4", "onSelectedChanged", "(Landroidx/recyclerview/widget/RecyclerView$ViewHolder;I)V", "Undefined", "scrollToPositionWithOffset", "(II)V");
                linearLayoutManager.P(((Integer) arrayList.get(0)).intValue(), ((Integer) arrayList.get(1)).intValue());
                ie0.a.f(linearLayoutManager, "com/tencent/mm/plugin/vlog/ui/widget/VLogThumbView$4", "onSelectedChanged", "(Landroidx/recyclerview/widget/RecyclerView$ViewHolder;I)V", "Undefined", "scrollToPositionWithOffset", "(II)V");
                Iterator it = linkedList.iterator();
                while (it.hasNext()) {
                    ((cc4.a) it.next()).f22834h = true;
                }
                cc4.r rVar = vLogThumbView.f166078g;
                rVar.notifyItemRangeChanged(0, rVar.getItemCount());
            }
            if (h3Var == null && i16 == 0) {
                u sortCallback = vLogThumbView.getSortCallback();
                if (sortCallback != null) {
                    ((e0) sortCallback).a();
                }
                vLogThumbView.f166082n = true;
                Iterator it5 = linkedList.iterator();
                while (it5.hasNext()) {
                    ((cc4.a) it5.next()).f22834h = false;
                }
                vLogThumbView.post(new q(vLogThumbView));
            }
        }
    }

    @Override // androidx.recyclerview.widget.z0
    public void l(h3 viewHolder, int i16) {
        kotlin.jvm.internal.o.g(viewHolder, "viewHolder");
    }
}
