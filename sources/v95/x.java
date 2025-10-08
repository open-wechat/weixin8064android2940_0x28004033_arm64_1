package v95;

import android.animation.ValueAnimator;
import android.widget.RelativeLayout;
import com.tencent.mm.wallet_core.keyboard.WcPayKeyboardAnimationActionButton;

/* loaded from: classes10.dex */
public class x implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ WcPayKeyboardAnimationActionButton f380519d;

    public x(WcPayKeyboardAnimationActionButton wcPayKeyboardAnimationActionButton) {
        this.f380519d = wcPayKeyboardAnimationActionButton;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public void onAnimationUpdate(ValueAnimator valueAnimator) {
        int iIntValue = ((Integer) valueAnimator.getAnimatedValue()).intValue();
        WcPayKeyboardAnimationActionButton wcPayKeyboardAnimationActionButton = this.f380519d;
        wcPayKeyboardAnimationActionButton.f200479s = iIntValue;
        int i16 = wcPayKeyboardAnimationActionButton.f200479s;
        if (wcPayKeyboardAnimationActionButton.f200479s <= wcPayKeyboardAnimationActionButton.f200477q) {
            wcPayKeyboardAnimationActionButton.A = true;
            RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) wcPayKeyboardAnimationActionButton.getLayoutParams();
            int i17 = wcPayKeyboardAnimationActionButton.f200474n;
            int i18 = wcPayKeyboardAnimationActionButton.f200477q;
            layoutParams.height = ((i17 - i18) / 2) + i18;
            wcPayKeyboardAnimationActionButton.setLayoutParams(layoutParams);
        }
        wcPayKeyboardAnimationActionButton.invalidate();
    }
}
