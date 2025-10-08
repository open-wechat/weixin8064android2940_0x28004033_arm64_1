package com.tencent.mm.plugin.sns.ui;

import android.view.View;
import android.widget.ImageView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* loaded from: classes4.dex */
public class ub implements jy3.c {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ SnsAdNativeLandingPagesUI f160693a;

    public ub(SnsAdNativeLandingPagesUI snsAdNativeLandingPagesUI) {
        this.f160693a = snsAdNativeLandingPagesUI;
    }

    @Override // jy3.c
    public void b(float f16) {
        SnsMethodCalculate.markStartTimeMs("onAnimationUpdate", "com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingPagesUI$25");
        SnsAdNativeLandingPagesUI snsAdNativeLandingPagesUI = this.f160693a;
        if (SnsAdNativeLandingPagesUI.M6(snsAdNativeLandingPagesUI)) {
            float f17 = 1.0f - (f16 * 4.0f);
            if (f17 < 0.0f) {
                f17 = 0.0f;
            }
            View viewL6 = SnsAdNativeLandingPagesUI.L6(snsAdNativeLandingPagesUI);
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(Float.valueOf(f17));
            Collections.reverse(arrayList);
            ie0.a.d(viewL6, arrayList.toArray(), "com/tencent/mm/plugin/sns/ui/SnsAdNativeLandingPagesUI$25", "onAnimationUpdate", "(F)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
            viewL6.setAlpha(((Float) arrayList.get(0)).floatValue());
            ie0.a.f(viewL6, "com/tencent/mm/plugin/sns/ui/SnsAdNativeLandingPagesUI$25", "onAnimationUpdate", "(F)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
        } else {
            SnsMethodCalculate.markStartTimeMs("access$5800", "com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingPagesUI");
            ImageView imageView = snsAdNativeLandingPagesUI.f157003u;
            SnsMethodCalculate.markEndTimeMs("access$5800", "com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingPagesUI");
            imageView.setAlpha(1.0f - f16);
        }
        SnsMethodCalculate.markEndTimeMs("onAnimationUpdate", "com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingPagesUI$25");
    }

    @Override // jy3.c
    public void onAnimationEnd() {
        SnsMethodCalculate.markStartTimeMs("onAnimationEnd", "com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingPagesUI$25");
        SnsAdNativeLandingPagesUI snsAdNativeLandingPagesUI = this.f160693a;
        List list = SnsAdNativeLandingPagesUI.f156951k3;
        SnsMethodCalculate.markStartTimeMs("access$5902", "com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingPagesUI");
        snsAdNativeLandingPagesUI.Q1 = false;
        SnsMethodCalculate.markEndTimeMs("access$5902", "com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingPagesUI");
        com.tencent.mm.sdk.platformtools.m2.j(snsAdNativeLandingPagesUI.f156961e, "sns exit anim end", null);
        snsAdNativeLandingPagesUI.finish();
        snsAdNativeLandingPagesUI.overridePendingTransition(R.anim.f34573p, R.anim.f34573p);
        if (!snsAdNativeLandingPagesUI.f156980l2 && snsAdNativeLandingPagesUI.isSupportNavigationSwipeBack()) {
            snsAdNativeLandingPagesUI.getSwipeBackLayout().setEnableGesture(true);
        }
        SnsMethodCalculate.markEndTimeMs("onAnimationEnd", "com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingPagesUI$25");
    }

    @Override // jy3.c
    public void onAnimationStart() {
        SnsMethodCalculate.markStartTimeMs("onAnimationStart", "com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingPagesUI$25");
        SnsAdNativeLandingPagesUI snsAdNativeLandingPagesUI = this.f160693a;
        com.tencent.mm.sdk.platformtools.m2.j(snsAdNativeLandingPagesUI.f156961e, "sns exit anim start", null);
        if (SnsAdNativeLandingPagesUI.M6(snsAdNativeLandingPagesUI)) {
            SnsMethodCalculate.markStartTimeMs("access$5800", "com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingPagesUI");
            ImageView imageView = snsAdNativeLandingPagesUI.f157003u;
            SnsMethodCalculate.markEndTimeMs("access$5800", "com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingPagesUI");
            imageView.setAlpha(0.0f);
        } else {
            View viewL6 = SnsAdNativeLandingPagesUI.L6(snsAdNativeLandingPagesUI);
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(4);
            Collections.reverse(arrayList);
            ie0.a.d(viewL6, arrayList.toArray(), "com/tencent/mm/plugin/sns/ui/SnsAdNativeLandingPagesUI$25", "onAnimationStart", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewL6.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(viewL6, "com/tencent/mm/plugin/sns/ui/SnsAdNativeLandingPagesUI$25", "onAnimationStart", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        SnsMethodCalculate.markEndTimeMs("onAnimationStart", "com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingPagesUI$25");
    }
}
