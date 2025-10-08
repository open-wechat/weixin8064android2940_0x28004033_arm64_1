package pv3;

import android.animation.ValueAnimator;
import com.tencent.mm.plugin.sns.ad.widget.dragad.AdDragViewContainer;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public class c implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ AdDragViewContainer f331140d;

    public c(AdDragViewContainer adDragViewContainer) {
        this.f331140d = adDragViewContainer;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public void onAnimationUpdate(ValueAnimator valueAnimator) {
        SnsMethodCalculate.markStartTimeMs("onAnimationUpdate", "com.tencent.mm.plugin.sns.ad.widget.dragad.AdDragViewContainer$1");
        int iIntValue = ((Integer) valueAnimator.getAnimatedValue()).intValue();
        AdDragViewContainer adDragViewContainer = this.f331140d;
        AdDragViewContainer.a(adDragViewContainer).setX(iIntValue);
        adDragViewContainer.invalidate();
        SnsMethodCalculate.markEndTimeMs("onAnimationUpdate", "com.tencent.mm.plugin.sns.ad.widget.dragad.AdDragViewContainer$1");
    }
}
