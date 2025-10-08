package com.tencent.mm.plugin.taskbar.ui;

import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.t2;
import java.util.ArrayList;

/* loaded from: classes2.dex */
public class m1 extends t2 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ TaskBarView f162743d;

    public m1(TaskBarView taskBarView) {
        this.f162743d = taskBarView;
    }

    @Override // androidx.recyclerview.widget.t2
    public void onScrollStateChanged(RecyclerView recyclerView, int i16) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(recyclerView);
        arrayList.add(Integer.valueOf(i16));
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/taskbar/ui/TaskBarView$19", "androidx/recyclerview/widget/RecyclerView$OnScrollListener", "onScrollStateChanged", "(Landroidx/recyclerview/widget/RecyclerView;I)V", this, array);
        TaskBarView taskBarView = this.f162743d;
        if (i16 == 0) {
            if (taskBarView.U2) {
                taskBarView.U2 = false;
            } else {
                int i17 = taskBarView.T2;
                if (i17 == 1 || i17 == 2) {
                    taskBarView.getClass();
                }
            }
        }
        taskBarView.T2 = i16;
        ie0.a.h(this, "com/tencent/mm/plugin/taskbar/ui/TaskBarView$19", "androidx/recyclerview/widget/RecyclerView$OnScrollListener", "onScrollStateChanged", "(Landroidx/recyclerview/widget/RecyclerView;I)V");
    }

    @Override // androidx.recyclerview.widget.t2
    public void onScrolled(RecyclerView recyclerView, int i16, int i17) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(recyclerView);
        arrayList.add(Integer.valueOf(i16));
        arrayList.add(Integer.valueOf(i17));
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/taskbar/ui/TaskBarView$19", "androidx/recyclerview/widget/RecyclerView$OnScrollListener", "onScrolled", "(Landroidx/recyclerview/widget/RecyclerView;II)V", this, array);
        TaskBarView taskBarView = this.f162743d;
        if (taskBarView.f162620c2) {
            taskBarView.f162620c2 = false;
            if (taskBarView.f162619b2 != null) {
                taskBarView.getClass();
                int iW = 0 - taskBarView.f162619b2.w();
                if (iW >= 0 && iW < taskBarView.getChildCount()) {
                    taskBarView.scrollBy(0, taskBarView.getChildAt(iW).getTop());
                }
            }
        }
        ie0.a.h(this, "com/tencent/mm/plugin/taskbar/ui/TaskBarView$19", "androidx/recyclerview/widget/RecyclerView$OnScrollListener", "onScrolled", "(Landroidx/recyclerview/widget/RecyclerView;II)V");
    }
}
