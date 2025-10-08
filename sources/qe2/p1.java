package qe2;

import android.view.MotionEvent;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class p1 implements androidx.recyclerview.widget.s2 {

    /* renamed from: d */
    public final /* synthetic */ a2 f336230d;

    public p1(a2 a2Var) {
        this.f336230d = a2Var;
    }

    @Override // androidx.recyclerview.widget.s2
    public void a(RecyclerView p06, MotionEvent p16) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(p06);
        arrayList.add(p16);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/lottery/FinderLiveLotteryPanelWidget$initContent$2$2", "androidx/recyclerview/widget/RecyclerView$OnItemTouchListener", "onTouchEvent", "(Landroidx/recyclerview/widget/RecyclerView;Landroid/view/MotionEvent;)V", this, array);
        kotlin.jvm.internal.o.g(p06, "p0");
        kotlin.jvm.internal.o.g(p16, "p1");
        ie0.a.h(this, "com/tencent/mm/plugin/finder/lottery/FinderLiveLotteryPanelWidget$initContent$2$2", "androidx/recyclerview/widget/RecyclerView$OnItemTouchListener", "onTouchEvent", "(Landroidx/recyclerview/widget/RecyclerView;Landroid/view/MotionEvent;)V");
    }

    @Override // androidx.recyclerview.widget.s2
    public boolean b(RecyclerView rv5, MotionEvent motionEvent) {
        kotlin.jvm.internal.o.g(rv5, "rv");
        kotlin.jvm.internal.o.g(motionEvent, "motionEvent");
        a2 a2Var = this.f336230d;
        a2Var.f336086v[0] = (int) motionEvent.getRawX();
        a2Var.f336086v[1] = (int) motionEvent.getRawY();
        return false;
    }

    @Override // androidx.recyclerview.widget.s2
    public void c(boolean z16) {
    }
}
