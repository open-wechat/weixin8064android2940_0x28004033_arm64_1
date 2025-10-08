package n31;

import android.animation.ValueAnimator;
import com.tencent.mm.plugin.appbrand.game.preload.ui.BootstrapProgressBar;

/* loaded from: classes3.dex */
public class a implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: d */
    public final /* synthetic */ BootstrapProgressBar f308594d;

    public a(BootstrapProgressBar bootstrapProgressBar) {
        this.f308594d = bootstrapProgressBar;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public void onAnimationUpdate(ValueAnimator valueAnimator) {
        this.f308594d.invalidate();
    }
}
