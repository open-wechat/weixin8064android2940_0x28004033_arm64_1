package w13;

import android.animation.ValueAnimator;
import com.tencent.mm.plugin.luckymoney.f2f.ui.LuckyMoneyF2FReceiveUI;

/* loaded from: classes10.dex */
public class w implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: d */
    public final /* synthetic */ LuckyMoneyF2FReceiveUI f388399d;

    public w(LuckyMoneyF2FReceiveUI luckyMoneyF2FReceiveUI) {
        this.f388399d = luckyMoneyF2FReceiveUI;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public void onAnimationUpdate(ValueAnimator valueAnimator) {
        float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        this.f388399d.f136433h.setTranslationY((-fFloatValue) * r0.f136444v.heightPixels);
    }
}
