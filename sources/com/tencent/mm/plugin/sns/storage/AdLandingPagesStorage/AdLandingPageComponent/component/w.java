package com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component;

import android.animation.Animator;
import android.content.Context;
import android.view.View;
import android.widget.Button;
import com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingPagesUI;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.plugin.sns.ui.widget.SnsTextProgressBar;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes4.dex */
public class w implements Animator.AnimatorListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ o2 f155853d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ SnsTextProgressBar f155854e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Button f155855f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ Button f155856g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ View f155857h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ y f155858i;

    public w(y yVar, o2 o2Var, SnsTextProgressBar snsTextProgressBar, Button button, Button button2, View view) {
        this.f155858i = yVar;
        this.f155853d = o2Var;
        this.f155854e = snsTextProgressBar;
        this.f155855f = button;
        this.f155856g = button2;
        this.f155857h = view;
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationCancel(Animator animator) {
        SnsMethodCalculate.markStartTimeMs("onAnimationCancel", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingFloatBarCompWrapper$8");
        y.N(this.f155858i, false);
        SnsMethodCalculate.markEndTimeMs("onAnimationCancel", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingFloatBarCompWrapper$8");
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animator) {
        SnsMethodCalculate.markStartTimeMs("onAnimationEnd", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingFloatBarCompWrapper$8");
        y.N(this.f155858i, false);
        SnsMethodCalculate.markEndTimeMs("onAnimationEnd", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingFloatBarCompWrapper$8");
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationRepeat(Animator animator) {
        SnsMethodCalculate.markStartTimeMs("onAnimationRepeat", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingFloatBarCompWrapper$8");
        SnsMethodCalculate.markEndTimeMs("onAnimationRepeat", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingFloatBarCompWrapper$8");
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationStart(Animator animator) {
        SnsMethodCalculate.markStartTimeMs("onAnimationStart", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingFloatBarCompWrapper$8");
        y yVar = this.f155858i;
        Context context = yVar.f156108s;
        if (context instanceof SnsAdNativeLandingPagesUI) {
            boolean zM7 = ((SnsAdNativeLandingPagesUI) context).M7();
            if (!y.O(yVar) && !zM7) {
                y.N(yVar, false);
                o2 o2Var = this.f155853d;
                if (o2Var instanceof u4) {
                    u4 u4Var = (u4) o2Var;
                    u4Var.getClass();
                    SnsMethodCalculate.markStartTimeMs("setAnimation", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageDownloadApkBtnComp");
                    u4Var.Q = false;
                    SnsMethodCalculate.markEndTimeMs("setAnimation", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageDownloadApkBtnComp");
                }
                Button button = this.f155855f;
                SnsTextProgressBar snsTextProgressBar = this.f155854e;
                if (snsTextProgressBar == null || snsTextProgressBar.getVisibility() != 0) {
                    button.setVisibility(0);
                } else {
                    button.setVisibility(8);
                }
                Button button2 = this.f155856g;
                if (button2 != null) {
                    button2.setVisibility(0);
                }
                View view = this.f155857h;
                ArrayList arrayList = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList.add(0);
                Collections.reverse(arrayList);
                ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/sns/storage/AdLandingPagesStorage/AdLandingPageComponent/component/AdLandingFloatBarCompWrapper$8", "onAnimationStart", "(Landroid/animation/Animator;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view.setVisibility(((Integer) arrayList.get(0)).intValue());
                ie0.a.f(view, "com/tencent/mm/plugin/sns/storage/AdLandingPagesStorage/AdLandingPageComponent/component/AdLandingFloatBarCompWrapper$8", "onAnimationStart", "(Landroid/animation/Animator;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                SnsAdNativeLandingPagesUI snsAdNativeLandingPagesUI = (SnsAdNativeLandingPagesUI) yVar.f156108s;
                snsAdNativeLandingPagesUI.getClass();
                SnsMethodCalculate.markStartTimeMs("isOnPause", "com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingPagesUI");
                boolean z16 = snsAdNativeLandingPagesUI.R1;
                SnsMethodCalculate.markEndTimeMs("isOnPause", "com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingPagesUI");
                if (!z16) {
                    yVar.B.H();
                }
            } else if (!y.O(yVar) && yVar.X()) {
                View view2 = this.f155857h;
                ArrayList arrayList2 = new ArrayList();
                ThreadLocal threadLocal2 = je0.c.f279565a;
                arrayList2.add(0);
                Collections.reverse(arrayList2);
                ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/sns/storage/AdLandingPagesStorage/AdLandingPageComponent/component/AdLandingFloatBarCompWrapper$8", "onAnimationStart", "(Landroid/animation/Animator;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
                ie0.a.f(view2, "com/tencent/mm/plugin/sns/storage/AdLandingPagesStorage/AdLandingPageComponent/component/AdLandingFloatBarCompWrapper$8", "onAnimationStart", "(Landroid/animation/Animator;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
        }
        SnsMethodCalculate.markEndTimeMs("onAnimationStart", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingFloatBarCompWrapper$8");
    }
}
