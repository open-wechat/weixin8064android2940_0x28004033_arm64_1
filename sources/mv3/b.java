package mv3;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.view.View;
import android.view.animation.PathInterpolator;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import kotlin.jvm.internal.o;

/* loaded from: classes4.dex */
public final class b extends cv3.f {

    /* renamed from: e */
    public final /* synthetic */ e f307320e;

    public b(e eVar) {
        this.f307320e = eVar;
    }

    @Override // cv3.f, android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animation) {
        SnsMethodCalculate.markStartTimeMs("onAnimationEnd", "com.tencent.mm.plugin.sns.ad.widget.animlabel.AnimLabelCtrl$mLabelContentDisappearListener$1");
        o.g(animation, "animation");
        SnsMethodCalculate.markStartTimeMs("access$getTAG$p", "com.tencent.mm.plugin.sns.ad.widget.animlabel.AnimLabelCtrl");
        e eVar = this.f307320e;
        String str = eVar.f307324a;
        SnsMethodCalculate.markEndTimeMs("access$getTAG$p", "com.tencent.mm.plugin.sns.ad.widget.animlabel.AnimLabelCtrl");
        SnsMethodCalculate.markStartTimeMs("access$startOutViewAppearAnim", "com.tencent.mm.plugin.sns.ad.widget.animlabel.AnimLabelCtrl");
        eVar.getClass();
        SnsMethodCalculate.markStartTimeMs("startOutViewAppearAnim", "com.tencent.mm.plugin.sns.ad.widget.animlabel.AnimLabelCtrl");
        View view = eVar.f307330g;
        if (view == null) {
            SnsMethodCalculate.markEndTimeMs("startOutViewAppearAnim", "com.tencent.mm.plugin.sns.ad.widget.animlabel.AnimLabelCtrl");
        } else {
            if (view.getVisibility() == 0) {
                if (eVar.f307331h == null) {
                    ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(eVar.f307330g, "translationX", -is4.a.b(eVar.f307329f.getContext(), 16), 0.0f);
                    objectAnimatorOfFloat.setDuration(500L);
                    SnsMethodCalculate.markStartTimeMs("getEaseOutInterpolator", "com.tencent.mm.plugin.sns.ad.widget.animlabel.AnimLabelCtrl$Companion");
                    PathInterpolator pathInterpolator = new PathInterpolator(0.0f, 0.0f, 0.2f, 1.0f);
                    SnsMethodCalculate.markEndTimeMs("getEaseOutInterpolator", "com.tencent.mm.plugin.sns.ad.widget.animlabel.AnimLabelCtrl$Companion");
                    objectAnimatorOfFloat.setInterpolator(pathInterpolator);
                    ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(eVar.f307330g, "alpha", 0.0f, 1.0f);
                    objectAnimatorOfFloat2.setDuration(500L);
                    SnsMethodCalculate.markStartTimeMs("getEaseOutInterpolator", "com.tencent.mm.plugin.sns.ad.widget.animlabel.AnimLabelCtrl$Companion");
                    PathInterpolator pathInterpolator2 = new PathInterpolator(0.0f, 0.0f, 0.2f, 1.0f);
                    SnsMethodCalculate.markEndTimeMs("getEaseOutInterpolator", "com.tencent.mm.plugin.sns.ad.widget.animlabel.AnimLabelCtrl$Companion");
                    objectAnimatorOfFloat2.setInterpolator(pathInterpolator2);
                    AnimatorSet animatorSet = new AnimatorSet();
                    animatorSet.play(objectAnimatorOfFloat).with(objectAnimatorOfFloat2);
                    eVar.f307331h = animatorSet;
                }
                AnimatorSet animatorSet2 = eVar.f307331h;
                if (animatorSet2 != null) {
                    animatorSet2.start();
                }
                SnsMethodCalculate.markEndTimeMs("startOutViewAppearAnim", "com.tencent.mm.plugin.sns.ad.widget.animlabel.AnimLabelCtrl");
            } else {
                SnsMethodCalculate.markEndTimeMs("startOutViewAppearAnim", "com.tencent.mm.plugin.sns.ad.widget.animlabel.AnimLabelCtrl");
            }
        }
        SnsMethodCalculate.markEndTimeMs("access$startOutViewAppearAnim", "com.tencent.mm.plugin.sns.ad.widget.animlabel.AnimLabelCtrl");
        SnsMethodCalculate.markEndTimeMs("onAnimationEnd", "com.tencent.mm.plugin.sns.ad.widget.animlabel.AnimLabelCtrl$mLabelContentDisappearListener$1");
    }
}
