package com.tencent.mm.plugin.sns.ui;

import android.view.animation.Animation;
import android.widget.LinearLayout;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public class q3 implements Animation.AnimationListener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ LinearLayout f160328a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Runnable f160329b;

    public q3(p3 p3Var, LinearLayout linearLayout, Runnable runnable) {
        this.f160328a = linearLayout;
        this.f160329b = runnable;
    }

    @Override // android.view.animation.Animation.AnimationListener
    public void onAnimationEnd(Animation animation) {
        SnsMethodCalculate.markStartTimeMs("onAnimationEnd", "com.tencent.mm.plugin.sns.ui.GalleryFooterNew$10");
        LinearLayout linearLayout = this.f160328a;
        if (linearLayout != null) {
            linearLayout.setPressed(false);
        }
        Runnable runnable = this.f160329b;
        if (runnable != null) {
            runnable.run();
        }
        SnsMethodCalculate.markEndTimeMs("onAnimationEnd", "com.tencent.mm.plugin.sns.ui.GalleryFooterNew$10");
    }

    @Override // android.view.animation.Animation.AnimationListener
    public void onAnimationRepeat(Animation animation) {
        SnsMethodCalculate.markStartTimeMs("onAnimationRepeat", "com.tencent.mm.plugin.sns.ui.GalleryFooterNew$10");
        SnsMethodCalculate.markEndTimeMs("onAnimationRepeat", "com.tencent.mm.plugin.sns.ui.GalleryFooterNew$10");
    }

    @Override // android.view.animation.Animation.AnimationListener
    public void onAnimationStart(Animation animation) {
        SnsMethodCalculate.markStartTimeMs("onAnimationStart", "com.tencent.mm.plugin.sns.ui.GalleryFooterNew$10");
        SnsMethodCalculate.markEndTimeMs("onAnimationStart", "com.tencent.mm.plugin.sns.ui.GalleryFooterNew$10");
    }
}
