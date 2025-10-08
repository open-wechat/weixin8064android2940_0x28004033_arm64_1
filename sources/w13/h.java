package w13;

import android.animation.ValueAnimator;
import android.view.View;
import com.tencent.mm.plugin.luckymoney.f2f.ui.LuckyMoneyF2FQRCodeUI;

/* loaded from: classes13.dex */
public class h implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: d */
    public final /* synthetic */ i f388358d;

    public h(i iVar) {
        this.f388358d = iVar;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public void onAnimationUpdate(ValueAnimator valueAnimator) {
        float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        i iVar = this.f388358d;
        View view = iVar.f388364h.f136402h;
        view.setPadding(view.getPaddingLeft(), (int) fFloatValue, iVar.f388364h.f136402h.getPaddingRight(), iVar.f388364h.f136402h.getPaddingBottom());
        float f16 = fFloatValue / iVar.f388361e;
        if (f16 <= 1.0f) {
            LuckyMoneyF2FQRCodeUI luckyMoneyF2FQRCodeUI = iVar.f388364h;
            luckyMoneyF2FQRCodeUI.f136413r.setAlpha((1.0f - f16) + luckyMoneyF2FQRCodeUI.V);
            LuckyMoneyF2FQRCodeUI luckyMoneyF2FQRCodeUI2 = iVar.f388364h;
            luckyMoneyF2FQRCodeUI2.f136415s.setAlpha(f16 * luckyMoneyF2FQRCodeUI2.V);
            return;
        }
        LuckyMoneyF2FQRCodeUI luckyMoneyF2FQRCodeUI3 = iVar.f388364h;
        luckyMoneyF2FQRCodeUI3.f136413r.setAlpha(luckyMoneyF2FQRCodeUI3.V);
        LuckyMoneyF2FQRCodeUI luckyMoneyF2FQRCodeUI4 = iVar.f388364h;
        luckyMoneyF2FQRCodeUI4.f136415s.setAlpha(luckyMoneyF2FQRCodeUI4.V);
    }
}
