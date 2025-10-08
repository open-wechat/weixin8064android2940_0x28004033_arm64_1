package n55;

import android.animation.ValueAnimator;
import android.view.ViewGroup;
import com.tencent.mm.ui.widget.listview.PullDownListView;

/* loaded from: classes3.dex */
public class l implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: d */
    public final /* synthetic */ PullDownListView f309062d;

    public l(PullDownListView pullDownListView) {
        this.f309062d = pullDownListView;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public void onAnimationUpdate(ValueAnimator valueAnimator) {
        Integer num = (Integer) valueAnimator.getAnimatedValue();
        PullDownListView pullDownListView = this.f309062d;
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) pullDownListView.G.getLayoutParams();
        marginLayoutParams.topMargin = num.intValue();
        pullDownListView.G.setLayoutParams(marginLayoutParams);
    }
}
