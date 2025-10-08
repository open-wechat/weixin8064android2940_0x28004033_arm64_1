package ly3;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes4.dex */
public final class b extends AnimatorListenerAdapter {

    /* renamed from: d */
    public final /* synthetic */ f f301322d;

    /* renamed from: e */
    public final /* synthetic */ au3.x f301323e;

    public b(f fVar, au3.x xVar) {
        this.f301322d = fVar;
        this.f301323e = xVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationStart(Animator animation) {
        SnsMethodCalculate.markStartTimeMs("onAnimationStart", "com.tencent.mm.plugin.sns.ui.animation.timeline.AdCommonBackAnimation$2");
        kotlin.jvm.internal.o.g(animation, "animation");
        f fVar = this.f301322d;
        fVar.getClass();
        SnsMethodCalculate.markStartTimeMs("isDetail", "com.tencent.mm.plugin.sns.ui.animation.timeline.AdCommonBackAnimation");
        boolean z16 = fVar.f301341d;
        SnsMethodCalculate.markEndTimeMs("isDetail", "com.tencent.mm.plugin.sns.ui.animation.timeline.AdCommonBackAnimation");
        if (z16) {
            SnsMethodCalculate.markEndTimeMs("onAnimationStart", "com.tencent.mm.plugin.sns.ui.animation.timeline.AdCommonBackAnimation$2");
            return;
        }
        au3.x xVar = this.f301323e;
        if (!jy3.a.a(xVar.b())) {
            jy3.a.b(xVar.b(), true);
            SnsMethodCalculate.markEndTimeMs("onAnimationStart", "com.tencent.mm.plugin.sns.ui.animation.timeline.AdCommonBackAnimation$2");
            return;
        }
        m2.j("MicroMsg.AdCommonBackAnimation", "holder is busy", null);
        SnsMethodCalculate.markStartTimeMs("access$getAnimatorSet$p", "com.tencent.mm.plugin.sns.ui.animation.timeline.AdCommonBackAnimation");
        SnsMethodCalculate.markEndTimeMs("access$getAnimatorSet$p", "com.tencent.mm.plugin.sns.ui.animation.timeline.AdCommonBackAnimation");
        AnimatorSet animatorSet = fVar.f301340c;
        ArrayList<Animator> childAnimations = animatorSet != null ? animatorSet.getChildAnimations() : null;
        if (childAnimations == null) {
            SnsMethodCalculate.markEndTimeMs("onAnimationStart", "com.tencent.mm.plugin.sns.ui.animation.timeline.AdCommonBackAnimation$2");
            return;
        }
        Iterator<Animator> it = childAnimations.iterator();
        while (it.hasNext()) {
            it.next().cancel();
        }
        SnsMethodCalculate.markEndTimeMs("onAnimationStart", "com.tencent.mm.plugin.sns.ui.animation.timeline.AdCommonBackAnimation$2");
    }
}
