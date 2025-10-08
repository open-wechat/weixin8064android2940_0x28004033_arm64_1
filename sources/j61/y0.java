package j61;

import android.animation.ValueAnimator;
import com.tencent.mm.plugin.appbrand.page.p5;

/* loaded from: classes8.dex */
public class y0 implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: d */
    public final /* synthetic */ p5 f277611d;

    public y0(a1 a1Var, p5 p5Var) {
        this.f277611d = p5Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public void onAnimationUpdate(ValueAnimator valueAnimator) {
        this.f277611d.H1(((Integer) valueAnimator.getAnimatedValue()).intValue());
    }
}
