package o91;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.app.Activity;

/* loaded from: classes6.dex */
public final class a0 extends AnimatorListenerAdapter {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.plugin.appbrand.y f317372d;

    public a0(com.tencent.mm.plugin.appbrand.y yVar) {
        this.f317372d = yVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animation) {
        kotlin.jvm.internal.o.g(animation, "animation");
        Activity activityA = mt4.a.a(this.f317372d.getContext());
        if (activityA != null) {
            s35.m.b(activityA).e();
        }
    }
}
