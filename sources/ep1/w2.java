package ep1;

import android.view.animation.Animation;
import android.view.animation.AnimationSet;

/* loaded from: classes10.dex */
public class w2 implements Animation.AnimationListener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ AnimationSet f222882a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ x2 f222883b;

    public w2(x2 x2Var, AnimationSet animationSet) {
        this.f222883b = x2Var;
        this.f222882a = animationSet;
    }

    @Override // android.view.animation.Animation.AnimationListener
    public void onAnimationEnd(Animation animation) {
        AnimationSet animationSet = this.f222882a;
        animationSet.setStartOffset(1700L);
        this.f222883b.f222904e.f222680a0.startAnimation(animationSet);
    }

    @Override // android.view.animation.Animation.AnimationListener
    public void onAnimationRepeat(Animation animation) {
    }

    @Override // android.view.animation.Animation.AnimationListener
    public void onAnimationStart(Animation animation) {
        this.f222883b.f222904e.f222680a0.setVisibility(0);
    }
}
