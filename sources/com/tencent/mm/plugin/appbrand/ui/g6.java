package com.tencent.mm.plugin.appbrand.ui;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.os.Bundle;
import android.os.ResultReceiver;
import com.tencent.mm.plugin.appbrand.config.AppBrandInitConfigWC;
import com.tencent.mm.plugin.appbrand.config.HalfScreenConfig;
import com.tencent.mm.plugin.appbrand.config.WeAppHalfScreenStatusChangeListener;

/* loaded from: classes8.dex */
public class g6 extends AnimatorListenerAdapter {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ AppBrandPluginUI f84506d;

    public g6(AppBrandPluginUI appBrandPluginUI) {
        this.f84506d = appBrandPluginUI;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animator) {
        WeAppHalfScreenStatusChangeListener weAppHalfScreenStatusChangeListener;
        ResultReceiver resultReceiver;
        super.onAnimationEnd(animator);
        AppBrandPluginUI appBrandPluginUI = this.f84506d;
        AppBrandInitConfigWC appBrandInitConfigWCF7 = appBrandPluginUI.f7();
        HalfScreenConfig halfScreenConfig = appBrandInitConfigWCF7 == null ? null : appBrandInitConfigWCF7.D1;
        if (halfScreenConfig != null && (weAppHalfScreenStatusChangeListener = halfScreenConfig.f72945p) != null && (resultReceiver = weAppHalfScreenStatusChangeListener.f72976e) != null) {
            Bundle bundle = new Bundle();
            h21.w2[] w2VarArr = h21.w2.f258406d;
            bundle.putInt("action", 3);
            bundle.putBoolean("isAnimationBegin", false);
            resultReceiver.send(0, bundle);
        }
        super/*com.tencent.mm.plugin.appbrand.ui.AppBrandUI*/.finish();
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationStart(Animator animator) {
        WeAppHalfScreenStatusChangeListener weAppHalfScreenStatusChangeListener;
        ResultReceiver resultReceiver;
        super.onAnimationStart(animator);
        AppBrandInitConfigWC appBrandInitConfigWCF7 = this.f84506d.f7();
        HalfScreenConfig halfScreenConfig = appBrandInitConfigWCF7 == null ? null : appBrandInitConfigWCF7.D1;
        if (halfScreenConfig == null || (weAppHalfScreenStatusChangeListener = halfScreenConfig.f72945p) == null || (resultReceiver = weAppHalfScreenStatusChangeListener.f72976e) == null) {
            return;
        }
        Bundle bundle = new Bundle();
        h21.w2[] w2VarArr = h21.w2.f258406d;
        bundle.putInt("action", 3);
        bundle.putBoolean("isAnimationBegin", true);
        resultReceiver.send(0, bundle);
    }
}
