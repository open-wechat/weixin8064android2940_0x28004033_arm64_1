package ux1;

import androidx.recyclerview.widget.RecyclerView;
import java.lang.ref.WeakReference;

/* loaded from: classes14.dex */
public final class z implements ie0.d {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ b0 f376809a;

    public z(b0 b0Var) {
        this.f376809a = b0Var;
    }

    @Override // ie0.d
    public void a(String str, String str2, String str3, Object obj, Object obj2) {
    }

    @Override // ie0.d
    public void b(String str, String str2, String str3, Object obj, Object[] objArr) {
        b0 b0Var = this.f376809a;
        b0Var.getClass();
        boolean z16 = false;
        if (!kotlin.jvm.internal.o.b("com/tencent/mm/plugin/finder/feed/FinderTimelineMachineViewCallback$SpacesItemDecoration", str) && !kotlin.jvm.internal.o.b("com/tencent/mm/plugin/finder/search/FinderMixSearchViewCallback$SpacesItemDecoration", str) && str != null && !wk5.i0.w(str, "com/tencent/mm/plugin/finder/storage/FinderStaggeredConfig$getItemDecoration$", false)) {
            z16 = true;
        }
        if (!z16 && kotlin.jvm.internal.o.b(str2, "getItemOffsets") && kotlin.jvm.internal.o.b(str3, "(Landroid/graphics/Rect;Landroid/view/View;Landroidx/recyclerview/widget/RecyclerView;Landroidx/recyclerview/widget/RecyclerView$State;)V") && objArr != null && objArr.length >= 4) {
            WeakReference weakReference = b0Var.f376698a;
            if ((weakReference != null ? (RecyclerView) weakReference.get() : null) == null) {
                Object obj2 = objArr[2];
                kotlin.jvm.internal.o.e(obj2, "null cannot be cast to non-null type androidx.recyclerview.widget.RecyclerView");
                RecyclerView recyclerView = (RecyclerView) obj2;
                recyclerView.f(b0Var.f376701d);
                b0Var.f376698a = new WeakReference(recyclerView);
            }
        }
    }
}
