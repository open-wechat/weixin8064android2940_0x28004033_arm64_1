package rt2;

import android.view.MotionEvent;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.s2;
import java.util.ArrayList;

/* loaded from: classes7.dex */
public final class x implements s2 {

    /* renamed from: d */
    public final /* synthetic */ h0 f349540d;

    public x(h0 h0Var) {
        this.f349540d = h0Var;
    }

    @Override // androidx.recyclerview.widget.s2
    public void a(RecyclerView rv5, MotionEvent e16) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(rv5);
        arrayList.add(e16);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/gallery/ui/uic/AlbumScrollBarUIC$handleScrollBarFollowGalleryScroll$2", "androidx/recyclerview/widget/RecyclerView$OnItemTouchListener", "onTouchEvent", "(Landroidx/recyclerview/widget/RecyclerView;Landroid/view/MotionEvent;)V", this, array);
        kotlin.jvm.internal.o.g(rv5, "rv");
        kotlin.jvm.internal.o.g(e16, "e");
        ie0.a.h(this, "com/tencent/mm/plugin/gallery/ui/uic/AlbumScrollBarUIC$handleScrollBarFollowGalleryScroll$2", "androidx/recyclerview/widget/RecyclerView$OnItemTouchListener", "onTouchEvent", "(Landroidx/recyclerview/widget/RecyclerView;Landroid/view/MotionEvent;)V");
    }

    @Override // androidx.recyclerview.widget.s2
    public boolean b(RecyclerView rv5, MotionEvent e16) {
        kotlin.jvm.internal.o.g(rv5, "rv");
        kotlin.jvm.internal.o.g(e16, "e");
        return this.f349540d.f349443g;
    }

    @Override // androidx.recyclerview.widget.s2
    public void c(boolean z16) {
    }
}
