package ev3;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.view.animation.PathInterpolator;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public final class f implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ u f224240d;

    public f(u uVar) {
        this.f224240d = uVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        SnsMethodCalculate.markStartTimeMs("run", "com.tencent.mm.plugin.sns.ad.widget.adbrandtopic.AdBrandTopicComponent$handleInteractType$1$1$1$1");
        SnsMethodCalculate.markStartTimeMs("access$doInitAnim", "com.tencent.mm.plugin.sns.ad.widget.adbrandtopic.AdBrandTopicComponent");
        u uVar = this.f224240d;
        uVar.getClass();
        SnsMethodCalculate.markStartTimeMs("doInitAnim", "com.tencent.mm.plugin.sns.ad.widget.adbrandtopic.AdBrandTopicComponent");
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(uVar.A(), "translationX", 0.0f, -uVar.E);
        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(uVar.A(), "alpha", 1.0f, 0.0f);
        ObjectAnimator objectAnimatorOfFloat3 = ObjectAnimator.ofFloat(uVar.C(), "translationX", uVar.E, 0.0f);
        ObjectAnimator objectAnimatorOfFloat4 = ObjectAnimator.ofFloat(uVar.C(), "alpha", 0.0f, 1.0f);
        ObjectAnimator objectAnimatorOfFloat5 = ObjectAnimator.ofFloat(uVar.B(), "alpha", 1.0f, 0.0f);
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.setDuration(900L);
        animatorSet.setInterpolator(new PathInterpolator(0.51f, 0.05f, 0.34f, 0.94f));
        animatorSet.playTogether(objectAnimatorOfFloat, objectAnimatorOfFloat2, objectAnimatorOfFloat3, objectAnimatorOfFloat4, objectAnimatorOfFloat5);
        animatorSet.addListener(new e(uVar));
        animatorSet.start();
        SnsMethodCalculate.markEndTimeMs("doInitAnim", "com.tencent.mm.plugin.sns.ad.widget.adbrandtopic.AdBrandTopicComponent");
        SnsMethodCalculate.markEndTimeMs("access$doInitAnim", "com.tencent.mm.plugin.sns.ad.widget.adbrandtopic.AdBrandTopicComponent");
        SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.ad.widget.adbrandtopic.AdBrandTopicComponent$handleInteractType$1$1$1$1");
    }
}
