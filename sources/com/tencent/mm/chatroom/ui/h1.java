package com.tencent.mm.chatroom.ui;

import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;

/* loaded from: classes12.dex */
public class h1 extends androidx.recyclerview.widget.t2 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ DayPickerView f61268d;

    public h1(DayPickerView dayPickerView) {
        this.f61268d = dayPickerView;
    }

    @Override // androidx.recyclerview.widget.t2
    public void onScrollStateChanged(RecyclerView recyclerView, int i16) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(recyclerView);
        arrayList.add(Integer.valueOf(i16));
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/chatroom/ui/DayPickerView$1", "androidx/recyclerview/widget/RecyclerView$OnScrollListener", "onScrollStateChanged", "(Landroidx/recyclerview/widget/RecyclerView;I)V", this, array);
        ie0.a.h(this, "com/tencent/mm/chatroom/ui/DayPickerView$1", "androidx/recyclerview/widget/RecyclerView$OnScrollListener", "onScrollStateChanged", "(Landroidx/recyclerview/widget/RecyclerView;I)V");
    }

    @Override // androidx.recyclerview.widget.t2
    public void onScrolled(RecyclerView recyclerView, int i16, int i17) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(recyclerView);
        arrayList.add(Integer.valueOf(i16));
        arrayList.add(Integer.valueOf(i17));
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/chatroom/ui/DayPickerView$1", "androidx/recyclerview/widget/RecyclerView$OnScrollListener", "onScrolled", "(Landroidx/recyclerview/widget/RecyclerView;II)V", this, array);
        if (((bc) recyclerView.getChildAt(0)) == null) {
            ie0.a.h(this, "com/tencent/mm/chatroom/ui/DayPickerView$1", "androidx/recyclerview/widget/RecyclerView$OnScrollListener", "onScrolled", "(Landroidx/recyclerview/widget/RecyclerView;II)V");
            return;
        }
        DayPickerView dayPickerView = this.f61268d;
        dayPickerView.getClass();
        dayPickerView.getClass();
        dayPickerView.getClass();
        i1 i1Var = dayPickerView.f60800a2;
        if (i1Var != null) {
            z9 z9Var = (z9) i1Var;
            z9Var.getClass();
            int i18 = SelectDateUI.f61018p;
            SelectDateUI selectDateUI = z9Var.f61655a;
            int[] iArrK6 = selectDateUI.K6();
            if (iArrK6 == null) {
                int[] nowDate = selectDateUI.f61019e.getNowDate();
                if (nowDate != null) {
                    selectDateUI.M6(nowDate[0], nowDate[1] + 1);
                    selectDateUI.f61025n.setVisibility(0);
                } else {
                    selectDateUI.f61025n.setVisibility(8);
                }
            } else if (iArrK6.length == 2) {
                selectDateUI.M6(iArrK6[0], iArrK6[1]);
                selectDateUI.f61025n.setVisibility(0);
            }
        }
        ie0.a.h(this, "com/tencent/mm/chatroom/ui/DayPickerView$1", "androidx/recyclerview/widget/RecyclerView$OnScrollListener", "onScrolled", "(Landroidx/recyclerview/widget/RecyclerView;II)V");
    }
}
