package j61;

import android.animation.ValueAnimator;
import com.tencent.mm.plugin.appbrand.page.p5;

/* loaded from: classes8.dex */
public class z0 implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: d */
    public final /* synthetic */ p5 f277618d;

    public z0(a1 a1Var, p5 p5Var) {
        this.f277618d = p5Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public void onAnimationUpdate(ValueAnimator valueAnimator) {
        this.f277618d.J1(((Integer) valueAnimator.getAnimatedValue()).intValue());
    }
}
