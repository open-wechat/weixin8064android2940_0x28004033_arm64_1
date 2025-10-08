package xf4;

import android.view.View;
import android.view.animation.Animation;
import android.view.animation.ScaleAnimation;
import com.tencent.mm.plugin.wallet_core.ui.view.WalletSuccPageAwardLuckyMoneyDialog;

/* loaded from: classes3.dex */
public class u1 implements Animation.AnimationListener {

    /* renamed from: a */
    public final /* synthetic */ View f423186a;

    /* renamed from: b */
    public final /* synthetic */ ScaleAnimation f423187b;

    public u1(WalletSuccPageAwardLuckyMoneyDialog walletSuccPageAwardLuckyMoneyDialog, View view, ScaleAnimation scaleAnimation) {
        this.f423186a = view;
        this.f423187b = scaleAnimation;
    }

    @Override // android.view.animation.Animation.AnimationListener
    public void onAnimationEnd(Animation animation) {
        this.f423186a.startAnimation(this.f423187b);
    }

    @Override // android.view.animation.Animation.AnimationListener
    public void onAnimationRepeat(Animation animation) {
    }

    @Override // android.view.animation.Animation.AnimationListener
    public void onAnimationStart(Animation animation) {
    }
}
