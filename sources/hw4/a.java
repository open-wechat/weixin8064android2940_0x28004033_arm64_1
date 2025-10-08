package hw4;

import android.animation.ValueAnimator;
import android.graphics.drawable.Drawable;
import android.view.View;
import kotlin.jvm.internal.o;

/* loaded from: classes3.dex */
public final class a implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ View f265504d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ float f265505e;

    public a(View view, float f16) {
        this.f265504d = view;
        this.f265505e = f16;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator it) {
        o.g(it, "it");
        float animatedFraction = it.getAnimatedFraction();
        View view = this.f265504d;
        float alpha = view.getAlpha() + ((this.f265505e - view.getAlpha()) * animatedFraction);
        Drawable background = view.getBackground();
        if (background == null) {
            return;
        }
        background.setAlpha((int) (255 * alpha));
    }
}
