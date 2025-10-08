package com.tencent.mm.plugin.finder.highlight;

import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.t2;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public final class i extends t2 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ j f105602d;

    public i(j jVar) {
        this.f105602d = jVar;
    }

    @Override // androidx.recyclerview.widget.t2
    public void onScrollStateChanged(RecyclerView recyclerView, int i16) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(recyclerView);
        arrayList.add(Integer.valueOf(i16));
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/highlight/FinderLiveHighlightDrawerBuilder$onBuildDrawerBody$1", "androidx/recyclerview/widget/RecyclerView$OnScrollListener", "onScrollStateChanged", "(Landroidx/recyclerview/widget/RecyclerView;I)V", this, array);
        ie0.a.h(this, "com/tencent/mm/plugin/finder/highlight/FinderLiveHighlightDrawerBuilder$onBuildDrawerBody$1", "androidx/recyclerview/widget/RecyclerView$OnScrollListener", "onScrollStateChanged", "(Landroidx/recyclerview/widget/RecyclerView;I)V");
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0097  */
    @Override // androidx.recyclerview.widget.t2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onScrolled(androidx.recyclerview.widget.RecyclerView r12, int r13, int r14) {
        /*
            Method dump skipped, instructions count: 255
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.highlight.i.onScrolled(androidx.recyclerview.widget.RecyclerView, int, int):void");
    }
}
