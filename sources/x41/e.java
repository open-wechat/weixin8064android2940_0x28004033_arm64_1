package x41;

import android.animation.ValueAnimator;
import android.view.View;

/* loaded from: classes8.dex */
public class e implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ View f419969d;

    public e(g gVar, View view) {
        this.f419969d = view;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public void onAnimationUpdate(ValueAnimator valueAnimator) {
        this.f419969d.setY(((Float) valueAnimator.getAnimatedValue()).floatValue());
    }
}
