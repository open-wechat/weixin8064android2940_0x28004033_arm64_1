package ob;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import com.robinhood.ticker.TickerView;
import java.util.ArrayList;

/* loaded from: classes12.dex */
public class h extends AnimatorListenerAdapter {

    /* renamed from: d */
    public final /* synthetic */ TickerView f317630d;

    public h(TickerView tickerView) {
        this.f317630d = tickerView;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animator) {
        TickerView tickerView = this.f317630d;
        ArrayList arrayList = tickerView.f27446f.f317620a;
        int size = arrayList.size();
        for (int i16 = 0; i16 < size; i16++) {
            d dVar = (d) arrayList.get(i16);
            dVar.a();
            dVar.f317616n = dVar.f317614l;
        }
        tickerView.a();
        tickerView.invalidate();
    }
}
