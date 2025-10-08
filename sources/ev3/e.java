package ev3;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes4.dex */
public final class e extends AnimatorListenerAdapter {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ u f224239d;

    public e(u uVar) {
        this.f224239d = uVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animation) {
        SnsMethodCalculate.markStartTimeMs("onAnimationEnd", "com.tencent.mm.plugin.sns.ad.widget.adbrandtopic.AdBrandTopicComponent$doInitAnim$animatorSet$1$1");
        kotlin.jvm.internal.o.g(animation, "animation");
        u uVar = this.f224239d;
        View viewX = u.x(uVar);
        if (viewX != null) {
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(viewX, arrayList.toArray(), "com/tencent/mm/plugin/sns/ad/widget/adbrandtopic/AdBrandTopicComponent$doInitAnim$animatorSet$1$1", "onAnimationEnd", "(Landroid/animation/Animator;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewX.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(viewX, "com/tencent/mm/plugin/sns/ad/widget/adbrandtopic/AdBrandTopicComponent$doInitAnim$animatorSet$1$1", "onAnimationEnd", "(Landroid/animation/Animator;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        View viewX2 = u.x(uVar);
        if (viewX2 != null) {
            ArrayList arrayList2 = new ArrayList();
            ThreadLocal threadLocal2 = je0.c.f279565a;
            arrayList2.add(Float.valueOf(1.0f));
            Collections.reverse(arrayList2);
            ie0.a.d(viewX2, arrayList2.toArray(), "com/tencent/mm/plugin/sns/ad/widget/adbrandtopic/AdBrandTopicComponent$doInitAnim$animatorSet$1$1", "onAnimationEnd", "(Landroid/animation/Animator;)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
            viewX2.setAlpha(((Float) arrayList2.get(0)).floatValue());
            ie0.a.f(viewX2, "com/tencent/mm/plugin/sns/ad/widget/adbrandtopic/AdBrandTopicComponent$doInitAnim$animatorSet$1$1", "onAnimationEnd", "(Landroid/animation/Animator;)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
        }
        SnsMethodCalculate.markEndTimeMs("onAnimationEnd", "com.tencent.mm.plugin.sns.ad.widget.adbrandtopic.AdBrandTopicComponent$doInitAnim$animatorSet$1$1");
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationStart(Animator animation) {
        SnsMethodCalculate.markStartTimeMs("onAnimationStart", "com.tencent.mm.plugin.sns.ad.widget.adbrandtopic.AdBrandTopicComponent$doInitAnim$animatorSet$1$1");
        kotlin.jvm.internal.o.g(animation, "animation");
        u uVar = this.f224239d;
        View viewX = u.x(uVar);
        if (viewX != null) {
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(0);
            Collections.reverse(arrayList);
            ie0.a.d(viewX, arrayList.toArray(), "com/tencent/mm/plugin/sns/ad/widget/adbrandtopic/AdBrandTopicComponent$doInitAnim$animatorSet$1$1", "onAnimationStart", "(Landroid/animation/Animator;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewX.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(viewX, "com/tencent/mm/plugin/sns/ad/widget/adbrandtopic/AdBrandTopicComponent$doInitAnim$animatorSet$1$1", "onAnimationStart", "(Landroid/animation/Animator;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        SnsMethodCalculate.markStartTimeMs("access$getMRightMaskView", "com.tencent.mm.plugin.sns.ad.widget.adbrandtopic.AdBrandTopicComponent");
        View viewD = uVar.D();
        SnsMethodCalculate.markEndTimeMs("access$getMRightMaskView", "com.tencent.mm.plugin.sns.ad.widget.adbrandtopic.AdBrandTopicComponent");
        if (viewD != null) {
            ArrayList arrayList2 = new ArrayList();
            ThreadLocal threadLocal2 = je0.c.f279565a;
            arrayList2.add(0);
            Collections.reverse(arrayList2);
            ie0.a.d(viewD, arrayList2.toArray(), "com/tencent/mm/plugin/sns/ad/widget/adbrandtopic/AdBrandTopicComponent$doInitAnim$animatorSet$1$1", "onAnimationStart", "(Landroid/animation/Animator;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewD.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(viewD, "com/tencent/mm/plugin/sns/ad/widget/adbrandtopic/AdBrandTopicComponent$doInitAnim$animatorSet$1$1", "onAnimationStart", "(Landroid/animation/Animator;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        SnsMethodCalculate.markStartTimeMs("access$setMInStayRight$p", "com.tencent.mm.plugin.sns.ad.widget.adbrandtopic.AdBrandTopicComponent");
        uVar.I = true;
        SnsMethodCalculate.markEndTimeMs("access$setMInStayRight$p", "com.tencent.mm.plugin.sns.ad.widget.adbrandtopic.AdBrandTopicComponent");
        SnsMethodCalculate.markEndTimeMs("onAnimationStart", "com.tencent.mm.plugin.sns.ad.widget.adbrandtopic.AdBrandTopicComponent$doInitAnim$animatorSet$1$1");
    }
}
