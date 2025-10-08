package j45;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.vas.VASCommonFragment;

/* loaded from: classes12.dex */
public final class k0 extends AnimatorListenerAdapter {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f276824d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ VASCommonFragment f276825e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f276826f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.f0 f276827g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ long f276828h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ Animator f276829i;

    public k0(int i16, VASCommonFragment vASCommonFragment, int i17, kotlin.jvm.internal.f0 f0Var, long j16, Animator animator) {
        this.f276824d = i16;
        this.f276825e = vASCommonFragment;
        this.f276826f = i17;
        this.f276827g = f0Var;
        this.f276828h = j16;
        this.f276829i = animator;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animation) {
        kotlin.jvm.internal.o.g(animation, "animation");
        super.onAnimationEnd(animation);
        kotlin.jvm.internal.f0 f0Var = this.f276827g;
        int i16 = this.f276826f;
        float fMax = i16 > 0 ? Math.max(1 - (f0Var.f292775d / i16), 0.0f) : 0.0f;
        VASCommonFragment vASCommonFragment = this.f276825e;
        m2.j(vASCommonFragment.getF197751d(), "onAnimationEnd() called with duration:" + this.f276828h + " expectFrames:" + i16 + " realFrames:" + f0Var.f292775d + " dropFrameRate:" + fMax + " animation = " + animation, null);
        int i17 = this.f276824d;
        if (i17 == R.anim.f34766f7) {
            vASCommonFragment.onPageEnterAnimEnd();
        } else if (i17 == R.anim.f34767f8) {
            vASCommonFragment.onPageExitAnimEnd();
        } else if (i17 == R.anim.f_) {
            vASCommonFragment.onPagePopExitAnimEnd();
        } else if (i17 == R.anim.f34768f9) {
            vASCommonFragment.onPagePopEnterAnimEnd();
        }
        ((ValueAnimator) this.f276829i).removeListener(this);
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationStart(Animator animation) {
        kotlin.jvm.internal.o.g(animation, "animation");
        super.onAnimationStart(animation);
        VASCommonFragment vASCommonFragment = this.f276825e;
        int i16 = this.f276824d;
        if (i16 == R.anim.f34766f7) {
            vASCommonFragment.onPageEnterAnimBegin();
            m2.j(vASCommonFragment.getF197751d(), "onAnimationStart() called", null);
        } else if (i16 == R.anim.f34767f8) {
            vASCommonFragment.onPageExitAnimBegin();
        } else if (i16 == R.anim.f34768f9) {
            vASCommonFragment.onPagePopEnterAnimBegin();
        } else if (i16 == R.anim.f_) {
            vASCommonFragment.onPagePopExitAnimBegin();
        }
    }
}
