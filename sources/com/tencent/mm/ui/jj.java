package com.tencent.mm.ui;

import android.animation.Animator;
import android.view.View;
import com.tencent.mm.R;

/* loaded from: classes9.dex */
public class jj implements Animator.AnimatorListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ TopStoryIconViewTipPreference f195844d;

    public jj(TopStoryIconViewTipPreference topStoryIconViewTipPreference) {
        this.f195844d = topStoryIconViewTipPreference;
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationCancel(Animator animator) {
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animator) {
        TopStoryIconViewTipPreference topStoryIconViewTipPreference = this.f195844d;
        View view = topStoryIconViewTipPreference.R1;
        if (view != null) {
            view.setBackground(topStoryIconViewTipPreference.f185100b2.getResources().getDrawable(R.drawable.azm));
        }
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationRepeat(Animator animator) {
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationStart(Animator animator) {
    }
}
