package w13;

import android.animation.ValueAnimator;
import android.graphics.Rect;
import com.tencent.mm.plugin.luckymoney.f2f.ui.LuckyAvatarParticleView;
import java.util.ArrayList;

/* loaded from: classes7.dex */
public class a implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ LuckyAvatarParticleView f388339d;

    public a(LuckyAvatarParticleView luckyAvatarParticleView) {
        this.f388339d = luckyAvatarParticleView;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public void onAnimationUpdate(ValueAnimator valueAnimator) {
        float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        LuckyAvatarParticleView luckyAvatarParticleView = this.f388339d;
        if (fFloatValue == 1.0f) {
            ((ArrayList) luckyAvatarParticleView.f136396d).clear();
            ((ArrayList) luckyAvatarParticleView.f136397e).clear();
            ((ArrayList) luckyAvatarParticleView.f136398f).clear();
        } else if (((Float) valueAnimator.getAnimatedValue()).floatValue() == 0.0f) {
            LuckyAvatarParticleView.a(luckyAvatarParticleView, 40);
        } else {
            for (int i16 = 0; i16 < ((ArrayList) luckyAvatarParticleView.f136396d).size(); i16++) {
                Rect rect = (Rect) ((ArrayList) luckyAvatarParticleView.f136396d).get(i16);
                int iWidth = rect.width();
                int iAbs = Math.abs(0 - rect.left);
                ArrayList arrayList = (ArrayList) luckyAvatarParticleView.f136397e;
                if (iAbs > ((Integer) arrayList.get(i16)).intValue()) {
                    int i17 = rect.left;
                    if (i17 < 0) {
                        rect.left = i17 + ((Integer) arrayList.get(i16)).intValue();
                    } else if (i17 > 0) {
                        rect.left = i17 - ((Integer) arrayList.get(i16)).intValue();
                    }
                } else {
                    rect.left = 0;
                }
                rect.right = rect.left + iWidth;
                int iAbs2 = Math.abs(0 - rect.top);
                ArrayList arrayList2 = (ArrayList) luckyAvatarParticleView.f136398f;
                if (iAbs2 > ((Integer) arrayList2.get(i16)).intValue()) {
                    int i18 = rect.top;
                    if (i18 < 0) {
                        rect.top = i18 + ((Integer) arrayList2.get(i16)).intValue();
                    } else if (i18 > 0) {
                        rect.top = i18 - ((Integer) arrayList2.get(i16)).intValue();
                    }
                } else {
                    rect.top = 0;
                }
                rect.bottom = rect.top + iWidth;
            }
        }
        luckyAvatarParticleView.invalidate();
    }
}
