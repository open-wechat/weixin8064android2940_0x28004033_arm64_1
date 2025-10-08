package com.tencent.mm.plugin.sns.ui;

import android.view.View;
import android.view.animation.AlphaAnimation;
import android.view.animation.AnimationSet;
import android.view.animation.TranslateAnimation;
import android.widget.ImageView;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* loaded from: classes4.dex */
public class rb implements jy3.c {

    /* renamed from: a */
    public final /* synthetic */ RecyclerView f160450a;

    /* renamed from: b */
    public final /* synthetic */ SnsAdNativeLandingPagesUI f160451b;

    public rb(SnsAdNativeLandingPagesUI snsAdNativeLandingPagesUI, RecyclerView recyclerView) {
        this.f160451b = snsAdNativeLandingPagesUI;
        this.f160450a = recyclerView;
    }

    @Override // jy3.c
    public void b(float f16) {
        SnsMethodCalculate.markStartTimeMs("onAnimationUpdate", "com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingPagesUI$22");
        List list = SnsAdNativeLandingPagesUI.f156951k3;
        SnsMethodCalculate.markStartTimeMs("access$5800", "com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingPagesUI");
        SnsAdNativeLandingPagesUI snsAdNativeLandingPagesUI = this.f160451b;
        ImageView imageView = snsAdNativeLandingPagesUI.f157003u;
        SnsMethodCalculate.markEndTimeMs("access$5800", "com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingPagesUI");
        float f17 = 1.0f - f16;
        imageView.setAlpha(f17);
        View viewL6 = SnsAdNativeLandingPagesUI.L6(snsAdNativeLandingPagesUI);
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(Float.valueOf(f17));
        Collections.reverse(arrayList);
        ie0.a.d(viewL6, arrayList.toArray(), "com/tencent/mm/plugin/sns/ui/SnsAdNativeLandingPagesUI$22", "onAnimationUpdate", "(F)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
        viewL6.setAlpha(((Float) arrayList.get(0)).floatValue());
        ie0.a.f(viewL6, "com/tencent/mm/plugin/sns/ui/SnsAdNativeLandingPagesUI$22", "onAnimationUpdate", "(F)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
        SnsMethodCalculate.markEndTimeMs("onAnimationUpdate", "com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingPagesUI$22");
    }

    @Override // jy3.c
    public void onAnimationEnd() {
        String str;
        SnsMethodCalculate.markStartTimeMs("onAnimationEnd", "com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingPagesUI$22");
        SnsAdNativeLandingPagesUI snsAdNativeLandingPagesUI = this.f160451b;
        List list = SnsAdNativeLandingPagesUI.f156951k3;
        SnsMethodCalculate.markStartTimeMs("access$5902", "com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingPagesUI");
        snsAdNativeLandingPagesUI.Q1 = false;
        SnsMethodCalculate.markEndTimeMs("access$5902", "com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingPagesUI");
        com.tencent.mm.sdk.platformtools.m2.j(snsAdNativeLandingPagesUI.f156961e, "sns enter anim end", null);
        if (SnsAdNativeLandingPagesUI.V6(snsAdNativeLandingPagesUI)) {
            str = "onAnimationEnd";
        } else {
            SnsMethodCalculate.markStartTimeMs("access$1600", "com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingPagesUI");
            View view = snsAdNativeLandingPagesUI.G1;
            SnsMethodCalculate.markEndTimeMs("access$1600", "com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingPagesUI");
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(0);
            Collections.reverse(arrayList);
            str = "onAnimationEnd";
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/sns/ui/SnsAdNativeLandingPagesUI$22", "onAnimationEnd", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/sns/ui/SnsAdNativeLandingPagesUI$22", "onAnimationEnd", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        AlphaAnimation alphaAnimation = new AlphaAnimation(0.0f, 1.0f);
        alphaAnimation.setDuration(200L);
        SnsMethodCalculate.markStartTimeMs("access$1600", "com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingPagesUI");
        View view2 = snsAdNativeLandingPagesUI.G1;
        SnsMethodCalculate.markEndTimeMs("access$1600", "com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingPagesUI");
        view2.startAnimation(alphaAnimation);
        if (SnsAdNativeLandingPagesUI.M6(snsAdNativeLandingPagesUI)) {
            RecyclerView recyclerView = this.f160450a;
            recyclerView.setVisibility(0);
            View childAt = recyclerView.getChildAt(0);
            ArrayList arrayList2 = new ArrayList();
            ThreadLocal threadLocal2 = je0.c.f279565a;
            arrayList2.add(Float.valueOf(0.01f));
            Collections.reverse(arrayList2);
            ie0.a.d(childAt, arrayList2.toArray(), "com/tencent/mm/plugin/sns/ui/SnsAdNativeLandingPagesUI$22", "onAnimationEnd", "()V", "android/view/View_EXEC_", "setAlpha", "(F)V");
            childAt.setAlpha(((Float) arrayList2.get(0)).floatValue());
            ie0.a.f(childAt, "com/tencent/mm/plugin/sns/ui/SnsAdNativeLandingPagesUI$22", "onAnimationEnd", "()V", "android/view/View_EXEC_", "setAlpha", "(F)V");
            AlphaAnimation alphaAnimation2 = new AlphaAnimation(0.0f, 1.0f);
            alphaAnimation2.setDuration(150L);
            TranslateAnimation translateAnimation = new TranslateAnimation(0.0f, 0.0f, is4.a.b(snsAdNativeLandingPagesUI, 15), 0.0f);
            translateAnimation.setDuration(150L);
            translateAnimation.setAnimationListener(new qb(this));
            AnimationSet animationSet = new AnimationSet(false);
            animationSet.addAnimation(alphaAnimation2);
            animationSet.addAnimation(translateAnimation);
            recyclerView.startAnimation(animationSet);
        } else {
            View viewL6 = SnsAdNativeLandingPagesUI.L6(snsAdNativeLandingPagesUI);
            ArrayList arrayList3 = new ArrayList();
            ThreadLocal threadLocal3 = je0.c.f279565a;
            arrayList3.add(0);
            Collections.reverse(arrayList3);
            ie0.a.d(viewL6, arrayList3.toArray(), "com/tencent/mm/plugin/sns/ui/SnsAdNativeLandingPagesUI$22", "onAnimationEnd", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewL6.setVisibility(((Integer) arrayList3.get(0)).intValue());
            ie0.a.f(viewL6, "com/tencent/mm/plugin/sns/ui/SnsAdNativeLandingPagesUI$22", "onAnimationEnd", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        snsAdNativeLandingPagesUI.T7();
        snsAdNativeLandingPagesUI.W7();
        if (!snsAdNativeLandingPagesUI.f156980l2 && snsAdNativeLandingPagesUI.isSupportNavigationSwipeBack()) {
            snsAdNativeLandingPagesUI.getSwipeBackLayout().setEnableGesture(true);
        }
        SnsMethodCalculate.markStartTimeMs("access$6000", "com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingPagesUI");
        jy3.f fVar = snsAdNativeLandingPagesUI.O1;
        SnsMethodCalculate.markEndTimeMs("access$6000", "com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingPagesUI");
        if (fVar != null) {
            StringBuilder sb6 = new StringBuilder("");
            SnsMethodCalculate.markStartTimeMs("access$2800", "com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingPagesUI");
            int i16 = snsAdNativeLandingPagesUI.f156952J;
            SnsMethodCalculate.markEndTimeMs("access$2800", "com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingPagesUI");
            sb6.append(i16);
            String string = sb6.toString();
            SnsMethodCalculate.markStartTimeMs("access$6000", "com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingPagesUI");
            jy3.f fVar2 = snsAdNativeLandingPagesUI.O1;
            SnsMethodCalculate.markEndTimeMs("access$6000", "com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingPagesUI");
            fVar2.getClass();
            SnsMethodCalculate.markStartTimeMs("getReportAnimUpdateCount", "com.tencent.mm.plugin.sns.ui.animation.SnsAdNativeEnterAnimation");
            int i17 = fVar2.f284714o;
            SnsMethodCalculate.markEndTimeMs("getReportAnimUpdateCount", "com.tencent.mm.plugin.sns.ui.animation.SnsAdNativeEnterAnimation");
            SnsMethodCalculate.markStartTimeMs("access$6000", "com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingPagesUI");
            jy3.f fVar3 = snsAdNativeLandingPagesUI.O1;
            SnsMethodCalculate.markEndTimeMs("access$6000", "com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingPagesUI");
            fVar3.getClass();
            SnsMethodCalculate.markStartTimeMs("getReportCostTime", "com.tencent.mm.plugin.sns.ui.animation.SnsAdNativeEnterAnimation");
            int i18 = (int) (fVar3.f284716q - fVar3.f284715p);
            SnsMethodCalculate.markEndTimeMs("getReportCostTime", "com.tencent.mm.plugin.sns.ui.animation.SnsAdNativeEnterAnimation");
            pw3.d0.b("landing_page_report_anim_cost", string, i17, i18, "snsId=" + snsAdNativeLandingPagesUI.R);
        }
        SnsMethodCalculate.markEndTimeMs(str, "com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingPagesUI$22");
    }

    @Override // jy3.c
    public void onAnimationStart() {
        SnsMethodCalculate.markStartTimeMs("onAnimationStart", "com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingPagesUI$22");
        SnsAdNativeLandingPagesUI snsAdNativeLandingPagesUI = this.f160451b;
        com.tencent.mm.sdk.platformtools.m2.j(snsAdNativeLandingPagesUI.f156961e, "sns enter anim start", null);
        if (SnsAdNativeLandingPagesUI.M6(snsAdNativeLandingPagesUI)) {
            View viewL6 = SnsAdNativeLandingPagesUI.L6(snsAdNativeLandingPagesUI);
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(0);
            Collections.reverse(arrayList);
            ie0.a.d(viewL6, arrayList.toArray(), "com/tencent/mm/plugin/sns/ui/SnsAdNativeLandingPagesUI$22", "onAnimationStart", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewL6.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(viewL6, "com/tencent/mm/plugin/sns/ui/SnsAdNativeLandingPagesUI$22", "onAnimationStart", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            this.f160450a.setVisibility(4);
        } else {
            View viewL62 = SnsAdNativeLandingPagesUI.L6(snsAdNativeLandingPagesUI);
            ArrayList arrayList2 = new ArrayList();
            ThreadLocal threadLocal2 = je0.c.f279565a;
            arrayList2.add(4);
            Collections.reverse(arrayList2);
            ie0.a.d(viewL62, arrayList2.toArray(), "com/tencent/mm/plugin/sns/ui/SnsAdNativeLandingPagesUI$22", "onAnimationStart", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewL62.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(viewL62, "com/tencent/mm/plugin/sns/ui/SnsAdNativeLandingPagesUI$22", "onAnimationStart", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        SnsMethodCalculate.markEndTimeMs("onAnimationStart", "com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingPagesUI$22");
    }
}
