package ky3;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes4.dex */
public class w extends AnimatorListenerAdapter {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ x f294628d;

    public w(x xVar) {
        this.f294628d = xVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animator) {
        SnsMethodCalculate.markStartTimeMs("onAnimationEnd", "com.tencent.mm.plugin.sns.ui.animation.detail.SlideFullCardItemAdDetailClickAnimation$2");
        m2.j("MicroMsg.SlideFullCardItemAdClickAnimation", "onAnimation end", null);
        x xVar = this.f294628d;
        x.b(xVar).f350750t.setScaleX(1.0f);
        x.b(xVar).f350750t.setScaleY(1.0f);
        x.b(xVar).f350750t.setAlpha(1.0f);
        ly3.x xVar2 = xVar.f294612b;
        if (xVar2 != null) {
            xVar2.onAnimationEnd();
        }
        SnsMethodCalculate.markEndTimeMs("onAnimationEnd", "com.tencent.mm.plugin.sns.ui.animation.detail.SlideFullCardItemAdDetailClickAnimation$2");
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationStart(Animator animator) {
        SnsMethodCalculate.markStartTimeMs("onAnimationStart", "com.tencent.mm.plugin.sns.ui.animation.detail.SlideFullCardItemAdDetailClickAnimation$2");
        m2.j("MicroMsg.SlideFullCardItemAdClickAnimation", "onAnimation start", null);
        ly3.x xVar = this.f294628d.f294612b;
        if (xVar != null) {
            xVar.onAnimationStart();
        }
        SnsMethodCalculate.markEndTimeMs("onAnimationStart", "com.tencent.mm.plugin.sns.ui.animation.detail.SlideFullCardItemAdDetailClickAnimation$2");
    }
}
