package oz2;

import android.animation.ValueAnimator;
import com.tencent.mm.plugin.label.ui.ContactLabelUI;

/* loaded from: classes10.dex */
public class e4 implements ValueAnimator.AnimatorUpdateListener {
    public e4(ContactLabelUI contactLabelUI) {
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public void onAnimationUpdate(ValueAnimator valueAnimator) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Label.ContactLabelUI", "onAnimationUpdate %s", Float.valueOf(((Float) valueAnimator.getAnimatedValue("translationY")).floatValue()));
    }
}
