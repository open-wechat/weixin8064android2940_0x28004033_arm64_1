package uu3;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public final class k4 extends AnimatorListenerAdapter {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.f0 f375877d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ a1 f375878e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.c0 f375879f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ AnimatorSet f375880g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ Animator f375881h;

    public k4(kotlin.jvm.internal.f0 f0Var, a1 a1Var, kotlin.jvm.internal.c0 c0Var, AnimatorSet animatorSet, Animator animator) {
        this.f375877d = f0Var;
        this.f375878e = a1Var;
        this.f375879f = c0Var;
        this.f375880g = animatorSet;
        this.f375881h = animator;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationCancel(Animator animation) {
        SnsMethodCalculate.markStartTimeMs("onAnimationCancel", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicViewUtils$processCustomRepeatAnimation$animatorSet$1$1");
        kotlin.jvm.internal.o.g(animation, "animation");
        this.f375879f.f292771d = true;
        com.tencent.mm.sdk.platformtools.m2.j("DynamicView.Utils", "onAnimationCancel, anim: " + this.f375881h + ", animId:" + this.f375878e.a().optString("animationId"), null);
        SnsMethodCalculate.markEndTimeMs("onAnimationCancel", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicViewUtils$processCustomRepeatAnimation$animatorSet$1$1");
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animation) {
        SnsMethodCalculate.markStartTimeMs("onAnimationEnd", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicViewUtils$processCustomRepeatAnimation$animatorSet$1$1");
        kotlin.jvm.internal.o.g(animation, "animation");
        kotlin.jvm.internal.f0 f0Var = this.f375877d;
        f0Var.f292775d++;
        int iOptInt = this.f375878e.a().optInt("repeat-count");
        if (iOptInt == 0) {
            iOptInt = Integer.MAX_VALUE;
        }
        if (f0Var.f292775d < iOptInt && !this.f375879f.f292771d) {
            this.f375880g.start();
        }
        SnsMethodCalculate.markEndTimeMs("onAnimationEnd", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicViewUtils$processCustomRepeatAnimation$animatorSet$1$1");
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationStart(Animator animation) {
        SnsMethodCalculate.markStartTimeMs("onAnimationStart", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicViewUtils$processCustomRepeatAnimation$animatorSet$1$1");
        kotlin.jvm.internal.o.g(animation, "animation");
        com.tencent.mm.sdk.platformtools.m2.j("DynamicView.Utils", "onAnimationStart, anim: " + this.f375881h + ", animId:" + this.f375878e.a().optString("animationId"), null);
        SnsMethodCalculate.markEndTimeMs("onAnimationStart", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicViewUtils$processCustomRepeatAnimation$animatorSet$1$1");
    }
}
