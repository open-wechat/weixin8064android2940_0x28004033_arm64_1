package aw3;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import com.tencent.mm.plugin.sns.ad.widget.twistad.GLTwistRoateCardsView;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public class h implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ GLTwistRoateCardsView f10173d;

    public h(GLTwistRoateCardsView gLTwistRoateCardsView) {
        this.f10173d = gLTwistRoateCardsView;
    }

    @Override // java.lang.Runnable
    public void run() {
        SnsMethodCalculate.markStartTimeMs("run", "com.tencent.mm.plugin.sns.ad.widget.twistad.GLTwistRoateCardsView$1");
        int i16 = GLTwistRoateCardsView.K;
        SnsMethodCalculate.markStartTimeMs("access$000", "com.tencent.mm.plugin.sns.ad.widget.twistad.GLTwistRoateCardsView");
        GLTwistRoateCardsView gLTwistRoateCardsView = this.f10173d;
        gLTwistRoateCardsView.getClass();
        SnsMethodCalculate.markStartTimeMs("doAnim", "com.tencent.mm.plugin.sns.ad.widget.twistad.GLTwistRoateCardsView");
        float f16 = gLTwistRoateCardsView.B ? -180.0f : 180.0f;
        char c16 = 0;
        int i17 = 0;
        while (i17 < 12) {
            qv3.c cVar = (qv3.c) gLTwistRoateCardsView.e(i17);
            SnsMethodCalculate.markStartTimeMs("getInitCardAnim", "com.tencent.mm.plugin.sns.ad.widget.twistad.GLTwistRoateCardsView");
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(cVar, "alpha", 0.0f, 1.0f);
            objectAnimatorOfFloat.setDuration(500L);
            float[] fArr = new float[2];
            fArr[c16] = f16;
            fArr[1] = 0.0f;
            ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(cVar, "rotation", fArr);
            int i18 = i17;
            long j16 = 1500;
            objectAnimatorOfFloat2.setDuration(j16);
            ObjectAnimator objectAnimatorOfFloat3 = ObjectAnimator.ofFloat(cVar, "scaleX", 0.3f, 1.0f);
            objectAnimatorOfFloat3.setDuration(j16);
            ObjectAnimator objectAnimatorOfFloat4 = ObjectAnimator.ofFloat(cVar, "scaleY", 0.3f, 1.0f);
            objectAnimatorOfFloat4.setDuration(j16);
            AnimatorSet animatorSet = new AnimatorSet();
            animatorSet.playTogether(objectAnimatorOfFloat, objectAnimatorOfFloat3, objectAnimatorOfFloat4, objectAnimatorOfFloat2);
            if (i18 == 0) {
                objectAnimatorOfFloat2.addListener(new j(gLTwistRoateCardsView));
                objectAnimatorOfFloat2.addUpdateListener(new k(gLTwistRoateCardsView));
            }
            SnsMethodCalculate.markEndTimeMs("getInitCardAnim", "com.tencent.mm.plugin.sns.ad.widget.twistad.GLTwistRoateCardsView");
            animatorSet.start();
            i17 = i18 + 1;
            c16 = 0;
        }
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.3f, 1.0f);
        valueAnimatorOfFloat.setDuration(1500L);
        valueAnimatorOfFloat.addUpdateListener(new i(gLTwistRoateCardsView));
        valueAnimatorOfFloat.start();
        SnsMethodCalculate.markEndTimeMs("doAnim", "com.tencent.mm.plugin.sns.ad.widget.twistad.GLTwistRoateCardsView");
        SnsMethodCalculate.markEndTimeMs("access$000", "com.tencent.mm.plugin.sns.ad.widget.twistad.GLTwistRoateCardsView");
        SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.ad.widget.twistad.GLTwistRoateCardsView$1");
    }
}
