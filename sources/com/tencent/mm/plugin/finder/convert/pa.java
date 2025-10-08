package com.tencent.mm.plugin.finder.convert;

import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;

/* loaded from: classes2.dex */
public final class pa extends androidx.recyclerview.widget.t2 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ c75.s0 f98549d;

    public pa(c75.s0 s0Var) {
        this.f98549d = s0Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x004f  */
    @Override // androidx.recyclerview.widget.t2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onScrollStateChanged(androidx.recyclerview.widget.RecyclerView r7, int r8) {
        /*
            r6 = this;
            java.lang.String r0 = "com/tencent/mm/plugin/finder/convert/FinderFeedFullConvert$onMediaOperate$1"
            java.lang.String r1 = "androidx/recyclerview/widget/RecyclerView$OnScrollListener"
            java.lang.String r2 = "onScrollStateChanged"
            java.lang.String r3 = "(Landroidx/recyclerview/widget/RecyclerView;I)V"
            java.util.ArrayList r4 = new java.util.ArrayList
            r4.<init>()
            r4.add(r7)
            java.lang.Integer r5 = java.lang.Integer.valueOf(r8)
            r4.add(r5)
            java.lang.Object[] r5 = r4.toArray()
            r4.clear()
            r4 = r6
            ie0.a.b(r0, r1, r2, r3, r4, r5)
            java.lang.String r0 = "recyclerView"
            kotlin.jvm.internal.o.g(r7, r0)
            if (r8 != 0) goto L80
            c75.s0 r7 = r6.f98549d
            android.content.Context r8 = r7.f20431e
            java.lang.String r0 = "getContext(...)"
            kotlin.jvm.internal.o.f(r8, r0)
            d05.z r0 = d05.z.f207384a
            boolean r1 = r8 instanceof androidx.appcompat.app.AppCompatActivity
            if (r1 == 0) goto L74
            androidx.appcompat.app.AppCompatActivity r8 = (androidx.appcompat.app.AppCompatActivity) r8
            d05.v r8 = r0.a(r8)
            java.lang.Class<com.tencent.mm.plugin.finder.viewmodel.component.FinderSpeedControlUIC> r0 = com.tencent.mm.plugin.finder.viewmodel.component.FinderSpeedControlUIC.class
            androidx.lifecycle.c1 r8 = r8.a(r0)
            com.tencent.mm.plugin.finder.viewmodel.component.FinderSpeedControlUIC r8 = (com.tencent.mm.plugin.finder.viewmodel.component.FinderSpeedControlUIC) r8
            r0 = 0
            if (r8 == 0) goto L4f
            boolean r8 = r8.f125642y
            r1 = 1
            if (r8 != r1) goto L4f
            goto L50
        L4f:
            r1 = r0
        L50:
            if (r1 == 0) goto L6a
            androidx.recyclerview.widget.RecyclerView r8 = r7.l()
            r1 = 0
            if (r8 == 0) goto L5e
            androidx.recyclerview.widget.RecyclerView$LayoutManager r8 = r8.getLayoutManager()
            goto L5f
        L5e:
            r8 = r1
        L5f:
            boolean r2 = r8 instanceof com.tencent.mm.plugin.finder.view.manager.FinderLinearLayoutManager
            if (r2 == 0) goto L66
            r1 = r8
            com.tencent.mm.plugin.finder.view.manager.FinderLinearLayoutManager r1 = (com.tencent.mm.plugin.finder.view.manager.FinderLinearLayoutManager) r1
        L66:
            if (r1 == 0) goto L6a
            r1.C = r0
        L6a:
            androidx.recyclerview.widget.RecyclerView r7 = r7.l()
            if (r7 == 0) goto L80
            r7.U0(r6)
            goto L80
        L74:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "Check failed."
            java.lang.String r8 = r8.toString()
            r7.<init>(r8)
            throw r7
        L80:
            java.lang.String r7 = "onScrollStateChanged"
            java.lang.String r8 = "(Landroidx/recyclerview/widget/RecyclerView;I)V"
            java.lang.String r0 = "com/tencent/mm/plugin/finder/convert/FinderFeedFullConvert$onMediaOperate$1"
            java.lang.String r1 = "androidx/recyclerview/widget/RecyclerView$OnScrollListener"
            ie0.a.h(r6, r0, r1, r7, r8)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.convert.pa.onScrollStateChanged(androidx.recyclerview.widget.RecyclerView, int):void");
    }

    @Override // androidx.recyclerview.widget.t2
    public void onScrolled(RecyclerView recyclerView, int i16, int i17) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(recyclerView);
        arrayList.add(Integer.valueOf(i16));
        arrayList.add(Integer.valueOf(i17));
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/convert/FinderFeedFullConvert$onMediaOperate$1", "androidx/recyclerview/widget/RecyclerView$OnScrollListener", "onScrolled", "(Landroidx/recyclerview/widget/RecyclerView;II)V", this, array);
        ie0.a.h(this, "com/tencent/mm/plugin/finder/convert/FinderFeedFullConvert$onMediaOperate$1", "androidx/recyclerview/widget/RecyclerView$OnScrollListener", "onScrolled", "(Landroidx/recyclerview/widget/RecyclerView;II)V");
    }
}
