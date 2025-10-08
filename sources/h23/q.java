package h23;

import android.animation.ValueAnimator;
import android.widget.TextView;
import java.util.List;

/* loaded from: classes6.dex */
public final class q implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ List f258510d;

    public q(List list) {
        this.f258510d = list;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator it) {
        kotlin.jvm.internal.o.g(it, "it");
        for (k kVar : this.f258510d) {
            TextView textView = kVar.f258492e;
            if (textView != null) {
                kotlin.jvm.internal.o.d(textView);
                Object animatedValue = it.getAnimatedValue();
                kotlin.jvm.internal.o.e(animatedValue, "null cannot be cast to non-null type kotlin.Float");
                textView.setAlpha(kVar.f258491d * ((Float) animatedValue).floatValue());
            }
        }
    }
}
