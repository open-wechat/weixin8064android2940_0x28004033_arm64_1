package aw3;

import android.animation.ValueAnimator;
import com.tencent.mm.plugin.sns.ad.widget.twistad.TwistRoateCardsView;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.HashMap;
import pw3.x0;

/* loaded from: classes4.dex */
public class z implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: d */
    public final /* synthetic */ TwistRoateCardsView f10189d;

    public z(TwistRoateCardsView twistRoateCardsView) {
        this.f10189d = twistRoateCardsView;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public void onAnimationUpdate(ValueAnimator valueAnimator) {
        SnsMethodCalculate.markStartTimeMs("onAnimationUpdate", "com.tencent.mm.plugin.sns.ad.widget.twistad.TwistRoateCardsView$2");
        float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        HashMap map = TwistRoateCardsView.f154163y;
        SnsMethodCalculate.markStartTimeMs("access$302", "com.tencent.mm.plugin.sns.ad.widget.twistad.TwistRoateCardsView");
        TwistRoateCardsView twistRoateCardsView = this.f10189d;
        twistRoateCardsView.f154172o = fFloatValue;
        SnsMethodCalculate.markEndTimeMs("access$302", "com.tencent.mm.plugin.sns.ad.widget.twistad.TwistRoateCardsView");
        twistRoateCardsView.invalidate();
        SnsMethodCalculate.markStartTimeMs("access$300", "com.tencent.mm.plugin.sns.ad.widget.twistad.TwistRoateCardsView");
        float f16 = twistRoateCardsView.f154172o;
        SnsMethodCalculate.markEndTimeMs("access$300", "com.tencent.mm.plugin.sns.ad.widget.twistad.TwistRoateCardsView");
        float fAbs = 180.0f - Math.abs(f16);
        SnsMethodCalculate.markStartTimeMs("access$400", "com.tencent.mm.plugin.sns.ad.widget.twistad.TwistRoateCardsView");
        int i16 = twistRoateCardsView.f154180w;
        SnsMethodCalculate.markEndTimeMs("access$400", "com.tencent.mm.plugin.sns.ad.widget.twistad.TwistRoateCardsView");
        if (fAbs - (i16 * 30) >= 0.0f) {
            x0.H0(new long[]{0, 40});
            SnsMethodCalculate.markStartTimeMs("access$408", "com.tencent.mm.plugin.sns.ad.widget.twistad.TwistRoateCardsView");
            twistRoateCardsView.f154180w++;
            SnsMethodCalculate.markEndTimeMs("access$408", "com.tencent.mm.plugin.sns.ad.widget.twistad.TwistRoateCardsView");
            StringBuilder sb6 = new StringBuilder("vabriate, idx=");
            SnsMethodCalculate.markStartTimeMs("access$400", "com.tencent.mm.plugin.sns.ad.widget.twistad.TwistRoateCardsView");
            int i17 = twistRoateCardsView.f154180w;
            SnsMethodCalculate.markEndTimeMs("access$400", "com.tencent.mm.plugin.sns.ad.widget.twistad.TwistRoateCardsView");
            sb6.append(i17);
            m2.j("TwistRoateCardsView", sb6.toString(), null);
        }
        SnsMethodCalculate.markEndTimeMs("onAnimationUpdate", "com.tencent.mm.plugin.sns.ad.widget.twistad.TwistRoateCardsView$2");
    }
}
