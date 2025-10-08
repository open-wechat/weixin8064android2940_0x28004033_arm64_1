package v95;

import android.animation.ValueAnimator;
import com.tencent.mm.wallet_core.keyboard.WcPayKeyboardAnimationActionButton;

/* loaded from: classes10.dex */
public class z implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: d */
    public final /* synthetic */ WcPayKeyboardAnimationActionButton f380521d;

    public z(WcPayKeyboardAnimationActionButton wcPayKeyboardAnimationActionButton) {
        this.f380521d = wcPayKeyboardAnimationActionButton;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public void onAnimationUpdate(ValueAnimator valueAnimator) {
        int iIntValue = ((Integer) valueAnimator.getAnimatedValue()).intValue();
        WcPayKeyboardAnimationActionButton wcPayKeyboardAnimationActionButton = this.f380521d;
        wcPayKeyboardAnimationActionButton.f200480t = iIntValue;
        int i16 = wcPayKeyboardAnimationActionButton.f200480t;
        wcPayKeyboardAnimationActionButton.invalidate();
    }
}
