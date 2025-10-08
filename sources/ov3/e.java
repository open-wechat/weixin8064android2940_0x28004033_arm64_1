package ov3;

import android.animation.ValueAnimator;
import com.tencent.mm.plugin.sns.ad.widget.danmuview.AdBulletScreenRecyclerView;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import kotlin.jvm.internal.o;

/* loaded from: classes3.dex */
public final class e implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ AdBulletScreenRecyclerView f322686d;

    public e(AdBulletScreenRecyclerView adBulletScreenRecyclerView) {
        this.f322686d = adBulletScreenRecyclerView;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator animation) {
        SnsMethodCalculate.markStartTimeMs("onAnimationUpdate", "com.tencent.mm.plugin.sns.ad.widget.danmuview.AdBulletScreenView$doAnim$1");
        o.g(animation, "animation");
        Object animatedValue = animation.getAnimatedValue();
        o.e(animatedValue, "null cannot be cast to non-null type kotlin.Int");
        int iIntValue = ((Integer) animatedValue).intValue();
        AdBulletScreenRecyclerView adBulletScreenRecyclerView = this.f322686d;
        adBulletScreenRecyclerView.scrollBy(0, iIntValue - adBulletScreenRecyclerView.getCurrentScrollY());
        SnsMethodCalculate.markEndTimeMs("onAnimationUpdate", "com.tencent.mm.plugin.sns.ad.widget.danmuview.AdBulletScreenView$doAnim$1");
    }
}
