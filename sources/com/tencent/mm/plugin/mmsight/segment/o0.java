package com.tencent.mm.plugin.mmsight.segment;

import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.t2;
import java.util.ArrayList;

/* loaded from: classes13.dex */
public final class o0 extends t2 {

    /* renamed from: d */
    public final /* synthetic */ RecyclerThumbSeekBarExtend f140260d;

    public o0(RecyclerThumbSeekBarExtend recyclerThumbSeekBarExtend) {
        this.f140260d = recyclerThumbSeekBarExtend;
    }

    @Override // androidx.recyclerview.widget.t2
    public void onScrollStateChanged(RecyclerView recyclerView, int i16) {
        RecyclerThumbSeekBarExtend recyclerThumbSeekBarExtend;
        h hVar;
        ArrayList arrayList = new ArrayList();
        arrayList.add(recyclerView);
        arrayList.add(Integer.valueOf(i16));
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/mmsight/segment/RecyclerThumbSeekBarExtend$recyclerViewScrollListener$1", "androidx/recyclerview/widget/RecyclerView$OnScrollListener", "onScrollStateChanged", "(Landroidx/recyclerview/widget/RecyclerView;I)V", this, array);
        kotlin.jvm.internal.o.g(recyclerView, "recyclerView");
        if (i16 == 0 && (hVar = (recyclerThumbSeekBarExtend = this.f140260d).f140090i) != null) {
            kotlin.jvm.internal.o.d(hVar);
            hVar.t(recyclerThumbSeekBarExtend.c(), recyclerThumbSeekBarExtend.b());
        }
        ie0.a.h(this, "com/tencent/mm/plugin/mmsight/segment/RecyclerThumbSeekBarExtend$recyclerViewScrollListener$1", "androidx/recyclerview/widget/RecyclerView$OnScrollListener", "onScrollStateChanged", "(Landroidx/recyclerview/widget/RecyclerView;I)V");
    }

    @Override // androidx.recyclerview.widget.t2
    public void onScrolled(RecyclerView recyclerView, int i16, int i17) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(recyclerView);
        arrayList.add(Integer.valueOf(i16));
        arrayList.add(Integer.valueOf(i17));
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/mmsight/segment/RecyclerThumbSeekBarExtend$recyclerViewScrollListener$1", "androidx/recyclerview/widget/RecyclerView$OnScrollListener", "onScrolled", "(Landroidx/recyclerview/widget/RecyclerView;II)V", this, array);
        ie0.a.h(this, "com/tencent/mm/plugin/mmsight/segment/RecyclerThumbSeekBarExtend$recyclerViewScrollListener$1", "androidx/recyclerview/widget/RecyclerView$OnScrollListener", "onScrolled", "(Landroidx/recyclerview/widget/RecyclerView;II)V");
    }
}
