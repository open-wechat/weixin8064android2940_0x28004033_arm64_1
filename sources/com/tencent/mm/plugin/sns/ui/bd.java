package com.tencent.mm.plugin.sns.ui;

import android.view.View;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import java.util.ArrayList;

/* loaded from: classes14.dex */
public class bd implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ SnsAdNativeLandingTestUI f158148d;

    public bd(SnsAdNativeLandingTestUI snsAdNativeLandingTestUI) {
        this.f158148d = snsAdNativeLandingTestUI;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        SnsMethodCalculate.markStartTimeMs("onClick", "com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingTestUI$5");
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/sns/ui/SnsAdNativeLandingTestUI$5", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        SnsAdNativeLandingTestUI snsAdNativeLandingTestUI = this.f158148d;
        if (!"".equals(SnsAdNativeLandingTestUI.K6(snsAdNativeLandingTestUI).getVideoPath()) && SnsAdNativeLandingTestUI.K6(snsAdNativeLandingTestUI).getVideoPath() != null) {
            if (snsAdNativeLandingTestUI.f157027f.getVisibility() == 0) {
                snsAdNativeLandingTestUI.f157027f.setVisibility(4);
            } else {
                snsAdNativeLandingTestUI.f157027f.setVisibility(0);
            }
        }
        ie0.a.h(this, "com/tencent/mm/plugin/sns/ui/SnsAdNativeLandingTestUI$5", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
        SnsMethodCalculate.markEndTimeMs("onClick", "com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingTestUI$5");
    }
}
