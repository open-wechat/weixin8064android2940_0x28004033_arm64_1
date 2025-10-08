package cb1;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.widget.LinearLayout;
import com.tencent.mm.plugin.appbrand.AppBrandRuntime;

/* loaded from: classes8.dex */
public final class g1 extends AnimatorListenerAdapter {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ q1 f21545d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ LinearLayout f21546e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ r1 f21547f;

    public g1(q1 q1Var, LinearLayout linearLayout, r1 r1Var) {
        this.f21545d = q1Var;
        this.f21546e = linearLayout;
        this.f21547f = r1Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animation) {
        int i16;
        kotlin.jvm.internal.o.g(animation, "animation");
        super.onAnimationEnd(animation);
        q1 q1Var = this.f21545d;
        q1Var.f21647d.f70493y.k();
        this.f21546e.setVisibility(8);
        q1Var.f21647d.f70493y.d().f85783h = false;
        q1.b(q1Var);
        oh5.g gVar = q1.f21646h;
        com.tencent.mm.sdk.platformtools.m2.j("CapsuleTipsAnimator", "animateShow-> onAnimationEnd ->reportCapsuleTipsMutation", null);
        AppBrandRuntime appBrandRuntime = q1Var.f21647d;
        r1 r1Var = this.f21547f;
        if (r1Var != null) {
            i16 = r1Var.f21659e;
        } else {
            z0 z0Var = z0.f21722e;
            i16 = 0;
        }
        appBrandRuntime.b1(false, i16);
    }
}
