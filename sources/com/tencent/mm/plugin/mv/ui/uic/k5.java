package com.tencent.mm.plugin.mv.ui.uic;

import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;

/* loaded from: classes10.dex */
public final class k5 extends androidx.recyclerview.widget.t2 {

    /* renamed from: d */
    public final /* synthetic */ z5 f142436d;

    public k5(z5 z5Var) {
        this.f142436d = z5Var;
    }

    @Override // androidx.recyclerview.widget.t2
    public void onScrollStateChanged(RecyclerView recyclerView, int i16) {
        y64.b player;
        y64.b player2;
        ArrayList arrayList = new ArrayList();
        arrayList.add(recyclerView);
        arrayList.add(Integer.valueOf(i16));
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/mv/ui/uic/MusicMvMakerItemEditUIC$scrollListener$1", "androidx/recyclerview/widget/RecyclerView$OnScrollListener", "onScrollStateChanged", "(Landroidx/recyclerview/widget/RecyclerView;I)V", this, array);
        kotlin.jvm.internal.o.g(recyclerView, "recyclerView");
        if (i16 == 0) {
            z5 z5Var = this.f142436d;
            if (z5Var.D3().getChildCount() <= 0) {
                ie0.a.h(this, "com/tencent/mm/plugin/mv/ui/uic/MusicMvMakerItemEditUIC$scrollListener$1", "androidx/recyclerview/widget/RecyclerView$OnScrollListener", "onScrollStateChanged", "(Landroidx/recyclerview/widget/RecyclerView;I)V");
                return;
            }
            long paddingStart = (long) ((z5Var.D3().getPaddingStart() - z5Var.D3().getChildAt(0).getLeft()) / z5Var.f142768v);
            y64.d dVar = z5Var.f142764r;
            if (dVar != null && (player2 = dVar.getPlayer()) != null) {
                ((y64.v) player2).H(paddingStart, z5Var.f142767u + paddingStart);
            }
            y64.d dVar2 = z5Var.f142764r;
            if (dVar2 != null && (player = dVar2.getPlayer()) != null) {
                y64.b.g(player, (int) paddingStart, true, null, 4, null);
            }
            z5.B3(z5Var);
            xa3.q qVar = z5Var.f142769w;
            if (qVar != null) {
                z5Var.F.f142406a = 0L;
                ca3.t.g().a().c(qVar.f421950e);
            }
            z5Var.B = true;
        }
        ie0.a.h(this, "com/tencent/mm/plugin/mv/ui/uic/MusicMvMakerItemEditUIC$scrollListener$1", "androidx/recyclerview/widget/RecyclerView$OnScrollListener", "onScrollStateChanged", "(Landroidx/recyclerview/widget/RecyclerView;I)V");
    }

    @Override // androidx.recyclerview.widget.t2
    public void onScrolled(RecyclerView recyclerView, int i16, int i17) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(recyclerView);
        arrayList.add(Integer.valueOf(i16));
        arrayList.add(Integer.valueOf(i17));
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/mv/ui/uic/MusicMvMakerItemEditUIC$scrollListener$1", "androidx/recyclerview/widget/RecyclerView$OnScrollListener", "onScrolled", "(Landroidx/recyclerview/widget/RecyclerView;II)V", this, array);
        kotlin.jvm.internal.o.g(recyclerView, "recyclerView");
        z5 z5Var = this.f142436d;
        if (z5Var.D3().getChildCount() <= 0) {
            ie0.a.h(this, "com/tencent/mm/plugin/mv/ui/uic/MusicMvMakerItemEditUIC$scrollListener$1", "androidx/recyclerview/widget/RecyclerView$OnScrollListener", "onScrolled", "(Landroidx/recyclerview/widget/RecyclerView;II)V");
            return;
        }
        z5Var.D = (long) ((z5Var.D3().getPaddingStart() - z5Var.D3().getChildAt(0).getLeft()) / z5Var.f142768v);
        ie0.a.h(this, "com/tencent/mm/plugin/mv/ui/uic/MusicMvMakerItemEditUIC$scrollListener$1", "androidx/recyclerview/widget/RecyclerView$OnScrollListener", "onScrolled", "(Landroidx/recyclerview/widget/RecyclerView;II)V");
    }
}
