package ly3;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes4.dex */
public final class h extends AnimatorListenerAdapter {

    /* renamed from: d */
    public final /* synthetic */ l f301347d;

    /* renamed from: e */
    public final /* synthetic */ au3.x f301348e;

    public h(l lVar, au3.x xVar) {
        this.f301347d = lVar;
        this.f301348e = xVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationStart(Animator animation) {
        SnsMethodCalculate.markStartTimeMs("onAnimationStart", "com.tencent.mm.plugin.sns.ui.animation.timeline.AdCommonClickAnimation$2");
        kotlin.jvm.internal.o.g(animation, "animation");
        l lVar = this.f301347d;
        lVar.getClass();
        SnsMethodCalculate.markStartTimeMs("isDetail", "com.tencent.mm.plugin.sns.ui.animation.timeline.AdCommonClickAnimation");
        boolean z16 = lVar.f301367d;
        SnsMethodCalculate.markEndTimeMs("isDetail", "com.tencent.mm.plugin.sns.ui.animation.timeline.AdCommonClickAnimation");
        if (z16) {
            SnsMethodCalculate.markEndTimeMs("onAnimationStart", "com.tencent.mm.plugin.sns.ui.animation.timeline.AdCommonClickAnimation$2");
            return;
        }
        au3.x xVar = this.f301348e;
        if (!jy3.a.a(xVar.b())) {
            jy3.a.b(xVar.b(), true);
            SnsMethodCalculate.markEndTimeMs("onAnimationStart", "com.tencent.mm.plugin.sns.ui.animation.timeline.AdCommonClickAnimation$2");
            return;
        }
        m2.j("MicroMsg.AdCommonClickAnimation", "holder is busy", null);
        SnsMethodCalculate.markStartTimeMs("endAnimation", "com.tencent.mm.plugin.sns.ui.animation.timeline.AdCommonClickAnimation");
        AnimatorSet animatorSet = lVar.f301366c;
        if (animatorSet != null) {
            animatorSet.end();
        }
        SnsMethodCalculate.markEndTimeMs("endAnimation", "com.tencent.mm.plugin.sns.ui.animation.timeline.AdCommonClickAnimation");
        SnsMethodCalculate.markEndTimeMs("onAnimationStart", "com.tencent.mm.plugin.sns.ui.animation.timeline.AdCommonClickAnimation$2");
    }
}
