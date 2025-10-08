package com.tencent.mm.plugin.finder.live.viewmodel;

import android.view.MotionEvent;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class e9 implements androidx.recyclerview.widget.s2 {

    /* renamed from: d */
    public final /* synthetic */ o9 f110636d;

    public e9(o9 o9Var) {
        this.f110636d = o9Var;
    }

    @Override // androidx.recyclerview.widget.s2
    public void a(RecyclerView p06, MotionEvent p16) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(p06);
        arrayList.add(p16);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/viewmodel/FinderLiveVisitorRoleUIC$onCreate$2$1", "androidx/recyclerview/widget/RecyclerView$OnItemTouchListener", "onTouchEvent", "(Landroidx/recyclerview/widget/RecyclerView;Landroid/view/MotionEvent;)V", this, array);
        kotlin.jvm.internal.o.g(p06, "p0");
        kotlin.jvm.internal.o.g(p16, "p1");
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/viewmodel/FinderLiveVisitorRoleUIC$onCreate$2$1", "androidx/recyclerview/widget/RecyclerView$OnItemTouchListener", "onTouchEvent", "(Landroidx/recyclerview/widget/RecyclerView;Landroid/view/MotionEvent;)V");
    }

    @Override // androidx.recyclerview.widget.s2
    public boolean b(RecyclerView recyclerView, MotionEvent motionEvent) {
        kotlin.jvm.internal.o.g(recyclerView, "recyclerView");
        kotlin.jvm.internal.o.g(motionEvent, "motionEvent");
        o9 o9Var = this.f110636d;
        o9Var.f110854o[0] = (int) motionEvent.getRawX();
        o9Var.f110854o[1] = (int) motionEvent.getRawY();
        return false;
    }

    @Override // androidx.recyclerview.widget.s2
    public void c(boolean z16) {
    }
}
