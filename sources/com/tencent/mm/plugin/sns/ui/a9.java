package com.tencent.mm.plugin.sns.ui;

import android.view.View;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import java.util.ArrayList;

/* loaded from: classes4.dex */
public class a9 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ SightVideoFullScreenView f158004d;

    public a9(SightVideoFullScreenView sightVideoFullScreenView) {
        this.f158004d = sightVideoFullScreenView;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        SnsMethodCalculate.markStartTimeMs("onClick", "com.tencent.mm.plugin.sns.ui.SightVideoFullScreenView$6");
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/sns/ui/SightVideoFullScreenView$6", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        try {
            SightVideoFullScreenView.f(this.f158004d, true);
            if (SightVideoFullScreenView.b(this.f158004d).h()) {
                SightVideoFullScreenView sightVideoFullScreenView = this.f158004d;
                SnsMethodCalculate.markStartTimeMs("access$2100", "com.tencent.mm.plugin.sns.ui.SightVideoFullScreenView");
                sightVideoFullScreenView.y();
                SnsMethodCalculate.markEndTimeMs("access$2100", "com.tencent.mm.plugin.sns.ui.SightVideoFullScreenView");
            } else {
                SightVideoFullScreenView sightVideoFullScreenView2 = this.f158004d;
                SnsMethodCalculate.markStartTimeMs("access$1300", "com.tencent.mm.plugin.sns.ui.SightVideoFullScreenView");
                boolean z16 = sightVideoFullScreenView2.G;
                SnsMethodCalculate.markEndTimeMs("access$1300", "com.tencent.mm.plugin.sns.ui.SightVideoFullScreenView");
                if (z16) {
                    this.f158004d.l();
                } else {
                    this.f158004d.w();
                }
                this.f158004d.z();
            }
            SightVideoFullScreenView sightVideoFullScreenView3 = this.f158004d;
            SnsMethodCalculate.markStartTimeMs("access$2200", "com.tencent.mm.plugin.sns.ui.SightVideoFullScreenView");
            boolean z17 = sightVideoFullScreenView3.f156932z;
            SnsMethodCalculate.markEndTimeMs("access$2200", "com.tencent.mm.plugin.sns.ui.SightVideoFullScreenView");
            if (z17) {
                SightVideoFullScreenView sightVideoFullScreenView4 = this.f158004d;
                SnsMethodCalculate.markStartTimeMs("access$2308", "com.tencent.mm.plugin.sns.ui.SightVideoFullScreenView");
                sightVideoFullScreenView4.P++;
                SnsMethodCalculate.markEndTimeMs("access$2308", "com.tencent.mm.plugin.sns.ui.SightVideoFullScreenView");
            }
        } catch (Throwable th6) {
            com.tencent.mm.sdk.platformtools.m2.e("SightVideoFullScreenView", th6.toString(), null);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/sns/ui/SightVideoFullScreenView$6", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
        SnsMethodCalculate.markEndTimeMs("onClick", "com.tencent.mm.plugin.sns.ui.SightVideoFullScreenView$6");
    }
}
