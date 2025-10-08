package com.tencent.mm.plugin.finder.uniComments;

import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes2.dex */
public final class j2 {

    /* renamed from: a, reason: collision with root package name */
    public final RecyclerView f122497a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ q3 f122498b;

    public j2(q3 q3Var, RecyclerView recyclerView) {
        kotlin.jvm.internal.o.g(recyclerView, "recyclerView");
        this.f122498b = q3Var;
        this.f122497a = recyclerView;
    }

    public final void a(long j16, long j17, boolean z16) {
        androidx.recyclerview.widget.c2 adapter;
        RecyclerView recyclerView = this.f122497a;
        q3 q3Var = this.f122498b;
        if (j16 != 0) {
            int iF = q3Var.f122593f.f();
            ArrayList arrayList = q3Var.f122593f.f122584a;
            ArrayList arrayList2 = new ArrayList();
            Iterator it = arrayList.iterator();
            int i16 = -1;
            int i17 = 0;
            while (it.hasNext()) {
                Object next = it.next();
                int i18 = i17 + 1;
                if (i17 < 0) {
                    ph5.c0.p();
                    throw null;
                }
                fm2.i iVar = (fm2.i) next;
                if (iVar.f231789d.y0() == j16) {
                    i16 = i17;
                }
                if (iVar.f231789d.y0() == j16 || iVar.f231789d.Q0() == j16) {
                    arrayList2.add(next);
                }
                i17 = i18;
            }
            int size = arrayList2.size();
            arrayList.removeAll(arrayList2);
            Integer numValueOf = Integer.valueOf(i16);
            Integer numValueOf2 = Integer.valueOf(size);
            if (z16 && numValueOf.intValue() >= 0 && numValueOf.intValue() + numValueOf2.intValue() <= iF && (adapter = recyclerView.getAdapter()) != null) {
                adapter.notifyItemRangeRemoved(numValueOf.intValue(), numValueOf2.intValue());
            }
        } else {
            ArrayList arrayList3 = q3Var.f122593f.f122584a;
            ArrayList arrayList4 = new ArrayList();
            Iterator it5 = arrayList3.iterator();
            while (it5.hasNext()) {
                Object next2 = it5.next();
                if (((fm2.i) next2).f231789d.field_localCommentId == j17) {
                    arrayList4.add(next2);
                }
            }
            arrayList3.removeAll(arrayList4);
        }
        androidx.recyclerview.widget.c2 adapter2 = recyclerView.getAdapter();
        if (adapter2 != null) {
            adapter2.notifyDataSetChanged();
        }
    }
}
