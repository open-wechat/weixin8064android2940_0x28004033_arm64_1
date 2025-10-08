package rs3;

import android.animation.Animator;
import com.tencent.mm.plugin.sns.ad.landingpage.halfscreen.ScrollableFrameLayout;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes4.dex */
public final class u implements Animator.AnimatorListener {

    /* renamed from: d */
    public final /* synthetic */ ScrollableFrameLayout f349234d;

    /* renamed from: e */
    public final /* synthetic */ di5.q f349235e;

    /* renamed from: f */
    public final /* synthetic */ o f349236f;

    /* renamed from: g */
    public final /* synthetic */ float f349237g;

    public u(ScrollableFrameLayout scrollableFrameLayout, di5.q qVar, o oVar, float f16) {
        this.f349234d = scrollableFrameLayout;
        this.f349235e = qVar;
        this.f349236f = oVar;
        this.f349237g = f16;
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationCancel(Animator animation) {
        SnsMethodCalculate.markStartTimeMs("onAnimationCancel", "com.tencent.mm.plugin.sns.ad.landingpage.halfscreen.ScrollableFrameLayout$doAnimation$1$1");
        kotlin.jvm.internal.o.g(animation, "animation");
        SnsMethodCalculate.markEndTimeMs("onAnimationCancel", "com.tencent.mm.plugin.sns.ad.landingpage.halfscreen.ScrollableFrameLayout$doAnimation$1$1");
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animation) {
        SnsMethodCalculate.markStartTimeMs("onAnimationEnd", "com.tencent.mm.plugin.sns.ad.landingpage.halfscreen.ScrollableFrameLayout$doAnimation$1$1");
        kotlin.jvm.internal.o.g(animation, "animation");
        int i16 = ScrollableFrameLayout.f153339w;
        SnsMethodCalculate.markStartTimeMs("access$setDoingPropertyAnimation$p", "com.tencent.mm.plugin.sns.ad.landingpage.halfscreen.ScrollableFrameLayout");
        this.f349234d.f153347q = false;
        SnsMethodCalculate.markEndTimeMs("access$setDoingPropertyAnimation$p", "com.tencent.mm.plugin.sns.ad.landingpage.halfscreen.ScrollableFrameLayout");
        StringBuilder sb6 = new StringBuilder("onAnimationEnd the translationY  ");
        float f16 = this.f349237g;
        sb6.append(f16);
        m2.j("ScrollableFrameLayout", sb6.toString(), null);
        di5.q qVar = this.f349235e;
        if (qVar != null) {
            qVar.invoke(this.f349236f, 1, Float.valueOf(f16));
        }
        SnsMethodCalculate.markEndTimeMs("onAnimationEnd", "com.tencent.mm.plugin.sns.ad.landingpage.halfscreen.ScrollableFrameLayout$doAnimation$1$1");
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationRepeat(Animator animation) {
        SnsMethodCalculate.markStartTimeMs("onAnimationRepeat", "com.tencent.mm.plugin.sns.ad.landingpage.halfscreen.ScrollableFrameLayout$doAnimation$1$1");
        kotlin.jvm.internal.o.g(animation, "animation");
        SnsMethodCalculate.markEndTimeMs("onAnimationRepeat", "com.tencent.mm.plugin.sns.ad.landingpage.halfscreen.ScrollableFrameLayout$doAnimation$1$1");
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationStart(Animator animation) {
        SnsMethodCalculate.markStartTimeMs("onAnimationStart", "com.tencent.mm.plugin.sns.ad.landingpage.halfscreen.ScrollableFrameLayout$doAnimation$1$1");
        kotlin.jvm.internal.o.g(animation, "animation");
        int i16 = ScrollableFrameLayout.f153339w;
        SnsMethodCalculate.markStartTimeMs("access$setDoingPropertyAnimation$p", "com.tencent.mm.plugin.sns.ad.landingpage.halfscreen.ScrollableFrameLayout");
        this.f349234d.f153347q = true;
        SnsMethodCalculate.markEndTimeMs("access$setDoingPropertyAnimation$p", "com.tencent.mm.plugin.sns.ad.landingpage.halfscreen.ScrollableFrameLayout");
        di5.q qVar = this.f349235e;
        if (qVar != null) {
            qVar.invoke(this.f349236f, 0, Float.valueOf(0.0f));
        }
        SnsMethodCalculate.markEndTimeMs("onAnimationStart", "com.tencent.mm.plugin.sns.ad.landingpage.halfscreen.ScrollableFrameLayout$doAnimation$1$1");
    }
}
