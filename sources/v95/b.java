package v95;

import android.animation.ValueAnimator;
import com.tencent.mm.wallet_core.keyboard.WcPayKeyboard;

/* loaded from: classes10.dex */
public class b implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f380490d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ WcPayKeyboard f380491e;

    public b(WcPayKeyboard wcPayKeyboard, int i16) {
        this.f380491e = wcPayKeyboard;
        this.f380490d = i16;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public void onAnimationUpdate(ValueAnimator valueAnimator) {
        WcPayKeyboard wcPayKeyboard = this.f380491e;
        if (wcPayKeyboard.B != null) {
            wcPayKeyboard.B.g4(this.f380490d - ((Float) valueAnimator.getAnimatedValue()).floatValue());
        }
    }
}
