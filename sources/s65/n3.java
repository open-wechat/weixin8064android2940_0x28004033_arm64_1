package s65;

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.view.RecyclerHorizontalViewPager;
import java.util.ArrayList;

/* loaded from: classes2.dex */
public final class n3 extends androidx.recyclerview.widget.t2 {

    /* renamed from: d */
    public int f352564d = -1;

    /* renamed from: e */
    public final Rect f352565e = new Rect();

    /* renamed from: f */
    public final Rect f352566f = new Rect();

    /* renamed from: g */
    public final /* synthetic */ RecyclerHorizontalViewPager f352567g;

    public n3(RecyclerHorizontalViewPager recyclerHorizontalViewPager) {
        this.f352567g = recyclerHorizontalViewPager;
    }

    @Override // androidx.recyclerview.widget.t2
    public void onScrollStateChanged(RecyclerView recyclerView, int i16) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(recyclerView);
        arrayList.add(Integer.valueOf(i16));
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/view/RecyclerHorizontalViewPager$setAdapter$1", "androidx/recyclerview/widget/RecyclerView$OnScrollListener", "onScrollStateChanged", "(Landroidx/recyclerview/widget/RecyclerView;I)V", this, array);
        ie0.a.h(this, "com/tencent/mm/view/RecyclerHorizontalViewPager$setAdapter$1", "androidx/recyclerview/widget/RecyclerView$OnScrollListener", "onScrollStateChanged", "(Landroidx/recyclerview/widget/RecyclerView;I)V");
    }

    @Override // androidx.recyclerview.widget.t2
    public void onScrolled(RecyclerView recyclerView, int i16, int i17) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(recyclerView);
        arrayList.add(Integer.valueOf(i16));
        arrayList.add(Integer.valueOf(i17));
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/view/RecyclerHorizontalViewPager$setAdapter$1", "androidx/recyclerview/widget/RecyclerView$OnScrollListener", "onScrolled", "(Landroidx/recyclerview/widget/RecyclerView;II)V", this, array);
        kotlin.jvm.internal.o.g(recyclerView, "recyclerView");
        RecyclerHorizontalViewPager recyclerHorizontalViewPager = this.f352567g;
        RecyclerView.LayoutManager layoutManager = recyclerHorizontalViewPager.getLayoutManager();
        kotlin.jvm.internal.o.e(layoutManager, "null cannot be cast to non-null type androidx.recyclerview.widget.LinearLayoutManager");
        int iW = ((LinearLayoutManager) layoutManager).w();
        RecyclerView.LayoutManager layoutManager2 = recyclerHorizontalViewPager.getLayoutManager();
        kotlin.jvm.internal.o.e(layoutManager2, "null cannot be cast to non-null type androidx.recyclerview.widget.LinearLayoutManager");
        int iY = ((LinearLayoutManager) layoutManager2).y();
        androidx.recyclerview.widget.h3 h3VarO0 = recyclerView.o0(iW);
        View view = h3VarO0 != null ? h3VarO0.itemView : null;
        androidx.recyclerview.widget.h3 h3VarO02 = recyclerView.o0(iY);
        View view2 = h3VarO02 != null ? h3VarO02.itemView : null;
        Rect rect = this.f352565e;
        if (view != null) {
            view.getLocalVisibleRect(rect);
        }
        Rect rect2 = this.f352566f;
        if (view2 != null) {
            view2.getLocalVisibleRect(rect2);
        }
        if (rect.width() <= rect2.width()) {
            iW = iY;
        }
        if (iW != this.f352564d && iW != -1) {
            recyclerHorizontalViewPager.post(new m3(recyclerHorizontalViewPager, iW));
            this.f352564d = iW;
        }
        ie0.a.h(this, "com/tencent/mm/view/RecyclerHorizontalViewPager$setAdapter$1", "androidx/recyclerview/widget/RecyclerView$OnScrollListener", "onScrolled", "(Landroidx/recyclerview/widget/RecyclerView;II)V");
    }
}
