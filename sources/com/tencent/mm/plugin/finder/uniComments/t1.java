package com.tencent.mm.plugin.finder.uniComments;

import android.content.Context;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;

/* loaded from: classes2.dex */
public final class t1 extends androidx.recyclerview.widget.t2 {

    /* renamed from: d, reason: collision with root package name */
    public int f122633d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ a2 f122634e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Context f122635f;

    public t1(a2 a2Var, Context context) {
        this.f122634e = a2Var;
        this.f122635f = context;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0053  */
    @Override // androidx.recyclerview.widget.t2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onScrollStateChanged(androidx.recyclerview.widget.RecyclerView r7, int r8) {
        /*
            r6 = this;
            java.lang.String r0 = "com/tencent/mm/plugin/finder/uniComments/TextStatusTimelineDrawerBuilder$onBuildDrawerBody$1"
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
            r0 = 0
            com.tencent.mm.plugin.finder.uniComments.a2 r1 = r6.f122634e
            if (r8 == 0) goto L53
            r2 = 1
            r3 = 3
            if (r8 == r2) goto L39
            if (r8 == r3) goto L39
            r2 = 4
            if (r8 == r2) goto L53
            r2 = 5
            if (r8 == r2) goto L53
            goto La3
        L39:
            int r7 = r6.f122633d
            if (r7 == r3) goto L49
            java.lang.String r7 = "null cannot be cast to non-null type com.tencent.mm.ui.MMFragmentActivity"
            android.content.Context r2 = r6.f122635f
            kotlin.jvm.internal.o.e(r2, r7)
            com.tencent.mm.ui.MMFragmentActivity r2 = (com.tencent.mm.ui.MMFragmentActivity) r2
            r2.hideVKB()
        L49:
            com.tencent.mm.plugin.finder.uniComments.TextStatusCommentFooter r7 = r1.f()
            java.lang.String r1 = ""
            r7.h(r1, r1, r0)
            goto La3
        L53:
            androidx.recyclerview.widget.RecyclerView$LayoutManager r7 = r7.getLayoutManager()
            java.lang.String r2 = "null cannot be cast to non-null type androidx.recyclerview.widget.LinearLayoutManager"
            kotlin.jvm.internal.o.e(r7, r2)
            androidx.recyclerview.widget.LinearLayoutManager r7 = (androidx.recyclerview.widget.LinearLayoutManager) r7
            com.tencent.mm.plugin.finder.uniComments.d r1 = r1.f122389d
            int r7 = r7.y()
            com.tencent.mm.plugin.finder.uniComments.o0 r1 = (com.tencent.mm.plugin.finder.uniComments.o0) r1
            com.tencent.mm.plugin.finder.uniComments.o1 r2 = r1.f122550h
            java.util.ArrayList r2 = r2.f122566a
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            java.lang.String r4 = "preloadNextPage, onScrollIdle, lastVisiblePosition:"
            r3.<init>(r4)
            r3.append(r7)
            java.lang.String r4 = ", dataList size:"
            r3.append(r4)
            int r4 = r2.size()
            r3.append(r4)
            java.lang.String r4 = ", canPreload:"
            r3.append(r4)
            boolean r1 = r1.B
            r3.append(r1)
            java.lang.String r1 = r3.toString()
            java.lang.String r3 = "MicroMsg.TextStatus.TextStatusCommentDrawerPresenter"
            com.tencent.mm.sdk.platformtools.m2.j(r3, r1, r0)
            if (r7 < 0) goto La3
            int r0 = r2.size()
            if (r7 >= r0) goto La3
            r2.size()
            com.tencent.mm.plugin.finder.storage.a20 r7 = com.tencent.mm.plugin.finder.storage.a20.f118939a
            r7.n()
        La3:
            r6.f122633d = r8
            java.lang.String r7 = "onScrollStateChanged"
            java.lang.String r8 = "(Landroidx/recyclerview/widget/RecyclerView;I)V"
            java.lang.String r0 = "com/tencent/mm/plugin/finder/uniComments/TextStatusTimelineDrawerBuilder$onBuildDrawerBody$1"
            java.lang.String r1 = "androidx/recyclerview/widget/RecyclerView$OnScrollListener"
            ie0.a.h(r6, r0, r1, r7, r8)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.uniComments.t1.onScrollStateChanged(androidx.recyclerview.widget.RecyclerView, int):void");
    }

    @Override // androidx.recyclerview.widget.t2
    public void onScrolled(RecyclerView recyclerView, int i16, int i17) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(recyclerView);
        arrayList.add(Integer.valueOf(i16));
        arrayList.add(Integer.valueOf(i17));
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/uniComments/TextStatusTimelineDrawerBuilder$onBuildDrawerBody$1", "androidx/recyclerview/widget/RecyclerView$OnScrollListener", "onScrolled", "(Landroidx/recyclerview/widget/RecyclerView;II)V", this, array);
        ie0.a.h(this, "com/tencent/mm/plugin/finder/uniComments/TextStatusTimelineDrawerBuilder$onBuildDrawerBody$1", "androidx/recyclerview/widget/RecyclerView$OnScrollListener", "onScrolled", "(Landroidx/recyclerview/widget/RecyclerView;II)V");
    }
}
