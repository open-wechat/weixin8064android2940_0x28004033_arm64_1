package cb1;

import android.animation.Animator;
import android.animation.ValueAnimator;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.ImageView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.appbrand.AppBrandRuntime;
import com.tencent.mm.plugin.appbrand.widget.actionbar.AppBrandOptionButton;
import java.util.Map;

/* loaded from: classes8.dex */
public final class u0 extends g0 implements w0 {

    /* renamed from: d, reason: collision with root package name */
    public final AppBrandRuntime f21678d;

    /* renamed from: e, reason: collision with root package name */
    public int f21679e;

    /* renamed from: f, reason: collision with root package name */
    public Animator f21680f;

    public u0(AppBrandRuntime runtime) {
        kotlin.jvm.internal.o.g(runtime, "runtime");
        this.f21678d = runtime;
        this.f21679e = Integer.MIN_VALUE;
    }

    public static final void n(u0 u0Var, rd1.q qVar, boolean z16) throws Resources.NotFoundException {
        if (qVar == null) {
            u0Var.getClass();
            return;
        }
        u0Var.q();
        AppBrandRuntime appBrandRuntime = u0Var.f21678d;
        q1 q1Var = appBrandRuntime.f70493y.f21688f;
        oh5.g gVar = q1.f21646h;
        q1Var.c(true, true);
        AppBrandOptionButton appBrandOptionButtonD = appBrandRuntime.f70493y.d();
        View viewA = appBrandRuntime.f70493y.a(R.id.eyp);
        if (viewA != null) {
            appBrandOptionButtonD.removeView(viewA);
        }
        qVar.setId(R.id.eyp);
        qVar.setColor(appBrandOptionButtonD.getStyleColor());
        appBrandOptionButtonD.f85779d.setVisibility(8);
        appBrandOptionButtonD.f85780e = qVar;
        appBrandOptionButtonD.addView(qVar);
        qVar.setAlpha(0.0f);
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        valueAnimatorOfFloat.setDuration(250L);
        valueAnimatorOfFloat.addUpdateListener(new rd1.o(qVar));
        valueAnimatorOfFloat.start();
        if (z16) {
            Animator animatorL = u0Var.l(appBrandOptionButtonD.getCustomOptionView());
            animatorL.start();
            u0Var.f21680f = animatorL;
        }
    }

    @Override // cb1.w0
    public void b(CharSequence charSequence) {
    }

    @Override // cb1.w0
    public void c(Drawable drawable) throws Resources.NotFoundException {
        p(drawable);
    }

    @Override // cb1.w0
    public void dismiss() throws Resources.NotFoundException {
        p(null);
    }

    @Override // cb1.w0
    public void e(Map params) {
        kotlin.jvm.internal.o.g(params, "params");
        o(params);
    }

    @Override // cb1.w0
    public void f(int i16, boolean z16) {
        this.f21679e = i16;
    }

    @Override // cb1.w0
    public void j(boolean z16) {
        com.tencent.mm.sdk.platformtools.m2.j("CapsuleBarBlinkWrapper", "reportCapsuleBlinkMutationFinish isCustomStatus:%b", Boolean.valueOf(z16));
        this.f21678d.Z0(false, this.f21679e, z16);
    }

    public void o(Map params) {
        kotlin.jvm.internal.o.g(params, "params");
        Object obj = params.get("key_type");
        kotlin.jvm.internal.o.e(obj, "null cannot be cast to non-null type com.tencent.mm.plugin.appbrand.page.capsulebar.AppBrandCapsuleBarBlinkHelper.CustomStatus");
        a aVar = (a) obj;
        Object obj2 = params.get("key_allow_animation");
        Boolean bool = obj2 instanceof Boolean ? (Boolean) obj2 : null;
        boolean zBooleanValue = bool != null ? bool.booleanValue() : false;
        a aVar2 = a.TRADE;
        AppBrandRuntime appBrandRuntime = this.f21678d;
        if (aVar == aVar2) {
            new rd1.w(appBrandRuntime.f70493y.d().getContext(), params, new r0(this, zBooleanValue));
        } else if (aVar == a.KOUBEI) {
            new rd1.u(appBrandRuntime.f70493y.d().getContext(), params, new s0(this, zBooleanValue));
        }
        int iOrdinal = aVar.ordinal();
        com.tencent.mm.sdk.platformtools.m2.j("CapsuleBarBlinkWrapper", "reportCapsuleBlinkMutationStart isCustomStatus:%b", Boolean.TRUE);
        appBrandRuntime.Z0(true, iOrdinal, true);
    }

    public void p(Drawable drawable) throws Resources.NotFoundException {
        AppBrandRuntime appBrandRuntime = this.f21678d;
        AppBrandOptionButton appBrandOptionButtonD = appBrandRuntime.f70493y.d();
        q();
        boolean z16 = drawable != null;
        boolean z17 = (z16 || appBrandOptionButtonD.f85780e == null) ? false : true;
        appBrandRuntime.f70493y.f21688f.c(false, drawable != null);
        appBrandOptionButtonD.b();
        com.tencent.mm.sdk.platformtools.m2.j("CapsuleBarBlinkWrapper", "applyLogo isStart " + z16, null);
        if (z16) {
            int i16 = this.f21679e;
            com.tencent.mm.sdk.platformtools.m2.j("CapsuleBarBlinkWrapper", "reportCapsuleBlinkMutationStart isCustomStatus:%b", Boolean.valueOf(z17));
            appBrandRuntime.Z0(true, i16, z17);
        } else {
            j(z17);
        }
        if (drawable != null) {
            appBrandOptionButtonD.getButtonImage().setImageDrawable(drawable);
            Animator animatorL = l(appBrandOptionButtonD.getButtonImage());
            ((ValueAnimator) animatorL).addUpdateListener(new t0(appBrandOptionButtonD, drawable));
            animatorL.start();
            this.f21680f = animatorL;
        }
    }

    public final void q() {
        Animator animator = this.f21680f;
        if (animator != null) {
            animator.cancel();
        }
        ImageView buttonImage = this.f21678d.f70493y.d().getButtonImage();
        if (buttonImage != null) {
            buttonImage.clearAnimation();
        }
    }
}
