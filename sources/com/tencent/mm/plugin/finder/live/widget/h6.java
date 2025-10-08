package com.tencent.mm.plugin.finder.live.widget;

import android.view.MotionEvent;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public final class h6 implements androidx.recyclerview.widget.s2 {

    /* renamed from: d */
    public final /* synthetic */ v6 f111963d;

    public h6(v6 v6Var) {
        this.f111963d = v6Var;
    }

    @Override // androidx.recyclerview.widget.s2
    public void a(RecyclerView p06, MotionEvent p16) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(p06);
        arrayList.add(p16);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/widget/FinderLiveAnchorMusicSingSongContentWidget$initView$3$1", "androidx/recyclerview/widget/RecyclerView$OnItemTouchListener", "onTouchEvent", "(Landroidx/recyclerview/widget/RecyclerView;Landroid/view/MotionEvent;)V", this, array);
        kotlin.jvm.internal.o.g(p06, "p0");
        kotlin.jvm.internal.o.g(p16, "p1");
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/widget/FinderLiveAnchorMusicSingSongContentWidget$initView$3$1", "androidx/recyclerview/widget/RecyclerView$OnItemTouchListener", "onTouchEvent", "(Landroidx/recyclerview/widget/RecyclerView;Landroid/view/MotionEvent;)V");
    }

    @Override // androidx.recyclerview.widget.s2
    public boolean b(RecyclerView rv5, MotionEvent motionEvent) {
        kotlin.jvm.internal.o.g(rv5, "rv");
        kotlin.jvm.internal.o.g(motionEvent, "motionEvent");
        v6 v6Var = this.f111963d;
        v6Var.f113402u1[0] = (int) motionEvent.getRawX();
        v6Var.f113402u1[1] = (int) motionEvent.getRawY();
        return false;
    }

    @Override // androidx.recyclerview.widget.s2
    public void c(boolean z16) {
    }
}
