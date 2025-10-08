package he2;

import android.animation.ValueAnimator;
import android.view.animation.LinearInterpolator;

/* loaded from: classes3.dex */
public final class a1 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ d1 f260754d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a1(d1 d1Var) {
        super(0);
        this.f260754d = d1Var;
    }

    @Override // di5.a
    public Object invoke() {
        d1 d1Var = this.f260754d;
        d1Var.getClass();
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, d1Var.f260778c);
        valueAnimatorOfFloat.setInterpolator(new LinearInterpolator());
        valueAnimatorOfFloat.addUpdateListener(new y0(d1Var));
        valueAnimatorOfFloat.addListener(new z0(d1Var));
        return valueAnimatorOfFloat;
    }
}
