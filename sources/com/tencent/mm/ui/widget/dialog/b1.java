package com.tencent.mm.ui.widget.dialog;

import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;

/* loaded from: classes6.dex */
public class b1 extends androidx.recyclerview.widget.t2 {

    /* renamed from: d */
    public final /* synthetic */ i1 f198349d;

    public b1(i1 i1Var, o0 o0Var) {
        this.f198349d = i1Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:44:0x001a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void a(androidx.recyclerview.widget.RecyclerView r7) {
        /*
            r6 = this;
            androidx.recyclerview.widget.RecyclerView$LayoutManager r7 = r7.getLayoutManager()
            boolean r0 = r7 instanceof androidx.recyclerview.widget.LinearLayoutManager
            if (r0 != 0) goto L9
            return
        L9:
            androidx.recyclerview.widget.LinearLayoutManager r7 = (androidx.recyclerview.widget.LinearLayoutManager) r7
            int r0 = r7.w()
            int r1 = r7.y()
        L13:
            if (r0 > r1) goto L83
            r2 = 0
            com.tencent.mm.ui.widget.dialog.i1 r3 = r6.f198349d
            if (r0 >= 0) goto L1c
        L1a:
            r4 = r2
            goto L58
        L1c:
            tw4.g4 r4 = r3.f198449J
            int r4 = r4.size()
            if (r0 >= r4) goto L31
            tw4.g4 r4 = r3.f198449J
            java.util.List r4 = r4.f367632d
            java.util.ArrayList r4 = (java.util.ArrayList) r4
            java.lang.Object r4 = r4.get(r0)
            tw4.h4 r4 = (tw4.h4) r4
            goto L58
        L31:
            tw4.g4 r4 = r3.K
            int r4 = r4.size()
            if (r4 <= 0) goto L1a
            tw4.g4 r4 = r3.f198449J
            int r4 = r4.size()
            tw4.g4 r5 = r3.K
            int r5 = r5.size()
            int r4 = r4 + r5
            if (r0 >= r4) goto L1a
            tw4.g4 r4 = r3.K
            tw4.g4 r5 = r3.f198449J
            int r5 = r5.size()
            int r5 = r0 - r5
            android.view.MenuItem r4 = r4.getItem(r5)
            tw4.h4 r4 = (tw4.h4) r4
        L58:
            if (r4 != 0) goto L75
            tw4.g4 r4 = r3.f198449J
            int r4 = r4.size()
            tw4.g4 r5 = r3.K
            int r5 = r5.size()
            int r4 = r4 + r5
            if (r0 != r4) goto L80
            tw4.v4 r3 = r3.f198454d2
            if (r3 == 0) goto L80
            android.view.View r4 = r7.findViewByPosition(r0)
            r3.a(r2, r4)
            goto L80
        L75:
            tw4.v4 r2 = r4.G
            if (r2 == 0) goto L80
            android.view.View r3 = r7.findViewByPosition(r0)
            r2.a(r4, r3)
        L80:
            int r0 = r0 + 1
            goto L13
        L83:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.ui.widget.dialog.b1.a(androidx.recyclerview.widget.RecyclerView):void");
    }

    @Override // androidx.recyclerview.widget.t2
    public void onScrollStateChanged(RecyclerView recyclerView, int i16) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(recyclerView);
        arrayList.add(Integer.valueOf(i16));
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/ui/widget/dialog/MMBottomSheet$MenuItemVisibleHelper", "androidx/recyclerview/widget/RecyclerView$OnScrollListener", "onScrollStateChanged", "(Landroidx/recyclerview/widget/RecyclerView;I)V", this, array);
        a(recyclerView);
        ie0.a.h(this, "com/tencent/mm/ui/widget/dialog/MMBottomSheet$MenuItemVisibleHelper", "androidx/recyclerview/widget/RecyclerView$OnScrollListener", "onScrollStateChanged", "(Landroidx/recyclerview/widget/RecyclerView;I)V");
    }

    @Override // androidx.recyclerview.widget.t2
    public void onScrolled(RecyclerView recyclerView, int i16, int i17) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(recyclerView);
        arrayList.add(Integer.valueOf(i16));
        arrayList.add(Integer.valueOf(i17));
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/ui/widget/dialog/MMBottomSheet$MenuItemVisibleHelper", "androidx/recyclerview/widget/RecyclerView$OnScrollListener", "onScrolled", "(Landroidx/recyclerview/widget/RecyclerView;II)V", this, array);
        a(recyclerView);
        ie0.a.h(this, "com/tencent/mm/ui/widget/dialog/MMBottomSheet$MenuItemVisibleHelper", "androidx/recyclerview/widget/RecyclerView$OnScrollListener", "onScrolled", "(Landroidx/recyclerview/widget/RecyclerView;II)V");
    }
}
