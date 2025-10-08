package jv3;

import android.animation.ValueAnimator;
import android.view.ViewGroup;
import com.tencent.mm.plugin.sns.ad.widget.advideo.AdLandingVideoPlayerToolBar;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes3.dex */
public class a implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ AdLandingVideoPlayerToolBar f284348d;

    public a(AdLandingVideoPlayerToolBar adLandingVideoPlayerToolBar) {
        this.f284348d = adLandingVideoPlayerToolBar;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public void onAnimationUpdate(ValueAnimator valueAnimator) {
        SnsMethodCalculate.markStartTimeMs("onAnimationUpdate", "com.tencent.mm.plugin.sns.ad.widget.advideo.AdLandingVideoPlayerToolBar$1");
        Float f16 = (Float) valueAnimator.getAnimatedValue();
        AdLandingVideoPlayerToolBar adLandingVideoPlayerToolBar = this.f284348d;
        ViewGroup.LayoutParams layoutParams = adLandingVideoPlayerToolBar.getLayoutParams();
        layoutParams.width = (int) f16.floatValue();
        adLandingVideoPlayerToolBar.setLayoutParams(layoutParams);
        SnsMethodCalculate.markEndTimeMs("onAnimationUpdate", "com.tencent.mm.plugin.sns.ad.widget.advideo.AdLandingVideoPlayerToolBar$1");
    }
}
