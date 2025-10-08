package com.tencent.mm.plugin.sns.ui;

import android.app.Activity;
import android.content.Intent;
import android.view.View;
import com.tencent.mm.autogen.mmdata.rpt.TimelineGroupUserBehaviorStruct;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes4.dex */
public class b8 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ RangeWidget f158141d;

    public b8(RangeWidget rangeWidget) {
        this.f158141d = rangeWidget;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        SnsMethodCalculate.markStartTimeMs("onClick", "com.tencent.mm.plugin.sns.ui.RangeWidget$1");
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/sns/ui/RangeWidget$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        int i16 = RangeWidget.f156858x;
        SnsMethodCalculate.markStartTimeMs("access$000", "com.tencent.mm.plugin.sns.ui.RangeWidget");
        RangeWidget rangeWidget = this.f158141d;
        Activity activity = rangeWidget.f156859e;
        SnsMethodCalculate.markEndTimeMs("access$000", "com.tencent.mm.plugin.sns.ui.RangeWidget");
        Intent intent = new Intent(activity, (Class<?>) SnsLabelUI.class);
        SnsMethodCalculate.markStartTimeMs("access$100", "com.tencent.mm.plugin.sns.ui.RangeWidget");
        int i17 = rangeWidget.f156868q;
        SnsMethodCalculate.markEndTimeMs("access$100", "com.tencent.mm.plugin.sns.ui.RangeWidget");
        intent.putExtra("KLabel_range_index", i17);
        SnsMethodCalculate.markStartTimeMs("access$200", "com.tencent.mm.plugin.sns.ui.RangeWidget");
        String str = rangeWidget.f156870s;
        SnsMethodCalculate.markEndTimeMs("access$200", "com.tencent.mm.plugin.sns.ui.RangeWidget");
        intent.putExtra("Klabel_name_list", str);
        SnsMethodCalculate.markStartTimeMs("access$300", "com.tencent.mm.plugin.sns.ui.RangeWidget");
        String str2 = rangeWidget.f156871t;
        SnsMethodCalculate.markEndTimeMs("access$300", "com.tencent.mm.plugin.sns.ui.RangeWidget");
        intent.putExtra("Kother_user_name_list", str2);
        SnsMethodCalculate.markStartTimeMs("access$400", "com.tencent.mm.plugin.sns.ui.RangeWidget");
        String str3 = rangeWidget.f156872u;
        SnsMethodCalculate.markEndTimeMs("access$400", "com.tencent.mm.plugin.sns.ui.RangeWidget");
        intent.putExtra("Kchat_room_name_list", str3);
        intent.putExtra("k_sns_label_ui_style", rangeWidget.f156874w);
        intent.putExtra("Kis_with_together", rangeWidget.f156516d);
        intent.putExtra("CONTACT_INFO_UI_SOURCE", 81);
        SnsMethodCalculate.markStartTimeMs("access$000", "com.tencent.mm.plugin.sns.ui.RangeWidget");
        Activity activity2 = rangeWidget.f156859e;
        SnsMethodCalculate.markEndTimeMs("access$000", "com.tencent.mm.plugin.sns.ui.RangeWidget");
        ArrayList arrayList2 = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList2.add(5);
        arrayList2.add(intent);
        Collections.reverse(arrayList2);
        ie0.a.k(activity2, arrayList2.toArray(), "com/tencent/mm/plugin/sns/ui/RangeWidget$1", "onClick", "(Landroid/view/View;)V", "android/app/Activity", "startActivityForResult", "(Landroid/content/Intent;I)V");
        com.tencent.mm.plugin.sns.statistics.l0 l0Var = com.tencent.mm.plugin.sns.statistics.l0.f155111l0;
        l0Var.getClass();
        SnsMethodCalculate.markStartTimeMs("increaseRangeClick", "com.tencent.mm.plugin.sns.statistics.SnsReportHelper");
        TimelineGroupUserBehaviorStruct timelineGroupUserBehaviorStruct = l0Var.f155135m;
        if (timelineGroupUserBehaviorStruct != null) {
            int i18 = timelineGroupUserBehaviorStruct.f58315e;
            if (i18 <= 0) {
                timelineGroupUserBehaviorStruct.f58315e = 1;
            } else {
                timelineGroupUserBehaviorStruct.f58315e = i18 + 1;
            }
        }
        SnsMethodCalculate.markEndTimeMs("increaseRangeClick", "com.tencent.mm.plugin.sns.statistics.SnsReportHelper");
        ie0.a.h(this, "com/tencent/mm/plugin/sns/ui/RangeWidget$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
        SnsMethodCalculate.markEndTimeMs("onClick", "com.tencent.mm.plugin.sns.ui.RangeWidget$1");
    }
}
