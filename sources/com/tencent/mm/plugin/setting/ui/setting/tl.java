package com.tencent.mm.plugin.setting.ui.setting;

import android.animation.ValueAnimator;

/* loaded from: classes9.dex */
public class tl implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: d */
    public final /* synthetic */ SettingsSwitchAccountUI f152045d;

    public tl(SettingsSwitchAccountUI settingsSwitchAccountUI) {
        this.f152045d = settingsSwitchAccountUI;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public void onAnimationUpdate(ValueAnimator valueAnimator) {
        float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        this.f152045d.f151276f.setTranslationY((-fFloatValue) * r0.getHeight());
    }
}
