package cb1;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.appbrand.AppBrandRuntime;

/* loaded from: classes8.dex */
public final class h1 extends AnimatorListenerAdapter {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ LinearLayout f21549d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ q1 f21550e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ r1 f21551f;

    public h1(LinearLayout linearLayout, q1 q1Var, r1 r1Var) {
        this.f21549d = linearLayout;
        this.f21550e = q1Var;
        this.f21551f = r1Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animation) {
        kotlin.jvm.internal.o.g(animation, "animation");
        super.onAnimationEnd(animation);
        q1 q1Var = this.f21550e;
        AppBrandRuntime runtime = q1Var.f21647d;
        kotlin.jvm.internal.o.g(runtime, "runtime");
        View viewA = runtime.f70493y.a(R.id.e5d);
        TextView textView = viewA instanceof TextView ? (TextView) viewA : null;
        r1 r1Var = this.f21551f;
        if (textView != null) {
            textView.setText(r1Var.f21655a);
        }
        q1.b(q1Var);
        if (r1Var.f21660f) {
            this.f21549d.setBackgroundResource(R.drawable.f37579yj);
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationStart(Animator animation) {
        kotlin.jvm.internal.o.g(animation, "animation");
        super.onAnimationStart(animation);
        this.f21549d.setVisibility(0);
        q1 q1Var = this.f21550e;
        q1Var.f21647d.f70493y.l();
        oh5.g gVar = q1.f21646h;
        com.tencent.mm.sdk.platformtools.m2.j("CapsuleTipsAnimator", "animateShow-> onAnimationStart ->reportCapsuleTipsMutation", null);
        q1Var.f21647d.b1(true, this.f21551f.f21659e);
    }
}
