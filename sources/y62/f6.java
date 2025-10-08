package y62;

import android.animation.Animator;
import android.animation.ObjectAnimator;
import android.view.animation.LinearInterpolator;
import android.widget.TextView;

/* loaded from: classes3.dex */
public final class f6 implements Animator.AnimatorListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ j7 f430607d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f430608e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.f0 f430609f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f430610g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ long f430611h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ TextView f430612i;

    public f6(j7 j7Var, boolean z16, kotlin.jvm.internal.f0 f0Var, int i16, long j16, TextView textView) {
        this.f430607d = j7Var;
        this.f430608e = z16;
        this.f430609f = f0Var;
        this.f430610g = i16;
        this.f430611h = j16;
        this.f430612i = textView;
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationCancel(Animator p06) {
        kotlin.jvm.internal.o.g(p06, "p0");
        this.f430612i.setScrollX(0);
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator p06) {
        kotlin.jvm.internal.o.g(p06, "p0");
        j7 j7Var = this.f430607d;
        ObjectAnimator objectAnimator = j7Var.f430974p0;
        if (objectAnimator != null) {
            objectAnimator.removeAllListeners();
        }
        ObjectAnimator objectAnimator2 = j7Var.f430974p0;
        if (objectAnimator2 != null) {
            objectAnimator2.cancel();
        }
        j7Var.f430974p0 = null;
        if (this.f430608e) {
            kotlin.jvm.internal.f0 f0Var = this.f430609f;
            int i16 = f0Var.f292775d;
            int i17 = this.f430610g;
            float fO3 = ((i16 + i17) / (((i16 * 2) - j7.O3(j7Var)) + i17)) * this.f430611h;
            int[] iArr = new int[2];
            iArr[0] = f0Var.f292775d - j7.O3(j7Var);
            int iO3 = ((f0Var.f292775d * 2) - j7.O3(j7Var)) + i17;
            iArr[1] = iO3 >= 0 ? iO3 : 0;
            TextView textView = this.f430612i;
            j7Var.f430974p0 = ObjectAnimator.ofInt(textView, "scrollX", iArr);
            ObjectAnimator objectAnimator3 = j7Var.f430974p0;
            if (objectAnimator3 != null) {
                objectAnimator3.setDuration((long) fO3);
            }
            ObjectAnimator objectAnimator4 = j7Var.f430974p0;
            if (objectAnimator4 != null) {
                objectAnimator4.setRepeatCount(-1);
            }
            ObjectAnimator objectAnimator5 = j7Var.f430974p0;
            if (objectAnimator5 != null) {
                objectAnimator5.setInterpolator(new LinearInterpolator());
            }
            ObjectAnimator objectAnimator6 = j7Var.f430974p0;
            if (objectAnimator6 != null) {
                objectAnimator6.addListener(new e6(textView));
            }
            ObjectAnimator objectAnimator7 = j7Var.f430974p0;
            if (objectAnimator7 != null) {
                objectAnimator7.start();
            }
        }
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationRepeat(Animator p06) {
        kotlin.jvm.internal.o.g(p06, "p0");
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationStart(Animator p06) {
        kotlin.jvm.internal.o.g(p06, "p0");
    }
}
