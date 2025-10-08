package ly3;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes4.dex */
public class c1 extends AnimatorListenerAdapter {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ d1 f301328d;

    public c1(d1 d1Var) {
        this.f301328d = d1Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animator) {
        SnsMethodCalculate.markStartTimeMs("onAnimationEnd", "com.tencent.mm.plugin.sns.ui.animation.timeline.SlideFullCardItemAdClickAnimation$3");
        m2.j("MicroMsg.SlideFullCardItemAdClickAnimation", "onAnimation end", null);
        d1.b(this.f301328d).J0.setScaleX(1.0f);
        d1.b(this.f301328d).J0.setScaleY(1.0f);
        d1.b(this.f301328d).J0.setAlpha(1.0f);
        x xVar = this.f301328d.f301410b;
        if (xVar != null) {
            xVar.onAnimationEnd();
        }
        d1.b(this.f301328d).f159399w0 = false;
        SnsMethodCalculate.markEndTimeMs("onAnimationEnd", "com.tencent.mm.plugin.sns.ui.animation.timeline.SlideFullCardItemAdClickAnimation$3");
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationStart(Animator animator) {
        SnsMethodCalculate.markStartTimeMs("onAnimationStart", "com.tencent.mm.plugin.sns.ui.animation.timeline.SlideFullCardItemAdClickAnimation$3");
        m2.j("MicroMsg.SlideFullCardItemAdClickAnimation", "onAnimation start", null);
        x xVar = this.f301328d.f301410b;
        if (xVar != null) {
            xVar.onAnimationStart();
        }
        SnsMethodCalculate.markEndTimeMs("onAnimationStart", "com.tencent.mm.plugin.sns.ui.animation.timeline.SlideFullCardItemAdClickAnimation$3");
    }
}
