package com.tencent.mm.plugin.sns.ui;

import android.view.View;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import java.util.ArrayList;

/* loaded from: classes4.dex */
public class c5 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f158294d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ LocationWidget f158295e;

    public c5(LocationWidget locationWidget, int i16) {
        this.f158295e = locationWidget;
        this.f158294d = i16;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        SnsMethodCalculate.markStartTimeMs("onClick", "com.tencent.mm.plugin.sns.ui.LocationWidget$1");
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/sns/ui/LocationWidget$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        int i16 = LocationWidget.f156596J;
        SnsMethodCalculate.markStartTimeMs("access$000", "com.tencent.mm.plugin.sns.ui.LocationWidget");
        LocationWidget locationWidget = this.f158295e;
        int i17 = locationWidget.f156602i;
        SnsMethodCalculate.markEndTimeMs("access$000", "com.tencent.mm.plugin.sns.ui.LocationWidget");
        int i18 = this.f158294d;
        if (i17 == i18 + 1) {
            SnsMethodCalculate.markStartTimeMs("access$010", "com.tencent.mm.plugin.sns.ui.LocationWidget");
            locationWidget.f156602i--;
            SnsMethodCalculate.markEndTimeMs("access$010", "com.tencent.mm.plugin.sns.ui.LocationWidget");
        } else {
            SnsMethodCalculate.markStartTimeMs("access$002", "com.tencent.mm.plugin.sns.ui.LocationWidget");
            locationWidget.f156602i = i18 + 1;
            SnsMethodCalculate.markEndTimeMs("access$002", "com.tencent.mm.plugin.sns.ui.LocationWidget");
        }
        SnsMethodCalculate.markStartTimeMs("access$100", "com.tencent.mm.plugin.sns.ui.LocationWidget");
        locationWidget.f();
        SnsMethodCalculate.markEndTimeMs("access$100", "com.tencent.mm.plugin.sns.ui.LocationWidget");
        ie0.a.h(this, "com/tencent/mm/plugin/sns/ui/LocationWidget$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
        SnsMethodCalculate.markEndTimeMs("onClick", "com.tencent.mm.plugin.sns.ui.LocationWidget$1");
    }
}
