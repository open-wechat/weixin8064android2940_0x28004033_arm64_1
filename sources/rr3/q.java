package rr3;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.view.View;
import android.view.animation.PathInterpolator;
import android.widget.ImageView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes4.dex */
public final class q {

    /* renamed from: a */
    public static final q f348820a = new q();

    /* renamed from: b */
    public static final PathInterpolator f348821b = new PathInterpolator(0.0f, 0.0f, 0.44f, 1.0f);

    /* renamed from: c */
    public static final PathInterpolator f348822c = new PathInterpolator(0.42f, 0.0f, 0.58f, 1.0f);

    public final void a(View view, Animator animator) {
        SnsMethodCalculate.markStartTimeMs("attachAnim", "com.tencent.mm.plugin.sns.ad.helper.randompickcard.PickCardAnimBuilder");
        kotlin.jvm.internal.o.g(view, "<this>");
        if (animator == null) {
            SnsMethodCalculate.markEndTimeMs("attachAnim", "com.tencent.mm.plugin.sns.ad.helper.randompickcard.PickCardAnimBuilder");
            return;
        }
        Animator animatorF = f(view);
        if (animatorF != null) {
            animatorF.cancel();
        }
        view.setTag(R.id.r0t, animator);
        SnsMethodCalculate.markEndTimeMs("attachAnim", "com.tencent.mm.plugin.sns.ad.helper.randompickcard.PickCardAnimBuilder");
    }

    public final void b(View view) {
        SnsMethodCalculate.markStartTimeMs("cancelAttachedAnim", "com.tencent.mm.plugin.sns.ad.helper.randompickcard.PickCardAnimBuilder");
        kotlin.jvm.internal.o.g(view, "<this>");
        Animator animatorF = f(view);
        if (animatorF != null) {
            animatorF.cancel();
        }
        SnsMethodCalculate.markEndTimeMs("cancelAttachedAnim", "com.tencent.mm.plugin.sns.ad.helper.randompickcard.PickCardAnimBuilder");
    }

