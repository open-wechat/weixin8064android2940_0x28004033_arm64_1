package pv3;

import android.animation.ValueAnimator;
import com.tencent.mm.plugin.sns.ad.widget.dragad.AdDragViewContainer;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public class g implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ AdDragViewContainer f331144d;

    public g(AdDragViewContainer adDragViewContainer) {
        this.f331144d = adDragViewContainer;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public void onAnimationUpdate(ValueAnimator valueAnimator) {
        SnsMethodCalculate.markStartTimeMs("onAnimationUpdate", "com.tencent.mm.plugin.sns.ad.widget.dragad.AdDragViewContainer$5");
        int iIntValue = ((Integer) valueAnimator.getAnimatedValue()).intValue();
        AdDragViewContainer adDragViewContainer = this.f331144d;
        AdDragViewContainer.a(adDragViewContainer).setY(iIntValue);
        adDragViewContainer.invalidate();
        SnsMethodCalculate.markEndTimeMs("onAnimationUpdate", "com.tencent.mm.plugin.sns.ad.widget.dragad.AdDragViewContainer$5");
    }
}
