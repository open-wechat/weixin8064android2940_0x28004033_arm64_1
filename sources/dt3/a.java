package dt3;

import android.animation.ValueAnimator;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import kotlin.jvm.internal.o;

/* loaded from: classes4.dex */
public final class a implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ d f215998d;

    public a(d dVar) {
        this.f215998d = dVar;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        SnsMethodCalculate.markStartTimeMs("onAnimationUpdate", "com.tencent.mm.plugin.sns.ad.landingpage.ui.animation.AdHalfScreenExpandAnimation$1");
        o.g(valueAnimator, "valueAnimator");
        Object animatedValue = valueAnimator.getAnimatedValue();
        Float f16 = animatedValue instanceof Float ? (Float) animatedValue : null;
        if (f16 == null) {
            SnsMethodCalculate.markEndTimeMs("onAnimationUpdate", "com.tencent.mm.plugin.sns.ad.landingpage.ui.animation.AdHalfScreenExpandAnimation$1");
            return;
        }
        float fFloatValue = f16.floatValue();
        boolean z16 = fFloatValue == 1.0f;
        d dVar = this.f215998d;
        if (!z16) {
            ViewGroup.LayoutParams layoutParams = d.f(dVar).getLayoutParams();
            FrameLayout.LayoutParams layoutParams2 = layoutParams instanceof FrameLayout.LayoutParams ? (FrameLayout.LayoutParams) layoutParams : null;
            if (layoutParams2 == null) {
                SnsMethodCalculate.markEndTimeMs("onAnimationUpdate", "com.tencent.mm.plugin.sns.ad.landingpage.ui.animation.AdHalfScreenExpandAnimation$1");
                return;
            }
            ViewParent parent = d.f(dVar).getParent();
            if ((parent instanceof ViewGroup ? (ViewGroup) parent : null) == null) {
                SnsMethodCalculate.markEndTimeMs("onAnimationUpdate", "com.tencent.mm.plugin.sns.ad.landingpage.ui.animation.AdHalfScreenExpandAnimation$1");
                return;
            }
            SnsMethodCalculate.markStartTimeMs("access$getTargetWidth$p$s-537423224", "com.tencent.mm.plugin.sns.ad.landingpage.ui.animation.AdHalfScreenExpandAnimation");
            int i16 = dVar.f284707l;
            SnsMethodCalculate.markEndTimeMs("access$getTargetWidth$p$s-537423224", "com.tencent.mm.plugin.sns.ad.landingpage.ui.animation.AdHalfScreenExpandAnimation");
            SnsMethodCalculate.markStartTimeMs("access$getWidthDelta$p$s-537423224", "com.tencent.mm.plugin.sns.ad.landingpage.ui.animation.AdHalfScreenExpandAnimation");
            int i17 = dVar.f284705j;
            SnsMethodCalculate.markEndTimeMs("access$getWidthDelta$p$s-537423224", "com.tencent.mm.plugin.sns.ad.landingpage.ui.animation.AdHalfScreenExpandAnimation");
            float f17 = i16 - (i17 * fFloatValue);
            SnsMethodCalculate.markStartTimeMs("access$getTargetHeight$p$s-537423224", "com.tencent.mm.plugin.sns.ad.landingpage.ui.animation.AdHalfScreenExpandAnimation");
            int i18 = dVar.f284706k;
            SnsMethodCalculate.markEndTimeMs("access$getTargetHeight$p$s-537423224", "com.tencent.mm.plugin.sns.ad.landingpage.ui.animation.AdHalfScreenExpandAnimation");
            SnsMethodCalculate.markStartTimeMs("access$getHeightDelta$p$s-537423224", "com.tencent.mm.plugin.sns.ad.landingpage.ui.animation.AdHalfScreenExpandAnimation");
            int i19 = dVar.f284704i;
            SnsMethodCalculate.markEndTimeMs("access$getHeightDelta$p$s-537423224", "com.tencent.mm.plugin.sns.ad.landingpage.ui.animation.AdHalfScreenExpandAnimation");
            float f18 = i18 - (i19 * fFloatValue);
            SnsMethodCalculate.markStartTimeMs("access$getThumb_left$p$s-537423224", "com.tencent.mm.plugin.sns.ad.landingpage.ui.animation.AdHalfScreenExpandAnimation");
            int i26 = dVar.f284700e;
            SnsMethodCalculate.markEndTimeMs("access$getThumb_left$p$s-537423224", "com.tencent.mm.plugin.sns.ad.landingpage.ui.animation.AdHalfScreenExpandAnimation");
            SnsMethodCalculate.markStartTimeMs("access$getTargetLeft$p$s-537423224", "com.tencent.mm.plugin.sns.ad.landingpage.ui.animation.AdHalfScreenExpandAnimation");
            int i27 = dVar.f284708m;
            SnsMethodCalculate.markEndTimeMs("access$getTargetLeft$p$s-537423224", "com.tencent.mm.plugin.sns.ad.landingpage.ui.animation.AdHalfScreenExpandAnimation");
            int i28 = (int) ((i26 - i27) * fFloatValue);
            SnsMethodCalculate.markStartTimeMs("access$getTargetLeft$p$s-537423224", "com.tencent.mm.plugin.sns.ad.landingpage.ui.animation.AdHalfScreenExpandAnimation");
            int i29 = dVar.f284708m;
            SnsMethodCalculate.markEndTimeMs("access$getTargetLeft$p$s-537423224", "com.tencent.mm.plugin.sns.ad.landingpage.ui.animation.AdHalfScreenExpandAnimation");
            layoutParams2.leftMargin = i28 + i29;
            SnsMethodCalculate.markStartTimeMs("access$getThumb_top$p$s-537423224", "com.tencent.mm.plugin.sns.ad.landingpage.ui.animation.AdHalfScreenExpandAnimation");
            int i36 = dVar.f284701f;
            SnsMethodCalculate.markEndTimeMs("access$getThumb_top$p$s-537423224", "com.tencent.mm.plugin.sns.ad.landingpage.ui.animation.AdHalfScreenExpandAnimation");
            SnsMethodCalculate.markStartTimeMs("access$getTargetTop$p$s-537423224", "com.tencent.mm.plugin.sns.ad.landingpage.ui.animation.AdHalfScreenExpandAnimation");
            int i37 = dVar.f284709n;
            SnsMethodCalculate.markEndTimeMs("access$getTargetTop$p$s-537423224", "com.tencent.mm.plugin.sns.ad.landingpage.ui.animation.AdHalfScreenExpandAnimation");
            int i38 = (int) ((i36 - i37) * fFloatValue);
            SnsMethodCalculate.markStartTimeMs("access$getTargetTop$p$s-537423224", "com.tencent.mm.plugin.sns.ad.landingpage.ui.animation.AdHalfScreenExpandAnimation");
            int i39 = dVar.f284709n;
            SnsMethodCalculate.markEndTimeMs("access$getTargetTop$p$s-537423224", "com.tencent.mm.plugin.sns.ad.landingpage.ui.animation.AdHalfScreenExpandAnimation");
            layoutParams2.topMargin = i38 + i39;
            layoutParams2.rightMargin = (int) ((r3.getWidth() - f17) - layoutParams2.leftMargin);
            layoutParams2.bottomMargin = (int) ((r3.getHeight() - f18) - layoutParams2.topMargin);
            layoutParams2.width = (int) f17;
            layoutParams2.height = (int) f18;
            d.f(dVar).setLayoutParams(layoutParams2);
        }
        if (d.e(dVar) != null) {
            d.e(dVar).b(fFloatValue);
        }
        SnsMethodCalculate.markEndTimeMs("onAnimationUpdate", "com.tencent.mm.plugin.sns.ad.landingpage.ui.animation.AdHalfScreenExpandAnimation$1");
    }
}
