package com.tencent.mm.plugin.finder.feed;

import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.plugin.finder.storage.ld0;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes2.dex */
public final class y2 {

    /* renamed from: a, reason: collision with root package name */
    public final RecyclerView f105251a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ b7 f105252b;

    public y2(b7 b7Var, RecyclerView recyclerView) {
        kotlin.jvm.internal.o.g(recyclerView, "recyclerView");
        this.f105252b = b7Var;
        this.f105251a = recyclerView;
    }

    public final void a(long j16, long j17, boolean z16) {
        tn2.n nVar;
        tn2.n nVar2;
        androidx.recyclerview.widget.c2 adapter;
        RecyclerView recyclerView = this.f105251a;
        b7 b7Var = this.f105252b;
        if (j16 != 0) {
            int iH = b7Var.f100476g.h();
            oh5.l lVarC = b7Var.f100476g.c(j16);
            if (z16) {
                Object obj = lVarC.f319907d;
                if (((Number) obj).intValue() >= 0) {
                    int iIntValue = ((Number) obj).intValue();
                    Object obj2 = lVarC.f319908e;
                    if (iIntValue + ((Number) obj2).intValue() <= iH && (adapter = recyclerView.getAdapter()) != null) {
                        adapter.notifyItemRangeRemoved(((Number) obj).intValue(), ((Number) obj2).intValue());
                    }
                }
            }
        } else {
            ArrayList arrayList = b7Var.f100476g.f102602d;
            ArrayList arrayList2 = new ArrayList();
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                Object next = it.next();
                if (((sf2.y0) next).f355659d.field_localCommentId == j17) {
                    arrayList2.add(next);
                }
            }
            arrayList.removeAll(arrayList2);
        }
        com.tencent.mm.plugin.finder.feed.model.y yVar = b7Var.f100476g;
        if (yVar.f102601c == null) {
            if (yVar.h() == 0 && (nVar2 = b7Var.f100482o) != null) {
                nVar2.C();
            }
        } else if (yVar.h() == 1 && (nVar = b7Var.f100482o) != null) {
            nVar.C();
        }
        androidx.recyclerview.widget.c2 adapter2 = recyclerView.getAdapter();
        if (adapter2 != null) {
            adapter2.notifyDataSetChanged();
        }
    }

    public final boolean b(ld0 target, int i16) {
        int i17;
        kotlin.jvm.internal.o.g(target, "target");
        com.tencent.mm.plugin.finder.feed.model.y yVar = this.f105252b.f100476g;
        yVar.getClass();
        long jY0 = target.y0();
        ArrayList arrayList = yVar.f102602d;
        if (jY0 == 0) {
            Iterator it = arrayList.iterator();
            i17 = 0;
            while (it.hasNext()) {
                if (((sf2.y0) it.next()).f355659d.field_localCommentId == target.field_localCommentId) {
                    break;
                }
                i17++;
            }
            i17 = -1;
        } else {
            Iterator it5 = arrayList.iterator();
            i17 = 0;
            while (it5.hasNext()) {
                if (((sf2.y0) it5.next()).f355659d.y0() == target.y0()) {
                    break;
                }
                i17++;
            }
            i17 = -1;
        }
        if (i17 >= 0 && i17 < arrayList.size()) {
            sf2.y0 y0Var = (sf2.y0) arrayList.get(i17);
            y0Var.getClass();
            y0Var.f355659d = target;
        }
        int iIntValue = Integer.valueOf(i17).intValue();
        if (iIntValue >= 0) {
            RecyclerView recyclerView = this.f105251a;
            androidx.recyclerview.widget.c2 adapter = recyclerView.getAdapter();
            if (iIntValue < (adapter != null ? adapter.getItemCount() : 0)) {
                androidx.recyclerview.widget.c2 adapter2 = recyclerView.getAdapter();
                if (adapter2 != null) {
                    adapter2.notifyItemChanged(iIntValue, Integer.valueOf(i16));
                }
                return true;
            }
        }
        return false;
    }
}
