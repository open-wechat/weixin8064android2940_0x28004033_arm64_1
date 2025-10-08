package qu1;

import android.animation.ValueAnimator;
import android.view.View;
import com.tencent.mm.plugin.emoji.ui.widget.ScaleRelativeLayout;

/* loaded from: classes8.dex */
public class z implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ScaleRelativeLayout f340237d;

    public z(ScaleRelativeLayout scaleRelativeLayout) {
        this.f340237d = scaleRelativeLayout;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public void onAnimationUpdate(ValueAnimator valueAnimator) {
        float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        ScaleRelativeLayout scaleRelativeLayout = this.f340237d;
        scaleRelativeLayout.f93012f = fFloatValue;
        View view = scaleRelativeLayout.f93018o;
        if (view != null) {
            view.setScaleX(fFloatValue);
            view.setScaleY(scaleRelativeLayout.f93012f);
        }
    }
}
