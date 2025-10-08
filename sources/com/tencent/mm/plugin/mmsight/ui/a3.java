package com.tencent.mm.plugin.mmsight.ui;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* loaded from: classes13.dex */
public class a3 extends AnimatorListenerAdapter {

    /* renamed from: d */
    public final /* synthetic */ SightCaptureUI f140494d;

    public a3(SightCaptureUI sightCaptureUI) {
        this.f140494d = sightCaptureUI;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animator) {
        this.f140494d.f140437q.setEnabled(true);
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationStart(Animator animator) {
        this.f140494d.f140437q.setEnabled(false);
    }
}
