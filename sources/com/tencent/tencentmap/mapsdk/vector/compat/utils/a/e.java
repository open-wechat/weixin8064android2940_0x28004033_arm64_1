package com.tencent.tencentmap.mapsdk.vector.compat.utils.a;

import android.animation.ValueAnimator;
import com.tencent.mapsdk.raster.model.Marker;
import com.tencent.tencentmap.mapsdk.vector.compat.utils.animation.MarkerTranslateAnimator;

/* loaded from: classes11.dex */
public class e implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ MarkerTranslateAnimator f202002a;

    public e(MarkerTranslateAnimator markerTranslateAnimator) {
        this.f202002a = markerTranslateAnimator;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public void onAnimationUpdate(ValueAnimator valueAnimator) {
        this.f202002a.f202030n = Float.parseFloat(String.valueOf(valueAnimator.getAnimatedValue()));
        if (this.f202002a.getObject() == null) {
            return;
        }
        ((Marker) this.f202002a.getObject()).setRotation(this.f202002a.f202030n);
        if (this.f202002a.f202034r != null) {
            this.f202002a.f202034r.onInterpolateRotation(this.f202002a.f202030n, MarkerTranslateAnimator.MarkerTranslateStatusListener.AnimationStatus.AnimationInterpolating);
        }
    }
}
