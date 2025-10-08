package v95;

import android.animation.ValueAnimator;
import com.tencent.mm.wallet_core.keyboard.WcPayKeyboardAnimationActionButton;

/* loaded from: classes10.dex */
public class a0 implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ WcPayKeyboardAnimationActionButton f380489d;

    public a0(WcPayKeyboardAnimationActionButton wcPayKeyboardAnimationActionButton) {
        this.f380489d = wcPayKeyboardAnimationActionButton;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public void onAnimationUpdate(ValueAnimator valueAnimator) {
        int iIntValue = ((Integer) valueAnimator.getAnimatedValue()).intValue();
        WcPayKeyboardAnimationActionButton wcPayKeyboardAnimationActionButton = this.f380489d;
        wcPayKeyboardAnimationActionButton.f200479s = iIntValue;
        int i16 = wcPayKeyboardAnimationActionButton.f200479s;
        wcPayKeyboardAnimationActionButton.invalidate();
    }
}
