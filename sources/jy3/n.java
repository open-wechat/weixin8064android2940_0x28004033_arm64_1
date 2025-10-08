package jy3;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.app.Activity;
import android.os.Bundle;
import android.view.View;
import com.tencent.midas.data.APMidasPluginInfo;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public class n extends b {

    /* renamed from: o, reason: collision with root package name */
    public float f284726o;

    /* renamed from: p, reason: collision with root package name */
    public float f284727p;

    /* renamed from: q, reason: collision with root package name */
    public AnimatorSet f284728q;

    /* renamed from: r, reason: collision with root package name */
    public boolean f284729r;

    public n(Activity activity, View view, Bundle bundle, boolean z16) {
        float f16;
        float f17;
        int i16;
        super(activity, view, false);
        m mVar = new m(this);
        a(bundle);
        SnsMethodCalculate.markStartTimeMs(APMidasPluginInfo.LAUNCH_INTERFACE_INIT, "com.tencent.mm.plugin.sns.ui.animation.SnsAdNativeSimpleTwistAnimation");
        float fB = is4.a.b(activity, 8);
        this.f284726o = fB;
        this.f284727p = fB;
        this.f284729r = z16;
        view.setClipToOutline(true);
        view.setOutlineProvider(mVar);
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, "alpha", 0.0f, 1.0f);
        long j16 = 400;
        objectAnimatorOfFloat.setDuration(j16);
        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(view, "rotation", this.f284729r ? -90 : 90, 0.0f);
        objectAnimatorOfFloat2.setDuration(j16);
        int i17 = this.f284707l;
        if (i17 == 0 || (i16 = this.f284706k) == 0) {
            f16 = 1.0f;
            f17 = 1.0f;
        } else {
            f16 = (this.f284703h * 1.0f) / i17;
            f17 = (this.f284702g * 1.0f) / i16;
        }
        ObjectAnimator objectAnimatorOfFloat3 = ObjectAnimator.ofFloat(view, "scaleX", f16, 1.0f);
        ObjectAnimator objectAnimatorOfFloat4 = ObjectAnimator.ofFloat(view, "scaleY", f17, 1.0f);
        objectAnimatorOfFloat3.setDuration(j16);
        objectAnimatorOfFloat4.setDuration(j16);
        ObjectAnimator objectAnimatorOfFloat5 = ObjectAnimator.ofFloat(view, "translationX", (this.f284700e + (this.f284702g / 2.0f)) - (this.f284707l / 2.0f), 0.0f);
        ObjectAnimator objectAnimatorOfFloat6 = ObjectAnimator.ofFloat(view, "translationY", (this.f284701f + (this.f284703h / 2.0f)) - (this.f284706k / 2.0f), 0.0f);
        objectAnimatorOfFloat5.setDuration(j16);
        objectAnimatorOfFloat6.setDuration(j16);
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(this.f284726o, 0.0f);
        valueAnimatorOfFloat.setDuration(200L);
        valueAnimatorOfFloat.setStartDelay(300L);
        valueAnimatorOfFloat.addUpdateListener(new j(this, view));
        ValueAnimator valueAnimatorOfFloat2 = ValueAnimator.ofFloat(1.0f, 0.0f);
        valueAnimatorOfFloat2.setDuration(200L);
        valueAnimatorOfFloat2.setStartDelay(300L);
        valueAnimatorOfFloat2.addUpdateListener(new k(this, valueAnimatorOfFloat2));
        AnimatorSet animatorSet = new AnimatorSet();
        this.f284728q = animatorSet;
        animatorSet.playTogether(objectAnimatorOfFloat, objectAnimatorOfFloat2, objectAnimatorOfFloat3, objectAnimatorOfFloat4, objectAnimatorOfFloat5, objectAnimatorOfFloat6, valueAnimatorOfFloat, valueAnimatorOfFloat2);
        this.f284728q.addListener(new l(this));
        SnsMethodCalculate.markEndTimeMs(APMidasPluginInfo.LAUNCH_INTERFACE_INIT, "com.tencent.mm.plugin.sns.ui.animation.SnsAdNativeSimpleTwistAnimation");
    }

    @Override // jy3.b
    public void d(long j16) {
        SnsMethodCalculate.markStartTimeMs("startAnimation", "com.tencent.mm.plugin.sns.ui.animation.SnsAdNativeSimpleTwistAnimation");
        AnimatorSet animatorSet = this.f284728q;
        if (animatorSet != null && !animatorSet.isStarted()) {
            this.f284728q.setStartDelay(j16);
            this.f284728q.start();
        }
        SnsMethodCalculate.markEndTimeMs("startAnimation", "com.tencent.mm.plugin.sns.ui.animation.SnsAdNativeSimpleTwistAnimation");
    }
}
