package hp1;

import android.animation.ValueAnimator;
import com.tencent.mm.plugin.collect.ui.WalletCollectQrCodeUI;

/* loaded from: classes10.dex */
public class s5 implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ep1.b3 f264083d;

    public s5(WalletCollectQrCodeUI walletCollectQrCodeUI, ep1.b3 b3Var) {
        this.f264083d = b3Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public void onAnimationUpdate(ValueAnimator valueAnimator) {
        this.f264083d.f222686d0.setRotation(((Float) valueAnimator.getAnimatedValue()).floatValue());
    }
}
