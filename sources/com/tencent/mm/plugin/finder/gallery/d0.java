package com.tencent.mm.plugin.finder.gallery;

import android.content.res.Resources;
import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.convert.cg;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* loaded from: classes2.dex */
public final class d0 extends cg {

    /* renamed from: r, reason: collision with root package name */
    public final /* synthetic */ e0 f105527r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d0(e0 e0Var) {
        super(0, null, null, null, 15, null);
        this.f105527r = e0Var;
    }

    @Override // com.tencent.mm.plugin.finder.convert.cg, c75.r
    /* renamed from: q */
    public void h(c75.s0 holder, BaseFinderFeed item, int i16, int i17, boolean z16, List list) throws Resources.NotFoundException {
        kotlin.jvm.internal.o.g(holder, "holder");
        kotlin.jvm.internal.o.g(item, "item");
        super.h(holder, item, i16, i17, z16, list);
        p52.d dVar = p52.d.f324422a;
        View itemView = holder.itemView;
        kotlin.jvm.internal.o.f(itemView, "itemView");
        e0 e0Var = this.f105527r;
        e0Var.getClass();
        dVar.a(itemView, item, false, e0Var instanceof y);
        View viewFindViewById = holder.itemView.findViewById(R.id.eig);
        if (viewFindViewById != null) {
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(viewFindViewById, arrayList.toArray(), "com/tencent/mm/plugin/finder/gallery/FinderGalleryRingToneConfig$buildItemCoverts$1$getItemConvert$2", "onBindViewHolder", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/finder/model/BaseFinderFeed;IIZLjava/util/List;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(viewFindViewById, "com/tencent/mm/plugin/finder/gallery/FinderGalleryRingToneConfig$buildItemCoverts$1$getItemConvert$2", "onBindViewHolder", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/finder/model/BaseFinderFeed;IIZLjava/util/List;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        View viewFindViewById2 = holder.itemView.findViewById(R.id.lb6);
        if (viewFindViewById2 != null) {
            ArrayList arrayList2 = new ArrayList();
            ThreadLocal threadLocal2 = je0.c.f279565a;
            arrayList2.add(8);
            Collections.reverse(arrayList2);
            ie0.a.d(viewFindViewById2, arrayList2.toArray(), "com/tencent/mm/plugin/finder/gallery/FinderGalleryRingToneConfig$buildItemCoverts$1$getItemConvert$2", "onBindViewHolder", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/finder/model/BaseFinderFeed;IIZLjava/util/List;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById2.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(viewFindViewById2, "com/tencent/mm/plugin/finder/gallery/FinderGalleryRingToneConfig$buildItemCoverts$1$getItemConvert$2", "onBindViewHolder", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/finder/model/BaseFinderFeed;IIZLjava/util/List;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        View viewFindViewById3 = holder.itemView.findViewById(R.id.l96);
        if (viewFindViewById3 == null) {
            return;
        }
        ArrayList arrayList3 = new ArrayList();
        ThreadLocal threadLocal3 = je0.c.f279565a;
        arrayList3.add(8);
        Collections.reverse(arrayList3);
        ie0.a.d(viewFindViewById3, arrayList3.toArray(), "com/tencent/mm/plugin/finder/gallery/FinderGalleryRingToneConfig$buildItemCoverts$1$getItemConvert$2", "onBindViewHolder", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/finder/model/BaseFinderFeed;IIZLjava/util/List;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewFindViewById3.setVisibility(((Integer) arrayList3.get(0)).intValue());
        ie0.a.f(viewFindViewById3, "com/tencent/mm/plugin/finder/gallery/FinderGalleryRingToneConfig$buildItemCoverts$1$getItemConvert$2", "onBindViewHolder", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/finder/model/BaseFinderFeed;IIZLjava/util/List;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }
}
