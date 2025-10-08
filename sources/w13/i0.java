package w13;

import android.animation.ValueAnimator;
import com.tencent.mm.plugin.luckymoney.f2f.ui.ShuffleView;

/* loaded from: classes13.dex */
public class i0 implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: d */
    public final /* synthetic */ ShuffleView f388365d;

    public i0(ShuffleView shuffleView) {
        this.f388365d = shuffleView;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public void onAnimationUpdate(ValueAnimator valueAnimator) {
        ShuffleView shuffleView = this.f388365d;
        t0 t0Var = shuffleView.f136455m;
        if (t0Var != null) {
            ((e) t0Var).a(valueAnimator, shuffleView.f136458p);
        }
    }
}
