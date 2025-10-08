package rt2;

import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.t2;
import com.tencent.mm.plugin.gallery.view.TouchableGalleryScrollBar;
import java.util.ArrayList;

/* loaded from: classes10.dex */
public final class w extends t2 {

    /* renamed from: d */
    public final /* synthetic */ h0 f349538d;

    public w(h0 h0Var) {
        this.f349538d = h0Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x008a  */
    @Override // androidx.recyclerview.widget.t2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onScrollStateChanged(androidx.recyclerview.widget.RecyclerView r7, int r8) {
        /*
            r6 = this;
            java.lang.String r0 = "com/tencent/mm/plugin/gallery/ui/uic/AlbumScrollBarUIC$handleScrollBarFollowGalleryScroll$1$1"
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
            rt2.h0 r7 = r6.f349538d
            java.lang.String r0 = r7.f349442f
            tt2.d r0 = r7.O3()
            r0.getF130265e()
            r7.M3()
            if (r8 != 0) goto L64
            tt2.d r8 = r7.O3()
            com.tencent.mm.ui.s2 r8 = r8.getF130265e()
            com.tencent.mm.ui.s2 r0 = com.tencent.mm.ui.s2.FULL_SCREEN_FOCUS
            if (r8 != r0) goto L52
            oh5.g r8 = r7.f349453t
            oh5.n r8 = (oh5.n) r8
            java.lang.Object r8 = r8.getValue()
            java.lang.Number r8 = (java.lang.Number) r8
            long r0 = r8.longValue()
            goto L60
        L52:
            oh5.g r8 = r7.f349452s
            oh5.n r8 = (oh5.n) r8
            java.lang.Object r8 = r8.getValue()
            java.lang.Number r8 = (java.lang.Number) r8
            long r0 = r8.longValue()
        L60:
            r7.R3(r0)
            goto L90
        L64:
            boolean r8 = r7.f349458y
            if (r8 != 0) goto L8a
            st2.t r8 = r7.Q3()
            androidx.recyclerview.widget.RecyclerView r0 = r8.f358927a
            int r0 = r0.computeVerticalScrollRange()
            float r0 = (float) r0
            androidx.recyclerview.widget.RecyclerView r1 = r8.f358927a
            int r1 = r1.getHeight()
            int r2 = r8.f358931e
            int r1 = r1 - r2
            int r8 = r8.f358932f
            int r1 = r1 - r8
            float r8 = (float) r1
            float r0 = r0 / r8
            int r8 = r7.f349445i
            float r8 = (float) r8
            int r8 = (r0 > r8 ? 1 : (r0 == r8 ? 0 : -1))
            if (r8 < 0) goto L8a
            r8 = 1
            goto L8b
        L8a:
            r8 = 0
        L8b:
            if (r8 == 0) goto L90
            r7.S3()
        L90:
            java.lang.String r7 = "com/tencent/mm/plugin/gallery/ui/uic/AlbumScrollBarUIC$handleScrollBarFollowGalleryScroll$1$1"
            java.lang.String r8 = "androidx/recyclerview/widget/RecyclerView$OnScrollListener"
            java.lang.String r0 = "onScrollStateChanged"
            java.lang.String r1 = "(Landroidx/recyclerview/widget/RecyclerView;I)V"
            ie0.a.h(r6, r7, r8, r0, r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: rt2.w.onScrollStateChanged(androidx.recyclerview.widget.RecyclerView, int):void");
    }

    @Override // androidx.recyclerview.widget.t2
    public void onScrolled(RecyclerView recyclerView, int i16, int i17) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(recyclerView);
        arrayList.add(Integer.valueOf(i16));
        arrayList.add(Integer.valueOf(i17));
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/gallery/ui/uic/AlbumScrollBarUIC$handleScrollBarFollowGalleryScroll$1$1", "androidx/recyclerview/widget/RecyclerView$OnScrollListener", "onScrolled", "(Landroidx/recyclerview/widget/RecyclerView;II)V", this, array);
        kotlin.jvm.internal.o.g(recyclerView, "recyclerView");
        h0 h0Var = this.f349538d;
        if (h0Var.f349443g) {
            ie0.a.h(this, "com/tencent/mm/plugin/gallery/ui/uic/AlbumScrollBarUIC$handleScrollBarFollowGalleryScroll$1$1", "androidx/recyclerview/widget/RecyclerView$OnScrollListener", "onScrolled", "(Landroidx/recyclerview/widget/RecyclerView;II)V");
            return;
        }
        st2.t tVarQ3 = h0Var.Q3();
        int iB = tVarQ3.b();
        TouchableGalleryScrollBar touchableGalleryScrollBar = (TouchableGalleryScrollBar) tVarQ3.f358928b;
        h0Var.P3().setTranslationY(tVarQ3.a(touchableGalleryScrollBar.c(iB, touchableGalleryScrollBar.f130265e)));
        ie0.a.h(this, "com/tencent/mm/plugin/gallery/ui/uic/AlbumScrollBarUIC$handleScrollBarFollowGalleryScroll$1$1", "androidx/recyclerview/widget/RecyclerView$OnScrollListener", "onScrolled", "(Landroidx/recyclerview/widget/RecyclerView;II)V");
    }
}
