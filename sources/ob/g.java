package ob;

import android.animation.ValueAnimator;
import com.robinhood.ticker.TickerView;

/* loaded from: classes12.dex */
public class g implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: d */
    public final /* synthetic */ TickerView f317629d;

    public g(TickerView tickerView) {
        this.f317629d = tickerView;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public void onAnimationUpdate(ValueAnimator valueAnimator) {
        TickerView tickerView = this.f317629d;
        tickerView.f27446f.a(valueAnimator.getAnimatedFraction());
        tickerView.a();
        tickerView.invalidate();
    }
}
