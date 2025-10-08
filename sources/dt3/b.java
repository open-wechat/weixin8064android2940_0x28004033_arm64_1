package dt3;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import java.util.ArrayList;
import java.util.Collections;
import kotlin.jvm.internal.o;

/* loaded from: classes4.dex */
public final class b extends AnimatorListenerAdapter {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ d f215999d;

    public b(d dVar) {
        this.f215999d = dVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animation) {
        SnsMethodCalculate.markStartTimeMs("onAnimationEnd", "com.tencent.mm.plugin.sns.ad.landingpage.ui.animation.AdHalfScreenExpandAnimation$2");
        o.g(animation, "animation");
        d dVar = this.f215999d;
        if (d.e(dVar) != null) {
            d.e(dVar).onAnimationEnd();
        }
        SnsMethodCalculate.markEndTimeMs("onAnimationEnd", "com.tencent.mm.plugin.sns.ad.landingpage.ui.animation.AdHalfScreenExpandAnimation$2");
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationStart(Animator animation) {
        SnsMethodCalculate.markStartTimeMs("onAnimationStart", "com.tencent.mm.plugin.sns.ad.landingpage.ui.animation.AdHalfScreenExpandAnimation$2");
        o.g(animation, "animation");
        d dVar = this.f215999d;
        if (d.e(dVar) != null) {
            d.e(dVar).onAnimationStart();
        }
        ViewGroup.LayoutParams layoutParams = d.f(dVar).getLayoutParams();
        FrameLayout.LayoutParams layoutParams2 = layoutParams instanceof FrameLayout.LayoutParams ? (FrameLayout.LayoutParams) layoutParams : null;
        if (layoutParams2 == null) {
            SnsMethodCalculate.markEndTimeMs("onAnimationStart", "com.tencent.mm.plugin.sns.ad.landingpage.ui.animation.AdHalfScreenExpandAnimation$2");
            return;
        }
        ViewParent parent = d.f(dVar).getParent();
        ViewGroup viewGroup = parent instanceof ViewGroup ? (ViewGroup) parent : null;
        if (viewGroup == null) {
            SnsMethodCalculate.markEndTimeMs("onAnimationStart", "com.tencent.mm.plugin.sns.ad.landingpage.ui.animation.AdHalfScreenExpandAnimation$2");
            return;
        }
        SnsMethodCalculate.markStartTimeMs("access$getTargetWidth$p$s-537423224", "com.tencent.mm.plugin.sns.ad.landingpage.ui.animation.AdHalfScreenExpandAnimation");
        int i16 = dVar.f284707l;
        SnsMethodCalculate.markEndTimeMs("access$getTargetWidth$p$s-537423224", "com.tencent.mm.plugin.sns.ad.landingpage.ui.animation.AdHalfScreenExpandAnimation");
        SnsMethodCalculate.markStartTimeMs("access$getWidthDelta$p$s-537423224", "com.tencent.mm.plugin.sns.ad.landingpage.ui.animation.AdHalfScreenExpandAnimation");
        int i17 = dVar.f284705j;
        SnsMethodCalculate.markEndTimeMs("access$getWidthDelta$p$s-537423224", "com.tencent.mm.plugin.sns.ad.landingpage.ui.animation.AdHalfScreenExpandAnimation");
        int i18 = i16 - i17;
        SnsMethodCalculate.markStartTimeMs("access$getTargetHeight$p$s-537423224", "com.tencent.mm.plugin.sns.ad.landingpage.ui.animation.AdHalfScreenExpandAnimation");
        int i19 = dVar.f284706k;
        SnsMethodCalculate.markEndTimeMs("access$getTargetHeight$p$s-537423224", "com.tencent.mm.plugin.sns.ad.landingpage.ui.animation.AdHalfScreenExpandAnimation");
        SnsMethodCalculate.markStartTimeMs("access$getHeightDelta$p$s-537423224", "com.tencent.mm.plugin.sns.ad.landingpage.ui.animation.AdHalfScreenExpandAnimation");
        int i26 = dVar.f284704i;
        SnsMethodCalculate.markEndTimeMs("access$getHeightDelta$p$s-537423224", "com.tencent.mm.plugin.sns.ad.landingpage.ui.animation.AdHalfScreenExpandAnimation");
        int i27 = i19 - i26;
        SnsMethodCalculate.markStartTimeMs("access$getThumb_left$p$s-537423224", "com.tencent.mm.plugin.sns.ad.landingpage.ui.animation.AdHalfScreenExpandAnimation");
        int i28 = dVar.f284700e;
        SnsMethodCalculate.markEndTimeMs("access$getThumb_left$p$s-537423224", "com.tencent.mm.plugin.sns.ad.landingpage.ui.animation.AdHalfScreenExpandAnimation");
        layoutParams2.leftMargin = i28;
        SnsMethodCalculate.markStartTimeMs("access$getThumb_top$p$s-537423224", "com.tencent.mm.plugin.sns.ad.landingpage.ui.animation.AdHalfScreenExpandAnimation");
        int i29 = dVar.f284701f;
        SnsMethodCalculate.markEndTimeMs("access$getThumb_top$p$s-537423224", "com.tencent.mm.plugin.sns.ad.landingpage.ui.animation.AdHalfScreenExpandAnimation");
        layoutParams2.topMargin = i29;
        layoutParams2.rightMargin = (viewGroup.getWidth() - i18) - layoutParams2.leftMargin;
        layoutParams2.bottomMargin = (viewGroup.getHeight() - i27) - layoutParams2.topMargin;
        layoutParams2.width = i18;
        layoutParams2.height = i27;
        d.f(dVar).setLayoutParams(layoutParams2);
        View viewF = d.f(dVar);
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(0);
        Collections.reverse(arrayList);
        ie0.a.d(viewF, arrayList.toArray(), "com/tencent/mm/plugin/sns/ad/landingpage/ui/animation/AdHalfScreenExpandAnimation$2", "onAnimationStart", "(Landroid/animation/Animator;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewF.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(viewF, "com/tencent/mm/plugin/sns/ad/landingpage/ui/animation/AdHalfScreenExpandAnimation$2", "onAnimationStart", "(Landroid/animation/Animator;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        SnsMethodCalculate.markEndTimeMs("onAnimationStart", "com.tencent.mm.plugin.sns.ad.landingpage.ui.animation.AdHalfScreenExpandAnimation$2");
    }
}
