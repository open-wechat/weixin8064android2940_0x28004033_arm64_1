package com.tencent.mm.plugin.sns.ui.wsfold;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.t2;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.ui.component.UIComponent;
import java.util.ArrayList;
import java.util.HashSet;

/* loaded from: classes4.dex */
public final class b1 extends t2 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ e1 f161484d;

    public b1(e1 e1Var) {
        this.f161484d = e1Var;
    }

    @Override // androidx.recyclerview.widget.t2
    public void onScrollStateChanged(RecyclerView recyclerView, int i16) {
        SnsMethodCalculate.markStartTimeMs("onScrollStateChanged", "com.tencent.mm.plugin.sns.ui.wsfold.SnsWsFoldMainUIC$setupRecyclerView$1");
        ArrayList arrayList = new ArrayList();
        arrayList.add(recyclerView);
        arrayList.add(Integer.valueOf(i16));
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/sns/ui/wsfold/SnsWsFoldMainUIC$setupRecyclerView$1", "androidx/recyclerview/widget/RecyclerView$OnScrollListener", "onScrollStateChanged", "(Landroidx/recyclerview/widget/RecyclerView;I)V", this, array);
        kotlin.jvm.internal.o.g(recyclerView, "recyclerView");
        e1 e1Var = this.f161484d;
        AppCompatActivity activity = e1Var.getActivity();
        kotlin.jvm.internal.o.e(activity, "null cannot be cast to non-null type com.tencent.mm.plugin.sns.ui.wsfold.SnsWsFoldDetailUIV3");
        SnsMethodCalculate.markStartTimeMs("getUIComponents", "com.tencent.mm.plugin.sns.ui.wsfold.SnsWsFoldDetailUIV3");
        HashSet<UIComponent> uiComponents = ((SnsWsFoldDetailUIV3) activity).getUiComponents();
        SnsMethodCalculate.markEndTimeMs("getUIComponents", "com.tencent.mm.plugin.sns.ui.wsfold.SnsWsFoldDetailUIV3");
        for (UIComponent uIComponent : uiComponents) {
            if (uIComponent instanceof a) {
                ((a) uIComponent).B3(recyclerView, e1Var.getVisibleItemView(), i16);
            }
        }
        ie0.a.h(this, "com/tencent/mm/plugin/sns/ui/wsfold/SnsWsFoldMainUIC$setupRecyclerView$1", "androidx/recyclerview/widget/RecyclerView$OnScrollListener", "onScrollStateChanged", "(Landroidx/recyclerview/widget/RecyclerView;I)V");
        SnsMethodCalculate.markEndTimeMs("onScrollStateChanged", "com.tencent.mm.plugin.sns.ui.wsfold.SnsWsFoldMainUIC$setupRecyclerView$1");
    }

    @Override // androidx.recyclerview.widget.t2
    public void onScrolled(RecyclerView recyclerView, int i16, int i17) {
        SnsMethodCalculate.markStartTimeMs("onScrolled", "com.tencent.mm.plugin.sns.ui.wsfold.SnsWsFoldMainUIC$setupRecyclerView$1");
        ArrayList arrayList = new ArrayList();
        arrayList.add(recyclerView);
        arrayList.add(Integer.valueOf(i16));
        arrayList.add(Integer.valueOf(i17));
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/sns/ui/wsfold/SnsWsFoldMainUIC$setupRecyclerView$1", "androidx/recyclerview/widget/RecyclerView$OnScrollListener", "onScrolled", "(Landroidx/recyclerview/widget/RecyclerView;II)V", this, array);
        kotlin.jvm.internal.o.g(recyclerView, "recyclerView");
        AppCompatActivity activity = this.f161484d.getActivity();
        kotlin.jvm.internal.o.e(activity, "null cannot be cast to non-null type com.tencent.mm.plugin.sns.ui.wsfold.SnsWsFoldDetailUIV3");
        SnsMethodCalculate.markStartTimeMs("getUIComponents", "com.tencent.mm.plugin.sns.ui.wsfold.SnsWsFoldDetailUIV3");
        HashSet<UIComponent> uiComponents = ((SnsWsFoldDetailUIV3) activity).getUiComponents();
        SnsMethodCalculate.markEndTimeMs("getUIComponents", "com.tencent.mm.plugin.sns.ui.wsfold.SnsWsFoldDetailUIV3");
        for (UIComponent uIComponent : uiComponents) {
            if (uIComponent instanceof a) {
                ((a) uIComponent).getClass();
                SnsMethodCalculate.markStartTimeMs("onScrolled", "com.tencent.mm.plugin.sns.ui.wsfold.BaseSnsWsFoldUIC");
                SnsMethodCalculate.markEndTimeMs("onScrolled", "com.tencent.mm.plugin.sns.ui.wsfold.BaseSnsWsFoldUIC");
            }
        }
        ie0.a.h(this, "com/tencent/mm/plugin/sns/ui/wsfold/SnsWsFoldMainUIC$setupRecyclerView$1", "androidx/recyclerview/widget/RecyclerView$OnScrollListener", "onScrolled", "(Landroidx/recyclerview/widget/RecyclerView;II)V");
        SnsMethodCalculate.markEndTimeMs("onScrolled", "com.tencent.mm.plugin.sns.ui.wsfold.SnsWsFoldMainUIC$setupRecyclerView$1");
    }
}