    public final AnimatorSet c(View view, View view2) {
        SnsMethodCalculate.markStartTimeMs("createPickedCardFlipAnimSet", "com.tencent.mm.plugin.sns.ad.helper.randompickcard.PickCardAnimBuilder");
        if (view == null) {
            SnsMethodCalculate.markEndTimeMs("createPickedCardFlipAnimSet", "com.tencent.mm.plugin.sns.ad.helper.randompickcard.PickCardAnimBuilder");
            return null;
        }
        if (view2 == null) {
            SnsMethodCalculate.markEndTimeMs("createPickedCardFlipAnimSet", "com.tencent.mm.plugin.sns.ad.helper.randompickcard.PickCardAnimBuilder");
            return null;
        }
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 90.0f);
        q qVar = f348820a;
        qVar.a(view2, valueAnimatorOfFloat);
        valueAnimatorOfFloat.setDuration(333L);
        valueAnimatorOfFloat.setInterpolator(new PathInterpolator(0.4f, 0.0f, 0.68f, 0.06f));
        valueAnimatorOfFloat.addUpdateListener(new g(view2));
        ValueAnimator valueAnimatorOfFloat2 = ValueAnimator.ofFloat(-90.0f, 0.0f);
        qVar.a(view, valueAnimatorOfFloat2);
        valueAnimatorOfFloat2.setDuration(500L);
        valueAnimatorOfFloat2.setStartDelay(333L);
        valueAnimatorOfFloat2.setInterpolator(new PathInterpolator(0.0f, 0.0f, 0.14f, 1.0f));
        valueAnimatorOfFloat2.addUpdateListener(new h(view));
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playTogether(valueAnimatorOfFloat2, valueAnimatorOfFloat);
        SnsMethodCalculate.markEndTimeMs("createPickedCardFlipAnimSet", "com.tencent.mm.plugin.sns.ad.helper.randompickcard.PickCardAnimBuilder");
        return animatorSet;
    }

    public final AnimatorSet d(View view) {
        SnsMethodCalculate.markStartTimeMs("createPickedMaskFlipAnimSet", "com.tencent.mm.plugin.sns.ad.helper.randompickcard.PickCardAnimBuilder");
        if (view == null) {
            SnsMethodCalculate.markEndTimeMs("createPickedMaskFlipAnimSet", "com.tencent.mm.plugin.sns.ad.helper.randompickcard.PickCardAnimBuilder");
            return null;
        }
        AnimatorSet animatorSet = new AnimatorSet();
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 90.0f);
        valueAnimatorOfFloat.setDuration(333L);
        valueAnimatorOfFloat.setInterpolator(new PathInterpolator(0.4f, 0.0f, 0.68f, 0.06f));
        valueAnimatorOfFloat.addUpdateListener(new i(view));
        ValueAnimator valueAnimatorOfFloat2 = ValueAnimator.ofFloat(90.0f, 180.0f);
        valueAnimatorOfFloat2.setDuration(500L);
        valueAnimatorOfFloat2.setStartDelay(333L);
        valueAnimatorOfFloat2.setInterpolator(new PathInterpolator(0.0f, 0.0f, 0.14f, 1.0f));
        valueAnimatorOfFloat2.addUpdateListener(new j(view));
        animatorSet.playTogether(valueAnimatorOfFloat, valueAnimatorOfFloat2);
        SnsMethodCalculate.markEndTimeMs("createPickedMaskFlipAnimSet", "com.tencent.mm.plugin.sns.ad.helper.randompickcard.PickCardAnimBuilder");
        return animatorSet;
    }

    public final List e(long j16, float f16, c0 c0Var) {
        AnimatorSet animatorSet;
        AnimatorSet animatorSet2;
        SnsMethodCalculate.markStartTimeMs("createUnPickedCardCycleAnim", "com.tencent.mm.plugin.sns.ad.helper.randompickcard.PickCardAnimBuilder");
        ArrayList arrayList = new ArrayList();
        View viewC = c0Var.c();
        SnsMethodCalculate.markStartTimeMs("createCardWaveAnimSet", "com.tencent.mm.plugin.sns.ad.helper.randompickcard.PickCardAnimBuilder");
        if (viewC == null) {
            SnsMethodCalculate.markEndTimeMs("createCardWaveAnimSet", "com.tencent.mm.plugin.sns.ad.helper.randompickcard.PickCardAnimBuilder");
            animatorSet = null;
        } else {
            animatorSet = new AnimatorSet();
            ArrayList arrayList2 = new ArrayList();
            float fA = er3.b.a(3);
            float f17 = f16 + fA;
            String str = "translationY";
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(viewC, "translationY", f16, f17);
            objectAnimatorOfFloat.setDuration(500L);
            objectAnimatorOfFloat.setInterpolator(new PathInterpolator(0.16f, 0.0f, 0.61f, 0.0f));
            arrayList2.add(objectAnimatorOfFloat);
            int i16 = 2;
            char c16 = 0;
            float f18 = f17 - fA;
            ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(viewC, "translationY", f17, f18);
            objectAnimatorOfFloat2.setDuration(500L);
            PathInterpolator pathInterpolator = f348822c;
            objectAnimatorOfFloat2.setInterpolator(pathInterpolator);
            arrayList2.add(objectAnimatorOfFloat2);
            int i17 = 0;
            while (i17 < i16) {
                float[] fArr = new float[i16];
                fArr[c16] = f18;
                float f19 = f18 + fA;
                fArr[1] = f19;
                ObjectAnimator objectAnimatorOfFloat3 = ObjectAnimator.ofFloat(viewC, str, fArr);
                String str2 = str;
                objectAnimatorOfFloat3.setDuration(500L);
                objectAnimatorOfFloat3.setInterpolator(pathInterpolator);
                arrayList2.add(objectAnimatorOfFloat3);
                float[] fArr2 = new float[i16];
                fArr2[c16] = f19;
                f18 = f19 - fA;
                fArr2[1] = f18;
                ObjectAnimator objectAnimatorOfFloat4 = ObjectAnimator.ofFloat(viewC, str2, fArr2);
                objectAnimatorOfFloat4.setDuration(500L);
                objectAnimatorOfFloat4.setInterpolator(pathInterpolator);
                arrayList2.add(objectAnimatorOfFloat4);
                i17++;
                str = str2;
                i16 = 2;
                c16 = 0;
            }
            animatorSet.playSequentially(arrayList2);
            SnsMethodCalculate.markEndTimeMs("createCardWaveAnimSet", "com.tencent.mm.plugin.sns.ad.helper.randompickcard.PickCardAnimBuilder");
        }
        q qVar = f348820a;
        if (animatorSet != null) {
            View viewC2 = c0Var.c();
            if (viewC2 != null) {
                qVar.a(viewC2, animatorSet);
            }
            animatorSet.setStartDelay(j16);
            animatorSet.addListener(new k());
            arrayList.add(animatorSet);
        }
        ImageView imageViewD = c0Var.d();
        SnsMethodCalculate.markStartTimeMs("createUnPickedShadowCycleAnim", "com.tencent.mm.plugin.sns.ad.helper.randompickcard.PickCardAnimBuilder");
        if (imageViewD == null) {
            SnsMethodCalculate.markEndTimeMs("createUnPickedShadowCycleAnim", "com.tencent.mm.plugin.sns.ad.helper.randompickcard.PickCardAnimBuilder");
            animatorSet2 = null;
        } else {
            ArrayList arrayList3 = new ArrayList();
            for (int i18 = 0; i18 < 3; i18++) {
                ObjectAnimator objectAnimatorOfFloat5 = ObjectAnimator.ofFloat(imageViewD, "scaleX", 1.0f, 1.1f);
                objectAnimatorOfFloat5.setDuration(500L);
                PathInterpolator pathInterpolator2 = f348821b;
                objectAnimatorOfFloat5.setInterpolator(pathInterpolator2);
                arrayList3.add(objectAnimatorOfFloat5);
                ObjectAnimator objectAnimatorOfFloat6 = ObjectAnimator.ofFloat(imageViewD, "scaleX", 1.1f, 1.0f);
                objectAnimatorOfFloat6.setDuration(500L);
                objectAnimatorOfFloat6.setInterpolator(pathInterpolator2);
                arrayList3.add(objectAnimatorOfFloat6);
            }
            AnimatorSet animatorSet3 = new AnimatorSet();
            animatorSet3.playSequentially(arrayList3);
            SnsMethodCalculate.markEndTimeMs("createUnPickedShadowCycleAnim", "com.tencent.mm.plugin.sns.ad.helper.randompickcard.PickCardAnimBuilder");
            animatorSet2 = animatorSet3;
        }
        if (animatorSet2 != null) {
            ImageView imageViewD2 = c0Var.d();
            if (imageViewD2 != null) {
                qVar.a(imageViewD2, animatorSet2);
            }
            animatorSet2.setStartDelay(j16);
            animatorSet2.addListener(new l());
            arrayList.add(animatorSet2);
        }
        ImageView imageViewA = c0Var.a();
        if (imageViewA != null) {
            ObjectAnimator objectAnimatorOfFloat7 = ObjectAnimator.ofFloat(imageViewA, "alpha", 0.2f, 0.7f);
            objectAnimatorOfFloat7.setDuration(333L);
            ObjectAnimator objectAnimatorOfFloat8 = ObjectAnimator.ofFloat(imageViewA, "alpha", 0.7f, 0.2f);
            objectAnimatorOfFloat8.setDuration(500L);
            objectAnimatorOfFloat8.setStartDelay(2167L);
            AnimatorSet animatorSet4 = new AnimatorSet();
            qVar.a(imageViewA, animatorSet4);
            animatorSet4.playSequentially(objectAnimatorOfFloat7, objectAnimatorOfFloat8);
            animatorSet4.setStartDelay(j16);
            animatorSet4.addListener(new m());
            arrayList.add(animatorSet4);
        }
        SnsMethodCalculate.markEndTimeMs("createUnPickedCardCycleAnim", "com.tencent.mm.plugin.sns.ad.helper.randompickcard.PickCardAnimBuilder");
        return arrayList;
    }

    public final Animator f(View view) {
        SnsMethodCalculate.markStartTimeMs("getAttachedAnim", "com.tencent.mm.plugin.sns.ad.helper.randompickcard.PickCardAnimBuilder");
        kotlin.jvm.internal.o.g(view, "<this>");
        Object tag = view.getTag(R.id.r0t);
        Animator animator = tag instanceof Animator ? (Animator) tag : null;
        SnsMethodCalculate.markEndTimeMs("getAttachedAnim", "com.tencent.mm.plugin.sns.ad.helper.randompickcard.PickCardAnimBuilder");
        return animator;
    }

    public final Animator g(List list) {
        SnsMethodCalculate.markStartTimeMs("startUnPickedAnim", "com.tencent.mm.plugin.sns.ad.helper.randompickcard.PickCardAnimBuilder");
        int i16 = 0;
        if (list == null || list.isEmpty()) {
            SnsMethodCalculate.markEndTimeMs("startUnPickedAnim", "com.tencent.mm.plugin.sns.ad.helper.randompickcard.PickCardAnimBuilder");
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            int i17 = i16 + 1;
            if (i16 < 0) {
                ph5.c0.p();
                throw null;
            }
            c0 c0Var = (c0) obj;
            List listE = f348820a.e(i16 * 133, 0.0f, c0Var);
            ImageView imageViewD = c0Var.d();
            if (imageViewD != null) {
                imageViewD.setAlpha(1.0f);
            }
            arrayList.addAll(listE);
            i16 = i17;
        }
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playTogether(arrayList);
        animatorSet.start();
        SnsMethodCalculate.markEndTimeMs("startUnPickedAnim", "com.tencent.mm.plugin.sns.ad.helper.randompickcard.PickCardAnimBuilder");
        return animatorSet;
    }
}
