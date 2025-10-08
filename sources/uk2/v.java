package uk2;

import android.view.MotionEvent;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public final class v implements androidx.recyclerview.widget.s2 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ h1 f373864d;

    public v(h1 h1Var) {
        this.f373864d = h1Var;
    }

    @Override // androidx.recyclerview.widget.s2
    public void a(RecyclerView p06, MotionEvent p16) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(p06);
        arrayList.add(p16);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/shopping/FinderLiveShoppingListInternal$initListener$1", "androidx/recyclerview/widget/RecyclerView$OnItemTouchListener", "onTouchEvent", "(Landroidx/recyclerview/widget/RecyclerView;Landroid/view/MotionEvent;)V", this, array);
        kotlin.jvm.internal.o.g(p06, "p0");
        kotlin.jvm.internal.o.g(p16, "p1");
        ie0.a.h(this, "com/tencent/mm/plugin/finder/shopping/FinderLiveShoppingListInternal$initListener$1", "androidx/recyclerview/widget/RecyclerView$OnItemTouchListener", "onTouchEvent", "(Landroidx/recyclerview/widget/RecyclerView;Landroid/view/MotionEvent;)V");
    }

    @Override // androidx.recyclerview.widget.s2
    public boolean b(RecyclerView rv5, MotionEvent motionEvent) {
        kotlin.jvm.internal.o.g(rv5, "rv");
        kotlin.jvm.internal.o.g(motionEvent, "motionEvent");
        h1 h1Var = this.f373864d;
        h1.b(h1Var)[0] = (int) motionEvent.getRawX();
        h1.b(h1Var)[1] = (int) motionEvent.getRawY();
        return false;
    }

    @Override // androidx.recyclerview.widget.s2
    public void c(boolean z16) {
    }
}
