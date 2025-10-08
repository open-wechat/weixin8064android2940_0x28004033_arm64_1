package fa;

import android.animation.ValueAnimator;
import android.view.View;
import com.google.android.material.transformation.FabTransformationBehavior;

/* loaded from: classes12.dex */
public class d implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: d */
    public final /* synthetic */ View f227579d;

    public d(FabTransformationBehavior fabTransformationBehavior, View view) {
        this.f227579d = view;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public void onAnimationUpdate(ValueAnimator valueAnimator) {
        this.f227579d.invalidate();
    }
}
