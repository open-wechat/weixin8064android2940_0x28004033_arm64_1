package com.tencent.mm.plugin.mmsight.ui;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* loaded from: classes13.dex */
public class a0 extends AnimatorListenerAdapter {

    /* renamed from: d */
    public final /* synthetic */ AnimatorListenerAdapter f140465d;

    /* renamed from: e */
    public final /* synthetic */ MMSightRecordButton f140466e;

    public a0(MMSightRecordButton mMSightRecordButton, AnimatorListenerAdapter animatorListenerAdapter) {
        this.f140466e = mMSightRecordButton;
        this.f140465d = animatorListenerAdapter;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animator) {
        this.f140466e.f140399o = false;
        AnimatorListenerAdapter animatorListenerAdapter = this.f140465d;
        if (animatorListenerAdapter != null) {
            animatorListenerAdapter.onAnimationEnd(animator);
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationStart(Animator animator) {
        this.f140466e.f140399o = true;
        AnimatorListenerAdapter animatorListenerAdapter = this.f140465d;
        if (animatorListenerAdapter != null) {
            animatorListenerAdapter.onAnimationStart(animator);
        }
    }
}
