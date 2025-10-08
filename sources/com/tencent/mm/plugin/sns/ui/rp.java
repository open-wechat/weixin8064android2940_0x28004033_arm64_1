package com.tencent.mm.plugin.sns.ui;

import android.view.animation.Animation;
import android.widget.LinearLayout;
import com.tencent.mm.plugin.sns.storage.SnsInfo;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public class rp implements Animation.AnimationListener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ LinearLayout f160475a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Runnable f160476b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ SnsInfo f160477c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ pp f160478d;

    public rp(pp ppVar, LinearLayout linearLayout, Runnable runnable, SnsInfo snsInfo) {
        this.f160478d = ppVar;
        this.f160475a = linearLayout;
        this.f160476b = runnable;
        this.f160477c = snsInfo;
    }

    @Override // android.view.animation.Animation.AnimationListener
    public void onAnimationEnd(Animation animation) {
        SnsMethodCalculate.markStartTimeMs("onAnimationEnd", "com.tencent.mm.plugin.sns.ui.SnsTimeLineBaseAdapter$11");
        LinearLayout linearLayout = this.f160475a;
        if (linearLayout != null) {
            this.f160478d.f160244b.f159704s.b(linearLayout);
            linearLayout.setPressed(false);
        }
        Runnable runnable = this.f160476b;
        if (runnable != null) {
            runnable.run();
        }
        SnsInfo snsInfo = this.f160477c;
        if (snsInfo != null && snsInfo.isAd()) {
            nr3.z2.f313937a.f(snsInfo);
        }
        SnsMethodCalculate.markEndTimeMs("onAnimationEnd", "com.tencent.mm.plugin.sns.ui.SnsTimeLineBaseAdapter$11");
    }

    @Override // android.view.animation.Animation.AnimationListener
    public void onAnimationRepeat(Animation animation) {
        SnsMethodCalculate.markStartTimeMs("onAnimationRepeat", "com.tencent.mm.plugin.sns.ui.SnsTimeLineBaseAdapter$11");
        SnsMethodCalculate.markEndTimeMs("onAnimationRepeat", "com.tencent.mm.plugin.sns.ui.SnsTimeLineBaseAdapter$11");
    }

    @Override // android.view.animation.Animation.AnimationListener
    public void onAnimationStart(Animation animation) {
        SnsMethodCalculate.markStartTimeMs("onAnimationStart", "com.tencent.mm.plugin.sns.ui.SnsTimeLineBaseAdapter$11");
        SnsMethodCalculate.markEndTimeMs("onAnimationStart", "com.tencent.mm.plugin.sns.ui.SnsTimeLineBaseAdapter$11");
    }
}
