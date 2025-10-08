package aw3;

import android.animation.ValueAnimator;
import com.tencent.mm.plugin.sns.ad.widget.twistad.GLTwistRoateCardsView;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public class i implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ GLTwistRoateCardsView f10174d;

    public i(GLTwistRoateCardsView gLTwistRoateCardsView) {
        this.f10174d = gLTwistRoateCardsView;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public void onAnimationUpdate(ValueAnimator valueAnimator) {
        SnsMethodCalculate.markStartTimeMs("onAnimationUpdate", "com.tencent.mm.plugin.sns.ad.widget.twistad.GLTwistRoateCardsView$2");
        float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        int i16 = GLTwistRoateCardsView.K;
        SnsMethodCalculate.markStartTimeMs("access$200", "com.tencent.mm.plugin.sns.ad.widget.twistad.GLTwistRoateCardsView");
        GLTwistRoateCardsView gLTwistRoateCardsView = this.f10174d;
        int i17 = gLTwistRoateCardsView.f154119v;
        SnsMethodCalculate.markEndTimeMs("access$200", "com.tencent.mm.plugin.sns.ad.widget.twistad.GLTwistRoateCardsView");
        SnsMethodCalculate.markStartTimeMs("access$102", "com.tencent.mm.plugin.sns.ad.widget.twistad.GLTwistRoateCardsView");
        gLTwistRoateCardsView.f154118u = (int) (i17 * fFloatValue);
        SnsMethodCalculate.markEndTimeMs("access$102", "com.tencent.mm.plugin.sns.ad.widget.twistad.GLTwistRoateCardsView");
        SnsMethodCalculate.markStartTimeMs("access$300", "com.tencent.mm.plugin.sns.ad.widget.twistad.GLTwistRoateCardsView");
        gLTwistRoateCardsView.i();
        SnsMethodCalculate.markEndTimeMs("access$300", "com.tencent.mm.plugin.sns.ad.widget.twistad.GLTwistRoateCardsView");
        gLTwistRoateCardsView.invalidate();
        SnsMethodCalculate.markEndTimeMs("onAnimationUpdate", "com.tencent.mm.plugin.sns.ad.widget.twistad.GLTwistRoateCardsView$2");
    }
}
