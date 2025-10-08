package aw3;

import android.animation.ValueAnimator;
import com.tencent.mm.plugin.sns.ad.widget.twistad.GLTwistRoateCardsView;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;
import pw3.x0;

/* loaded from: classes4.dex */
public class k implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ GLTwistRoateCardsView f10176d;

    public k(GLTwistRoateCardsView gLTwistRoateCardsView) {
        this.f10176d = gLTwistRoateCardsView;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public void onAnimationUpdate(ValueAnimator valueAnimator) {
        SnsMethodCalculate.markStartTimeMs("onAnimationUpdate", "com.tencent.mm.plugin.sns.ad.widget.twistad.GLTwistRoateCardsView$4");
        float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        GLTwistRoateCardsView gLTwistRoateCardsView = this.f10176d;
        gLTwistRoateCardsView.invalidate();
        float fAbs = 180.0f - Math.abs(fFloatValue);
        int i16 = GLTwistRoateCardsView.K;
        SnsMethodCalculate.markStartTimeMs("access$500", "com.tencent.mm.plugin.sns.ad.widget.twistad.GLTwistRoateCardsView");
        int i17 = gLTwistRoateCardsView.I;
        SnsMethodCalculate.markEndTimeMs("access$500", "com.tencent.mm.plugin.sns.ad.widget.twistad.GLTwistRoateCardsView");
        if (fAbs - (i17 * 30) >= 0.0f) {
            x0.H0(new long[]{0, 40});
            SnsMethodCalculate.markStartTimeMs("access$508", "com.tencent.mm.plugin.sns.ad.widget.twistad.GLTwistRoateCardsView");
            gLTwistRoateCardsView.I++;
            SnsMethodCalculate.markEndTimeMs("access$508", "com.tencent.mm.plugin.sns.ad.widget.twistad.GLTwistRoateCardsView");
            StringBuilder sb6 = new StringBuilder("vabriate, idx=");
            SnsMethodCalculate.markStartTimeMs("access$500", "com.tencent.mm.plugin.sns.ad.widget.twistad.GLTwistRoateCardsView");
            int i18 = gLTwistRoateCardsView.I;
            SnsMethodCalculate.markEndTimeMs("access$500", "com.tencent.mm.plugin.sns.ad.widget.twistad.GLTwistRoateCardsView");
            sb6.append(i18);
            m2.j("GLTwistRoateCardsView", sb6.toString(), null);
        }
        SnsMethodCalculate.markEndTimeMs("onAnimationUpdate", "com.tencent.mm.plugin.sns.ad.widget.twistad.GLTwistRoateCardsView$4");
    }
}
