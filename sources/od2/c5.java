package od2;

import android.view.View;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes3.dex */
public final class c5 extends androidx.recyclerview.widget.t2 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ f6 f318050d;

    public c5(f6 f6Var) {
        this.f318050d = f6Var;
    }

    @Override // androidx.recyclerview.widget.t2
    public void onScrollStateChanged(RecyclerView recyclerView, int i16) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(recyclerView);
        arrayList.add(Integer.valueOf(i16));
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/view/adapter/FinderLiveMemberLinearAdapter$1", "androidx/recyclerview/widget/RecyclerView$OnScrollListener", "onScrollStateChanged", "(Landroidx/recyclerview/widget/RecyclerView;I)V", this, array);
        kotlin.jvm.internal.o.g(recyclerView, "recyclerView");
        if (i16 == 0) {
            f6 f6Var = this.f318050d;
            f6Var.getClass();
            f6Var.f318139h.post(new e6(f6Var));
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/view/adapter/FinderLiveMemberLinearAdapter$1", "androidx/recyclerview/widget/RecyclerView$OnScrollListener", "onScrollStateChanged", "(Landroidx/recyclerview/widget/RecyclerView;I)V");
    }

    @Override // androidx.recyclerview.widget.t2
    public void onScrolled(RecyclerView recyclerView, int i16, int i17) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(recyclerView);
        arrayList.add(Integer.valueOf(i16));
        arrayList.add(Integer.valueOf(i17));
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/view/adapter/FinderLiveMemberLinearAdapter$1", "androidx/recyclerview/widget/RecyclerView$OnScrollListener", "onScrolled", "(Landroidx/recyclerview/widget/RecyclerView;II)V", this, array);
        kotlin.jvm.internal.o.g(recyclerView, "recyclerView");
        f6 f6Var = this.f318050d;
        int i18 = f6Var.E;
        if (i18 > 0 && i18 < Integer.MAX_VALUE) {
            RecyclerView.LayoutManager layoutManager = recyclerView.getLayoutManager();
            kotlin.jvm.internal.o.e(layoutManager, "null cannot be cast to non-null type androidx.recyclerview.widget.LinearLayoutManager");
            LinearLayoutManager linearLayoutManager = (LinearLayoutManager) layoutManager;
            int iY = linearLayoutManager.y();
            Object tag = f6Var.G.getTag();
            boolean zB = kotlin.jvm.internal.o.b(tag instanceof Boolean ? (Boolean) tag : null, Boolean.TRUE);
            md2.k4 k4Var = md2.k4.f304092a;
            String str = "onScrolled lastVisiblePos:" + iY + ",selfItemPosition:" + f6Var.E + ",haveAttachStickView:" + zB;
            String str2 = f6Var.f318143o;
            k4Var.M2(str2, str);
            int i19 = f6Var.E;
            if (iY < i19 && zB) {
                View view = f6Var.f318138g;
                ArrayList arrayList2 = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList2.add(0);
                Collections.reverse(arrayList2);
                ie0.a.d(view, arrayList2.toArray(), "com/tencent/mm/plugin/finder/live/view/adapter/FinderLiveMemberLinearAdapter", "onRecyclerViewScrollLogic", "(Landroidx/recyclerview/widget/RecyclerView;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view.setVisibility(((Integer) arrayList2.get(0)).intValue());
                ie0.a.f(view, "com/tencent/mm/plugin/finder/live/view/adapter/FinderLiveMemberLinearAdapter", "onRecyclerViewScrollLogic", "(Landroidx/recyclerview/widget/RecyclerView;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            } else if (iY > i19) {
                View view2 = f6Var.f318138g;
                ArrayList arrayList3 = new ArrayList();
                ThreadLocal threadLocal2 = je0.c.f279565a;
                arrayList3.add(4);
                Collections.reverse(arrayList3);
                ie0.a.d(view2, arrayList3.toArray(), "com/tencent/mm/plugin/finder/live/view/adapter/FinderLiveMemberLinearAdapter", "onRecyclerViewScrollLogic", "(Landroidx/recyclerview/widget/RecyclerView;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view2.setVisibility(((Integer) arrayList3.get(0)).intValue());
                ie0.a.f(view2, "com/tencent/mm/plugin/finder/live/view/adapter/FinderLiveMemberLinearAdapter", "onRecyclerViewScrollLogic", "(Landroidx/recyclerview/widget/RecyclerView;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            } else {
                int[] iArr = f6Var.f318134J;
                iArr[1] = 0;
                View viewFindViewByPosition = linearLayoutManager.findViewByPosition(iY);
                if (viewFindViewByPosition != null) {
                    viewFindViewByPosition.getLocationOnScreen(iArr);
                }
                StringBuilder sb6 = new StringBuilder("onScrolled lastVisibleViewY:");
                sb6.append(iArr[1]);
                sb6.append(",stickViewY:");
                int i26 = f6Var.H;
                sb6.append(i26);
                k4Var.M2(str2, sb6.toString());
                if (iArr[1] <= i26 || !zB) {
                    View view3 = f6Var.f318138g;
                    ArrayList arrayList4 = new ArrayList();
                    ThreadLocal threadLocal3 = je0.c.f279565a;
                    arrayList4.add(4);
                    Collections.reverse(arrayList4);
                    ie0.a.d(view3, arrayList4.toArray(), "com/tencent/mm/plugin/finder/live/view/adapter/FinderLiveMemberLinearAdapter", "onRecyclerViewScrollLogic", "(Landroidx/recyclerview/widget/RecyclerView;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    view3.setVisibility(((Integer) arrayList4.get(0)).intValue());
                    ie0.a.f(view3, "com/tencent/mm/plugin/finder/live/view/adapter/FinderLiveMemberLinearAdapter", "onRecyclerViewScrollLogic", "(Landroidx/recyclerview/widget/RecyclerView;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                } else {
                    View view4 = f6Var.f318138g;
                    ArrayList arrayList5 = new ArrayList();
                    ThreadLocal threadLocal4 = je0.c.f279565a;
                    arrayList5.add(0);
                    Collections.reverse(arrayList5);
                    ie0.a.d(view4, arrayList5.toArray(), "com/tencent/mm/plugin/finder/live/view/adapter/FinderLiveMemberLinearAdapter", "onRecyclerViewScrollLogic", "(Landroidx/recyclerview/widget/RecyclerView;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    view4.setVisibility(((Integer) arrayList5.get(0)).intValue());
                    ie0.a.f(view4, "com/tencent/mm/plugin/finder/live/view/adapter/FinderLiveMemberLinearAdapter", "onRecyclerViewScrollLogic", "(Landroidx/recyclerview/widget/RecyclerView;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                }
            }
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/view/adapter/FinderLiveMemberLinearAdapter$1", "androidx/recyclerview/widget/RecyclerView$OnScrollListener", "onScrolled", "(Landroidx/recyclerview/widget/RecyclerView;II)V");
    }
}
