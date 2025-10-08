package aw3;

import android.animation.ValueAnimator;
import com.tencent.mm.plugin.sns.ad.widget.twistad.TwistRoateCardsView;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import java.util.HashMap;

/* loaded from: classes4.dex */
public class b0 implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: d */
    public final /* synthetic */ TwistRoateCardsView f10166d;

    public b0(TwistRoateCardsView twistRoateCardsView) {
        this.f10166d = twistRoateCardsView;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public void onAnimationUpdate(ValueAnimator valueAnimator) {
        SnsMethodCalculate.markStartTimeMs("onAnimationUpdate", "com.tencent.mm.plugin.sns.ad.widget.twistad.TwistRoateCardsView$4");
        float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        HashMap map = TwistRoateCardsView.f154163y;
        SnsMethodCalculate.markStartTimeMs("access$602", "com.tencent.mm.plugin.sns.ad.widget.twistad.TwistRoateCardsView");
        TwistRoateCardsView twistRoateCardsView = this.f10166d;
        twistRoateCardsView.f154173p = fFloatValue;
        SnsMethodCalculate.markEndTimeMs("access$602", "com.tencent.mm.plugin.sns.ad.widget.twistad.TwistRoateCardsView");
        twistRoateCardsView.invalidate();
        SnsMethodCalculate.markEndTimeMs("onAnimationUpdate", "com.tencent.mm.plugin.sns.ad.widget.twistad.TwistRoateCardsView$4");
    }
}
