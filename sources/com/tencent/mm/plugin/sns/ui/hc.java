package com.tencent.mm.plugin.sns.ui;

import android.view.View;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import java.util.ArrayList;

/* loaded from: classes4.dex */
public class hc implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ SnsAdNativeLandingPagesUI f158685d;

    public hc(SnsAdNativeLandingPagesUI snsAdNativeLandingPagesUI) {
        this.f158685d = snsAdNativeLandingPagesUI;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        SnsMethodCalculate.markStartTimeMs("onClick", "com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingPagesUI$35");
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/sns/ui/SnsAdNativeLandingPagesUI$35", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        SnsAdNativeLandingPagesUI snsAdNativeLandingPagesUI = this.f158685d;
        com.tencent.mm.sdk.platformtools.m2.j(snsAdNativeLandingPagesUI.f156961e, "mOnCloseClickListener, onClick", null);
        if (snsAdNativeLandingPagesUI.keyboardState() == 1) {
            snsAdNativeLandingPagesUI.hideVKB();
        }
        snsAdNativeLandingPagesUI.d8();
        ie0.a.h(this, "com/tencent/mm/plugin/sns/ui/SnsAdNativeLandingPagesUI$35", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
        SnsMethodCalculate.markEndTimeMs("onClick", "com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingPagesUI$35");
    }
}
