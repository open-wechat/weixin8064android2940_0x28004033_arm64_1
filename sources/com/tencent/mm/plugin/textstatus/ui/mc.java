package com.tencent.mm.plugin.textstatus.ui;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.view.animation.DecelerateInterpolator;
import android.widget.FrameLayout;

/* loaded from: classes10.dex */
public final class mc extends kotlin.jvm.internal.q implements di5.q {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ oc f164180d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ FrameLayout f164181e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public mc(oc ocVar, FrameLayout frameLayout) {
        super(3);
        this.f164180d = ocVar;
        this.f164181e = frameLayout;
    }

    @Override // di5.q
    public Object invoke(Object obj, Object obj2, Object obj3) {
        FrameLayout frameLayout;
        ((Number) obj2).intValue();
        ((Number) obj3).intValue();
        oc ocVar = this.f164180d;
        if (!ocVar.f164223b && (frameLayout = this.f164181e) != null) {
            if (!ocVar.f164222a || ocVar.f164225d) {
                frameLayout.performHapticFeedback(4);
            }
            AnimatorSet animatorSet = new AnimatorSet();
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(frameLayout, "scaleX", 1.0f, 1.2f);
            ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(frameLayout, "scaleY", 1.0f, 1.2f);
            ObjectAnimator objectAnimatorOfFloat3 = ObjectAnimator.ofFloat(frameLayout, "alpha", 0.0f, 1.0f);
            frameLayout.setPivotX(frameLayout.getWidth() / 2.0f);
            frameLayout.setPivotY(frameLayout.getHeight() / 2.0f);
            animatorSet.setDuration(300L);
            animatorSet.setInterpolator(new DecelerateInterpolator());
            animatorSet.play(objectAnimatorOfFloat).with(objectAnimatorOfFloat2).with(objectAnimatorOfFloat3);
            animatorSet.start();
            ocVar.f164223b = true;
        }
        return oh5.f0.f319900a;
    }
}
