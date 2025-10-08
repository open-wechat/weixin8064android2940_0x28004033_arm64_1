package cl1;

import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.t2;
import java.util.ArrayList;

/* loaded from: classes6.dex */
public final class a extends t2 {
    public a(m mVar) {
    }

    public final void a(RecyclerView recyclerView) {
        kotlin.jvm.internal.o.g(recyclerView, "recyclerView");
        b(recyclerView);
    }

    /* JADX WARN: Removed duplicated region for block: B:87:0x0070  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void b(androidx.recyclerview.widget.RecyclerView r13) {
        /*
            r12 = this;
            androidx.recyclerview.widget.c2 r0 = r13.getAdapter()
            boolean r1 = r0 instanceof cl1.c
            r2 = 0
            if (r1 == 0) goto Lc
            cl1.c r0 = (cl1.c) r0
            goto Ld
        Lc:
            r0 = r2
        Ld:
            if (r0 != 0) goto L10
            return
        L10:
            tw4.g4 r0 = r0.f24616d
            if (r0 != 0) goto L15
            return
        L15:
            int r1 = r13.getChildCount()
            if (r1 > 0) goto L1c
            return
        L1c:
            r3 = 0
            r4 = r3
        L1e:
            if (r4 >= r1) goto L7b
            android.view.View r5 = r13.getChildAt(r4)
            if (r5 != 0) goto L27
            goto L78
        L27:
            int r6 = r13.t0(r5)
            r7 = -1
            if (r6 == r7) goto L78
            android.view.MenuItem r6 = r0.getItem(r6)
            boolean r7 = r6 instanceof tw4.h4
            if (r7 == 0) goto L39
            tw4.h4 r6 = (tw4.h4) r6
            goto L3a
        L39:
            r6 = r2
        L3a:
            if (r6 != 0) goto L3d
            goto L78
        L3d:
            tw4.v4 r7 = r6.G
            android.graphics.Rect r8 = new android.graphics.Rect
            r8.<init>()
            boolean r9 = r5.getGlobalVisibleRect(r8)
            android.graphics.Rect r10 = new android.graphics.Rect
            r10.<init>()
            boolean r11 = r13.getGlobalVisibleRect(r10)
            if (r9 == 0) goto L70
            if (r11 != 0) goto L56
            goto L70
        L56:
            android.graphics.Rect r9 = new android.graphics.Rect
            r9.<init>()
            boolean r8 = r9.setIntersect(r8, r10)
            if (r8 != 0) goto L62
            goto L70
        L62:
            int r8 = r9.height()
            int r9 = r5.getHeight()
            int r9 = r9 / 2
            if (r8 < r9) goto L70
            r8 = 1
            goto L71
        L70:
            r8 = r3
        L71:
            if (r8 == 0) goto L78
            if (r7 == 0) goto L78
            r7.a(r6, r5)
        L78:
            int r4 = r4 + 1
            goto L1e
        L7b:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: cl1.a.b(androidx.recyclerview.widget.RecyclerView):void");
    }

    @Override // androidx.recyclerview.widget.t2
    public void onScrollStateChanged(RecyclerView recyclerView, int i16) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(recyclerView);
        arrayList.add(Integer.valueOf(i16));
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/brandservice/ui/util/BizCustomBottomSheet$MenuItemExposeHelper", "androidx/recyclerview/widget/RecyclerView$OnScrollListener", "onScrollStateChanged", "(Landroidx/recyclerview/widget/RecyclerView;I)V", this, array);
        kotlin.jvm.internal.o.g(recyclerView, "recyclerView");
        b(recyclerView);
        ie0.a.h(this, "com/tencent/mm/plugin/brandservice/ui/util/BizCustomBottomSheet$MenuItemExposeHelper", "androidx/recyclerview/widget/RecyclerView$OnScrollListener", "onScrollStateChanged", "(Landroidx/recyclerview/widget/RecyclerView;I)V");
    }

    @Override // androidx.recyclerview.widget.t2
    public void onScrolled(RecyclerView recyclerView, int i16, int i17) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(recyclerView);
        arrayList.add(Integer.valueOf(i16));
        arrayList.add(Integer.valueOf(i17));
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/brandservice/ui/util/BizCustomBottomSheet$MenuItemExposeHelper", "androidx/recyclerview/widget/RecyclerView$OnScrollListener", "onScrolled", "(Landroidx/recyclerview/widget/RecyclerView;II)V", this, array);
        kotlin.jvm.internal.o.g(recyclerView, "recyclerView");
        b(recyclerView);
        ie0.a.h(this, "com/tencent/mm/plugin/brandservice/ui/util/BizCustomBottomSheet$MenuItemExposeHelper", "androidx/recyclerview/widget/RecyclerView$OnScrollListener", "onScrolled", "(Landroidx/recyclerview/widget/RecyclerView;II)V");
    }
}
