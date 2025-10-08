package xf4;

import android.animation.ValueAnimator;
import com.tencent.mm.plugin.wallet_core.ui.view.WalletAwardShakeAnimView;

/* loaded from: classes10.dex */
public class w implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: d */
    public final /* synthetic */ WalletAwardShakeAnimView f423192d;

    public w(WalletAwardShakeAnimView walletAwardShakeAnimView) {
        this.f423192d = walletAwardShakeAnimView;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public void onAnimationUpdate(ValueAnimator valueAnimator) {
        this.f423192d.f170668d.setRotation(((Float) valueAnimator.getAnimatedValue()).floatValue());
    }
}
