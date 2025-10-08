package dt3;

import android.animation.ValueAnimator;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import kotlin.jvm.internal.o;

/* loaded from: classes4.dex */
public final class e implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ g f216001d;

    public e(g gVar) {
        this.f216001d = gVar;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        SnsMethodCalculate.markStartTimeMs("onAnimationUpdate", "com.tencent.mm.plugin.sns.ad.landingpage.ui.animation.AdHalfScreenShrinkAnimation$1");
        o.g(valueAnimator, "valueAnimator");
        Object animatedValue = valueAnimator.getAnimatedValue();
        Float f16 = animatedValue instanceof Float ? (Float) animatedValue : null;
        if (f16 == null) {
            SnsMethodCalculate.markEndTimeMs("onAnimationUpdate", "com.tencent.mm.plugin.sns.ad.landingpage.ui.animation.AdHalfScreenShrinkAnimation$1");
            return;
        }
        float fFloatValue = f16.floatValue();
        boolean z16 = fFloatValue == 0.0f;
        g gVar = this.f216001d;
        if (!z16) {
            ViewGroup.LayoutParams layoutParams = g.f(gVar).getLayoutParams();
            FrameLayout.LayoutParams layoutParams2 = layoutParams instanceof FrameLayout.LayoutParams ? (FrameLayout.LayoutParams) layoutParams : null;
            if (layoutParams2 == null) {
                SnsMethodCalculate.markEndTimeMs("onAnimationUpdate", "com.tencent.mm.plugin.sns.ad.landingpage.ui.animation.AdHalfScreenShrinkAnimation$1");
                return;
            }
            ViewParent parent = g.f(gVar).getParent();
            if ((parent instanceof ViewGroup ? (ViewGroup) parent : null) == null) {
                SnsMethodCalculate.markEndTimeMs("onAnimationUpdate", "com.tencent.mm.plugin.sns.ad.landingpage.ui.animation.AdHalfScreenShrinkAnimation$1");
                return;
            }
            SnsMethodCalculate.markStartTimeMs("access$getTargetWidth$p$s1957697529", "com.tencent.mm.plugin.sns.ad.landingpage.ui.animation.AdHalfScreenShrinkAnimation");
            int i16 = gVar.f284707l;
            SnsMethodCalculate.markEndTimeMs("access$getTargetWidth$p$s1957697529", "com.tencent.mm.plugin.sns.ad.landingpage.ui.animation.AdHalfScreenShrinkAnimation");
            SnsMethodCalculate.markStartTimeMs("access$getWidthDelta$p$s1957697529", "com.tencent.mm.plugin.sns.ad.landingpage.ui.animation.AdHalfScreenShrinkAnimation");
            int i17 = gVar.f284705j;
            SnsMethodCalculate.markEndTimeMs("access$getWidthDelta$p$s1957697529", "com.tencent.mm.plugin.sns.ad.landingpage.ui.animation.AdHalfScreenShrinkAnimation");
            float f17 = i16 - (i17 * fFloatValue);
            SnsMethodCalculate.markStartTimeMs("access$getTargetHeight$p$s1957697529", "com.tencent.mm.plugin.sns.ad.landingpage.ui.animation.AdHalfScreenShrinkAnimation");
            int i18 = gVar.f284706k;
            SnsMethodCalculate.markEndTimeMs("access$getTargetHeight$p$s1957697529", "com.tencent.mm.plugin.sns.ad.landingpage.ui.animation.AdHalfScreenShrinkAnimation");
            SnsMethodCalculate.markStartTimeMs("access$getHeightDelta$p$s1957697529", "com.tencent.mm.plugin.sns.ad.landingpage.ui.animation.AdHalfScreenShrinkAnimation");
            int i19 = gVar.f284704i;
            SnsMethodCalculate.markEndTimeMs("access$getHeightDelta$p$s1957697529", "com.tencent.mm.plugin.sns.ad.landingpage.ui.animation.AdHalfScreenShrinkAnimation");
            float f18 = i18 - (i19 * fFloatValue);
            SnsMethodCalculate.markStartTimeMs("access$getTargetLeft$p$s1957697529", "com.tencent.mm.plugin.sns.ad.landingpage.ui.animation.AdHalfScreenShrinkAnimation");
            int i26 = gVar.f284708m;
            SnsMethodCalculate.markEndTimeMs("access$getTargetLeft$p$s1957697529", "com.tencent.mm.plugin.sns.ad.landingpage.ui.animation.AdHalfScreenShrinkAnimation");
            SnsMethodCalculate.markStartTimeMs("access$getThumb_left$p$s1957697529", "com.tencent.mm.plugin.sns.ad.landingpage.ui.animation.AdHalfScreenShrinkAnimation");
            int i27 = gVar.f284700e;
            SnsMethodCalculate.markEndTimeMs("access$getThumb_left$p$s1957697529", "com.tencent.mm.plugin.sns.ad.landingpage.ui.animation.AdHalfScreenShrinkAnimation");
            SnsMethodCalculate.markStartTimeMs("access$getTargetLeft$p$s1957697529", "com.tencent.mm.plugin.sns.ad.landingpage.ui.animation.AdHalfScreenShrinkAnimation");
            int i28 = gVar.f284708m;
            SnsMethodCalculate.markEndTimeMs("access$getTargetLeft$p$s1957697529", "com.tencent.mm.plugin.sns.ad.landingpage.ui.animation.AdHalfScreenShrinkAnimation");
            layoutParams2.leftMargin = (int) (i26 + ((i27 - i28) * fFloatValue));
            SnsMethodCalculate.markStartTimeMs("access$getTargetTop$p$s1957697529", "com.tencent.mm.plugin.sns.ad.landingpage.ui.animation.AdHalfScreenShrinkAnimation");
            int i29 = gVar.f284709n;
            SnsMethodCalculate.markEndTimeMs("access$getTargetTop$p$s1957697529", "com.tencent.mm.plugin.sns.ad.landingpage.ui.animation.AdHalfScreenShrinkAnimation");
            SnsMethodCalculate.markStartTimeMs("access$getThumb_top$p$s1957697529", "com.tencent.mm.plugin.sns.ad.landingpage.ui.animation.AdHalfScreenShrinkAnimation");
            int i36 = gVar.f284701f;
            SnsMethodCalculate.markEndTimeMs("access$getThumb_top$p$s1957697529", "com.tencent.mm.plugin.sns.ad.landingpage.ui.animation.AdHalfScreenShrinkAnimation");
            SnsMethodCalculate.markStartTimeMs("access$getTargetTop$p$s1957697529", "com.tencent.mm.plugin.sns.ad.landingpage.ui.animation.AdHalfScreenShrinkAnimation");
            int i37 = gVar.f284709n;
            SnsMethodCalculate.markEndTimeMs("access$getTargetTop$p$s1957697529", "com.tencent.mm.plugin.sns.ad.landingpage.ui.animation.AdHalfScreenShrinkAnimation");
            layoutParams2.topMargin = (int) (i29 + ((i36 - i37) * fFloatValue));
            layoutParams2.rightMargin = (int) ((r3.getWidth() - f17) - layoutParams2.leftMargin);
            layoutParams2.bottomMargin = (int) ((r3.getHeight() - f18) - layoutParams2.topMargin);
            layoutParams2.width = (int) f17;
            layoutParams2.height = (int) f18;
            g.f(gVar).setLayoutParams(layoutParams2);
        }
        if (g.e(gVar) != null) {
            g.e(gVar).b(fFloatValue);
        }
        SnsMethodCalculate.markEndTimeMs("onAnimationUpdate", "com.tencent.mm.plugin.sns.ad.landingpage.ui.animation.AdHalfScreenShrinkAnimation$1");
    }
}
