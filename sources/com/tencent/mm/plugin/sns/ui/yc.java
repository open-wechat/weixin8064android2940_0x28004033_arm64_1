package com.tencent.mm.plugin.sns.ui;

import android.view.View;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import java.util.ArrayList;

/* loaded from: classes14.dex */
public class yc implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ SnsAdNativeLandingTestUI f161738d;

    public yc(SnsAdNativeLandingTestUI snsAdNativeLandingTestUI) {
        this.f161738d = snsAdNativeLandingTestUI;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        SnsMethodCalculate.markStartTimeMs("onClick", "com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingTestUI$3");
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/sns/ui/SnsAdNativeLandingTestUI$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        SnsAdNativeLandingTestUI snsAdNativeLandingTestUI = this.f161738d;
        if (SnsAdNativeLandingTestUI.K6(snsAdNativeLandingTestUI).isPlaying()) {
            SnsMethodCalculate.markStartTimeMs("access$200", "com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingTestUI");
            snsAdNativeLandingTestUI.getClass();
            SnsMethodCalculate.markStartTimeMs("pausePlay", "com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingTestUI");
            snsAdNativeLandingTestUI.f157028g = snsAdNativeLandingTestUI.f157026e.getLastProgresstime();
            snsAdNativeLandingTestUI.f157026e.pause();
            snsAdNativeLandingTestUI.f157029h.post(new vc(snsAdNativeLandingTestUI));
            SnsMethodCalculate.markEndTimeMs("pausePlay", "com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingTestUI");
            SnsMethodCalculate.markEndTimeMs("access$200", "com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingTestUI");
        } else {
            SnsAdNativeLandingTestUI.L6(snsAdNativeLandingTestUI);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/sns/ui/SnsAdNativeLandingTestUI$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
        SnsMethodCalculate.markEndTimeMs("onClick", "com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingTestUI$3");
    }
}
