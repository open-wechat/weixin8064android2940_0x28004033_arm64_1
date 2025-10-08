package com.tencent.mm.plugin.sns.ui.improve.component;

import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.t2;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;

/* loaded from: classes4.dex */
public final class t1 extends t2 {

    /* renamed from: d */
    public final /* synthetic */ w1 f159098d;

    public t1(w1 w1Var) {
        this.f159098d = w1Var;
    }

    @Override // androidx.recyclerview.widget.t2
    public void onScrollStateChanged(RecyclerView recyclerView, int i16) {
        SnsMethodCalculate.markStartTimeMs("onScrollStateChanged", "com.tencent.mm.plugin.sns.ui.improve.component.OldVersionUIC$adExposeListener$1");
        ArrayList arrayList = new ArrayList();
        arrayList.add(recyclerView);
        arrayList.add(Integer.valueOf(i16));
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/sns/ui/improve/component/OldVersionUIC$adExposeListener$1", "androidx/recyclerview/widget/RecyclerView$OnScrollListener", "onScrollStateChanged", "(Landroidx/recyclerview/widget/RecyclerView;I)V", this, array);
        kotlin.jvm.internal.o.g(recyclerView, "recyclerView");
        SnsMethodCalculate.markStartTimeMs("access$getSnsAdStatistic$p", "com.tencent.mm.plugin.sns.ui.improve.component.OldVersionUIC");
        w1 w1Var = this.f159098d;
        mt3.a1 a1Var = w1Var.f159140d;
        SnsMethodCalculate.markEndTimeMs("access$getSnsAdStatistic$p", "com.tencent.mm.plugin.sns.ui.improve.component.OldVersionUIC");
        a1Var.f(true);
        SnsMethodCalculate.markStartTimeMs("access$getSnsAdStatistic$p", "com.tencent.mm.plugin.sns.ui.improve.component.OldVersionUIC");
        SnsMethodCalculate.markEndTimeMs("access$getSnsAdStatistic$p", "com.tencent.mm.plugin.sns.ui.improve.component.OldVersionUIC");
        w1Var.f159140d.u(i16 == 0);
        int iD = px1.l.d(recyclerView);
        m2.j("MicroMsg.OldVersionUIC", "onScrollStateChanged newState:" + i16 + " position:" + iD, null);
        SnsMethodCalculate.markStartTimeMs("access$getMaxItemIndex2$p", "com.tencent.mm.plugin.sns.ui.improve.component.OldVersionUIC");
        int i17 = w1Var.f159147n;
        SnsMethodCalculate.markEndTimeMs("access$getMaxItemIndex2$p", "com.tencent.mm.plugin.sns.ui.improve.component.OldVersionUIC");
        int iMax = Integer.max(i17, iD);
        SnsMethodCalculate.markStartTimeMs("access$setMaxItemIndex2$p", "com.tencent.mm.plugin.sns.ui.improve.component.OldVersionUIC");
        w1Var.f159147n = iMax;
        SnsMethodCalculate.markEndTimeMs("access$setMaxItemIndex2$p", "com.tencent.mm.plugin.sns.ui.improve.component.OldVersionUIC");
        SnsMethodCalculate.markStartTimeMs("access$setMaxItemIndex$p", "com.tencent.mm.plugin.sns.ui.improve.component.OldVersionUIC");
        w1Var.f159146m = iD;
        SnsMethodCalculate.markEndTimeMs("access$setMaxItemIndex$p", "com.tencent.mm.plugin.sns.ui.improve.component.OldVersionUIC");
        ie0.a.h(this, "com/tencent/mm/plugin/sns/ui/improve/component/OldVersionUIC$adExposeListener$1", "androidx/recyclerview/widget/RecyclerView$OnScrollListener", "onScrollStateChanged", "(Landroidx/recyclerview/widget/RecyclerView;I)V");
        SnsMethodCalculate.markEndTimeMs("onScrollStateChanged", "com.tencent.mm.plugin.sns.ui.improve.component.OldVersionUIC$adExposeListener$1");
    }

    @Override // androidx.recyclerview.widget.t2
    public void onScrolled(RecyclerView recyclerView, int i16, int i17) {
        SnsMethodCalculate.markStartTimeMs("onScrolled", "com.tencent.mm.plugin.sns.ui.improve.component.OldVersionUIC$adExposeListener$1");
        ArrayList arrayList = new ArrayList();
        arrayList.add(recyclerView);
        arrayList.add(Integer.valueOf(i16));
        arrayList.add(Integer.valueOf(i17));
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/sns/ui/improve/component/OldVersionUIC$adExposeListener$1", "androidx/recyclerview/widget/RecyclerView$OnScrollListener", "onScrolled", "(Landroidx/recyclerview/widget/RecyclerView;II)V", this, array);
        kotlin.jvm.internal.o.g(recyclerView, "recyclerView");
        int iD = px1.l.d(recyclerView);
        SnsMethodCalculate.markStartTimeMs("access$getMaxItemIndex2$p", "com.tencent.mm.plugin.sns.ui.improve.component.OldVersionUIC");
        w1 w1Var = this.f159098d;
        int i18 = w1Var.f159147n;
        SnsMethodCalculate.markEndTimeMs("access$getMaxItemIndex2$p", "com.tencent.mm.plugin.sns.ui.improve.component.OldVersionUIC");
        int iMax = Integer.max(i18, iD);
        SnsMethodCalculate.markStartTimeMs("access$setMaxItemIndex2$p", "com.tencent.mm.plugin.sns.ui.improve.component.OldVersionUIC");
        w1Var.f159147n = iMax;
        SnsMethodCalculate.markEndTimeMs("access$setMaxItemIndex2$p", "com.tencent.mm.plugin.sns.ui.improve.component.OldVersionUIC");
        SnsMethodCalculate.markStartTimeMs("access$setMaxItemIndex$p", "com.tencent.mm.plugin.sns.ui.improve.component.OldVersionUIC");
        w1Var.f159146m = iD;
        SnsMethodCalculate.markEndTimeMs("access$setMaxItemIndex$p", "com.tencent.mm.plugin.sns.ui.improve.component.OldVersionUIC");
        ie0.a.h(this, "com/tencent/mm/plugin/sns/ui/improve/component/OldVersionUIC$adExposeListener$1", "androidx/recyclerview/widget/RecyclerView$OnScrollListener", "onScrolled", "(Landroidx/recyclerview/widget/RecyclerView;II)V");
        SnsMethodCalculate.markEndTimeMs("onScrolled", "com.tencent.mm.plugin.sns.ui.improve.component.OldVersionUIC$adExposeListener$1");
    }
}
