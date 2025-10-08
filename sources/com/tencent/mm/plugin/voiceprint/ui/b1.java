package com.tencent.mm.plugin.voiceprint.ui;

import android.view.View;
import android.view.animation.Animation;
import android.view.animation.TranslateAnimation;

/* loaded from: classes13.dex */
public class b1 implements Animation.AnimationListener {

    /* renamed from: a */
    public final /* synthetic */ f1 f166178a;

    /* renamed from: b */
    public final /* synthetic */ int f166179b;

    /* renamed from: c */
    public final /* synthetic */ View f166180c;

    public b1(f1 f1Var, int i16, View view) {
        this.f166178a = f1Var;
        this.f166179b = i16;
        this.f166180c = view;
    }

    @Override // android.view.animation.Animation.AnimationListener
    public void onAnimationEnd(Animation animation) {
        f1 f1Var = this.f166178a;
        if (f1Var != null) {
            f1Var.b();
        }
        TranslateAnimation translateAnimation = new TranslateAnimation(0, this.f166179b, 0, 0.0f, 1, 0.0f, 1, 0.0f);
        translateAnimation.setDuration(200L);
        translateAnimation.setStartOffset(0L);
        translateAnimation.setRepeatMode(-1);
        translateAnimation.setRepeatCount(0);
        translateAnimation.setFillAfter(true);
        translateAnimation.setAnimationListener(new a1(this));
        this.f166180c.startAnimation(translateAnimation);
    }

    @Override // android.view.animation.Animation.AnimationListener
    public void onAnimationRepeat(Animation animation) {
    }

    @Override // android.view.animation.Animation.AnimationListener
    public void onAnimationStart(Animation animation) {
    }
}
