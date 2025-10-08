package x41;

import android.animation.ValueAnimator;
import android.view.View;

/* loaded from: classes8.dex */
public class d implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: d */
    public final /* synthetic */ View f419968d;

    public d(g gVar, View view) {
        this.f419968d = view;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public void onAnimationUpdate(ValueAnimator valueAnimator) {
        this.f419968d.setX(((Float) valueAnimator.getAnimatedValue()).floatValue());
    }
}
