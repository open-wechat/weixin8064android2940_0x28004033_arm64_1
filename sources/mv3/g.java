package mv3;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.widget.ImageView;
import com.tencent.mm.plugin.sns.ad.widget.animlabel.AnimLabelView;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import kotlin.jvm.internal.o;

/* loaded from: classes4.dex */
public final class g extends cv3.f {

    /* renamed from: e */
    public final /* synthetic */ AnimLabelView f307338e;

    public g(AnimLabelView animLabelView) {
        this.f307338e = animLabelView;
    }

    @Override // cv3.f, android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animation) {
        String str;
        String str2;
        String str3;
        String str4;
        SnsMethodCalculate.markStartTimeMs("onAnimationEnd", "com.tencent.mm.plugin.sns.ad.widget.animlabel.AnimLabelView$startContentAppearAnim$1$1");
        o.g(animation, "animation");
        int i16 = AnimLabelView.f153724r;
        SnsMethodCalculate.markStartTimeMs("access$getTAG$p", "com.tencent.mm.plugin.sns.ad.widget.animlabel.AnimLabelView");
        AnimLabelView animLabelView = this.f307338e;
        String str5 = animLabelView.f153725d;
        SnsMethodCalculate.markEndTimeMs("access$getTAG$p", "com.tencent.mm.plugin.sns.ad.widget.animlabel.AnimLabelView");
        if (this.f206450d) {
            str = "onAnimationEnd";
            str2 = "com.tencent.mm.plugin.sns.ad.widget.animlabel.AnimLabelView$startContentAppearAnim$1$1";
        } else {
            SnsMethodCalculate.markStartTimeMs("access$startArrowAnim", "com.tencent.mm.plugin.sns.ad.widget.animlabel.AnimLabelView");
            SnsMethodCalculate.markStartTimeMs("startArrowAnim", "com.tencent.mm.plugin.sns.ad.widget.animlabel.AnimLabelView");
            if (animLabelView.f153732n == null) {
                ImageView imageView = animLabelView.f153730i;
                if (imageView == null) {
                    o.o("mArrowIcon");
                    throw null;
                }
                ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(imageView, "translationX", 0.0f, 0.0f);
                objectAnimatorOfFloat.setDuration(500L);
                a aVar = e.f307323n;
                objectAnimatorOfFloat.setInterpolator(aVar.a());
                ImageView imageView2 = animLabelView.f153730i;
                if (imageView2 == null) {
                    o.o("mArrowIcon");
                    throw null;
                }
                ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(imageView2, "alpha", 0.0f, 1.0f);
                objectAnimatorOfFloat2.setDuration(500L);
                objectAnimatorOfFloat2.setInterpolator(aVar.a());
                float fB = is4.a.b(animLabelView.getContext(), 4);
                ImageView imageView3 = animLabelView.f153730i;
                if (imageView3 == null) {
                    o.o("mArrowIcon");
                    throw null;
                }
                ObjectAnimator objectAnimatorOfFloat3 = ObjectAnimator.ofFloat(imageView3, "translationX", 0.0f, fB);
                str4 = "com.tencent.mm.plugin.sns.ad.widget.animlabel.AnimLabelView$startContentAppearAnim$1$1";
                objectAnimatorOfFloat3.setDuration(500L);
                objectAnimatorOfFloat3.setInterpolator(aVar.a());
                ImageView imageView4 = animLabelView.f153730i;
                if (imageView4 == null) {
                    o.o("mArrowIcon");
                    throw null;
                }
                str3 = "onAnimationEnd";
                ObjectAnimator objectAnimatorOfFloat4 = ObjectAnimator.ofFloat(imageView4, "translationX", fB, fB);
                objectAnimatorOfFloat4.setDuration(500L);
                objectAnimatorOfFloat4.setInterpolator(aVar.a());
                ImageView imageView5 = animLabelView.f153730i;
                if (imageView5 == null) {
                    o.o("mArrowIcon");
                    throw null;
                }
                ObjectAnimator objectAnimatorOfFloat5 = ObjectAnimator.ofFloat(imageView5, "alpha", 1.0f, 0.0f);
                objectAnimatorOfFloat5.setDuration(500L);
                objectAnimatorOfFloat5.setInterpolator(aVar.a());
                AnimatorSet animatorSet = new AnimatorSet();
                animatorSet.play(objectAnimatorOfFloat).with(objectAnimatorOfFloat2);
                animatorSet.play(objectAnimatorOfFloat3).after(objectAnimatorOfFloat);
                animatorSet.play(objectAnimatorOfFloat4).with(objectAnimatorOfFloat5).after(objectAnimatorOfFloat3);
                animatorSet.addListener(new f(animLabelView));
                animLabelView.f153732n = animatorSet;
            } else {
                str3 = "onAnimationEnd";
                str4 = "com.tencent.mm.plugin.sns.ad.widget.animlabel.AnimLabelView$startContentAppearAnim$1$1";
            }
            AnimatorSet animatorSet2 = animLabelView.f153732n;
            if (animatorSet2 != null) {
                animatorSet2.start();
            }
            SnsMethodCalculate.markEndTimeMs("startArrowAnim", "com.tencent.mm.plugin.sns.ad.widget.animlabel.AnimLabelView");
            SnsMethodCalculate.markEndTimeMs("access$startArrowAnim", "com.tencent.mm.plugin.sns.ad.widget.animlabel.AnimLabelView");
            str = str3;
            str2 = str4;
        }
        SnsMethodCalculate.markEndTimeMs(str, str2);
    }
}
