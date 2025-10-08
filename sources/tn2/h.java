package tn2;

import android.content.Context;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.t2;
import com.tencent.mm.ui.MMFragmentActivity;
import java.util.ArrayList;
import kotlin.jvm.internal.o;

/* loaded from: classes2.dex */
public final class h extends t2 {

    /* renamed from: d, reason: collision with root package name */
    public int f366005d;

    /* renamed from: e, reason: collision with root package name */
    public int f366006e = -1;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Context f366007f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ n f366008g;

    public h(Context context, n nVar) {
        this.f366007f = context;
        this.f366008g = nVar;
    }

    @Override // androidx.recyclerview.widget.t2
    public void onScrollStateChanged(RecyclerView recyclerView, int i16) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(recyclerView);
        arrayList.add(Integer.valueOf(i16));
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/view/builder/FinderTimelineDrawerBuilder$onBuildDrawerBody$3", "androidx/recyclerview/widget/RecyclerView$OnScrollListener", "onScrollStateChanged", "(Landroidx/recyclerview/widget/RecyclerView;I)V", this, array);
        o.g(recyclerView, "recyclerView");
        if ((i16 == 1 || i16 == 3) && this.f366005d != 3) {
            Context context = this.f366007f;
            o.e(context, "null cannot be cast to non-null type com.tencent.mm.ui.MMFragmentActivity");
            ((MMFragmentActivity) context).hideVKB();
        }
        this.f366005d = i16;
        ie0.a.h(this, "com/tencent/mm/plugin/finder/view/builder/FinderTimelineDrawerBuilder$onBuildDrawerBody$3", "androidx/recyclerview/widget/RecyclerView$OnScrollListener", "onScrollStateChanged", "(Landroidx/recyclerview/widget/RecyclerView;I)V");
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x008b  */
    @Override // androidx.recyclerview.widget.t2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onScrolled(androidx.recyclerview.widget.RecyclerView r7, int r8, int r9) {
        /*
            r6 = this;
            java.lang.String r0 = "com/tencent/mm/plugin/finder/view/builder/FinderTimelineDrawerBuilder$onBuildDrawerBody$3"
            java.lang.String r1 = "androidx/recyclerview/widget/RecyclerView$OnScrollListener"
            java.lang.String r2 = "onScrolled"
            java.lang.String r3 = "(Landroidx/recyclerview/widget/RecyclerView;II)V"
            java.util.ArrayList r4 = new java.util.ArrayList
            r4.<init>()
            r4.add(r7)
            java.lang.Integer r8 = java.lang.Integer.valueOf(r8)
            r4.add(r8)
            java.lang.Integer r8 = java.lang.Integer.valueOf(r9)
            r4.add(r8)
            java.lang.Object[] r5 = r4.toArray()
            r4.clear()
            r4 = r6
            ie0.a.b(r0, r1, r2, r3, r4, r5)
            java.lang.String r8 = "recyclerView"
            kotlin.jvm.internal.o.g(r7, r8)
            java.lang.String r8 = "getService(...)"
            java.lang.Class<ap.i> r0 = ap.i.class
            java.lang.String r1 = "null cannot be cast to non-null type androidx.recyclerview.widget.LinearLayoutManager"
            tn2.n r2 = r6.f366008g
            if (r9 <= 0) goto L53
            com.tencent.mm.plugin.finder.presenter.contract.CommentDrawerContract$NPresenter r3 = r2.f366020d
            boolean r3 = r3.c0()
            if (r3 == 0) goto L53
            androidx.recyclerview.widget.RecyclerView$LayoutManager r3 = r7.getLayoutManager()
            kotlin.jvm.internal.o.e(r3, r1)
            androidx.recyclerview.widget.LinearLayoutManager r3 = (androidx.recyclerview.widget.LinearLayoutManager) r3
            int r4 = r3.y()
            com.tencent.mm.plugin.finder.presenter.contract.CommentDrawerContract$NPresenter r5 = r2.f366020d
            r5.y(r4)
            goto L8c
        L53:
            if (r9 >= 0) goto L8b
            com.tencent.mm.plugin.finder.presenter.contract.CommentDrawerContract$NPresenter r3 = r2.f366020d
            boolean r3 = r3.P()
            if (r3 == 0) goto L8b
            bv4.m r3 = bv4.n0.c(r0)
            kotlin.jvm.internal.o.f(r3, r8)
            ap.i r3 = (ap.i) r3
            com.tencent.mm.plugin.finder.storage.a20 r3 = com.tencent.mm.plugin.finder.storage.a20.f118939a
            o32.g r3 = r3.F()
            java.lang.Object r3 = r3.p()
            java.lang.Boolean r3 = (java.lang.Boolean) r3
            boolean r3 = r3.booleanValue()
            if (r3 == 0) goto L8b
            androidx.recyclerview.widget.RecyclerView$LayoutManager r3 = r7.getLayoutManager()
            kotlin.jvm.internal.o.e(r3, r1)
            androidx.recyclerview.widget.LinearLayoutManager r3 = (androidx.recyclerview.widget.LinearLayoutManager) r3
            int r4 = r3.w()
            com.tencent.mm.plugin.finder.presenter.contract.CommentDrawerContract$NPresenter r5 = r2.f366020d
            r5.m(r4)
            goto L8c
        L8b:
            r3 = 0
        L8c:
            bv4.m r0 = bv4.n0.c(r0)
            kotlin.jvm.internal.o.f(r0, r8)
            ap.i r0 = (ap.i) r0
            com.tencent.mm.plugin.finder.storage.a20 r8 = com.tencent.mm.plugin.finder.storage.a20.f118939a
            oh5.g r8 = com.tencent.mm.plugin.finder.storage.a20.f119275w6
            oh5.n r8 = (oh5.n) r8
            java.lang.Object r8 = r8.getValue()
            o32.g r8 = (o32.g) r8
            java.lang.Object r8 = r8.p()
            java.lang.Boolean r8 = (java.lang.Boolean) r8
            boolean r8 = r8.booleanValue()
            if (r8 == 0) goto Le8
            android.view.View r8 = r2.D
            if (r8 == 0) goto Le1
            boolean r8 = r2.E
            if (r8 != 0) goto Le1
            if (r3 != 0) goto Lc1
            androidx.recyclerview.widget.RecyclerView$LayoutManager r7 = r7.getLayoutManager()
            kotlin.jvm.internal.o.e(r7, r1)
            r3 = r7
            androidx.recyclerview.widget.LinearLayoutManager r3 = (androidx.recyclerview.widget.LinearLayoutManager) r3
        Lc1:
            if (r9 <= 0) goto Lc8
            int r7 = r3.y()
            goto Lcc
        Lc8:
            int r7 = r3.w()
        Lcc:
            int r8 = r6.f366006e
            if (r8 == r7) goto Le8
            r6.f366006e = r7
            com.tencent.mm.plugin.finder.presenter.contract.CommentDrawerContract$NPresenter r8 = r2.f366020d
            boolean r9 = r8.C(r7)
            if (r9 == 0) goto Le8
            r8.d(r7)
            r2.t()
            goto Le8
        Le1:
            int r7 = r6.f366006e
            r8 = -1
            if (r7 == r8) goto Le8
            r6.f366006e = r8
        Le8:
            java.lang.String r7 = "com/tencent/mm/plugin/finder/view/builder/FinderTimelineDrawerBuilder$onBuildDrawerBody$3"
            java.lang.String r8 = "androidx/recyclerview/widget/RecyclerView$OnScrollListener"
            java.lang.String r9 = "onScrolled"
            java.lang.String r0 = "(Landroidx/recyclerview/widget/RecyclerView;II)V"
            ie0.a.h(r6, r7, r8, r9, r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: tn2.h.onScrolled(androidx.recyclerview.widget.RecyclerView, int, int):void");
    }
}
