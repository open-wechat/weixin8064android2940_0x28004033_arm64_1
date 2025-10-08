package com.tencent.tencentmap.mapsdk.vector.compat.utils.a;

import android.animation.ValueAnimator;
import com.tencent.mapsdk.raster.model.Marker;
import com.tencent.tencentmap.mapsdk.vector.compat.utils.animation.MarkerTranslateAnimator;

/* loaded from: classes11.dex */
public class b implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ h f201994a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ h f201995b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f201996c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ double f201997d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ float f201998e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ MarkerTranslateAnimator f201999f;

    public b(MarkerTranslateAnimator markerTranslateAnimator, h hVar, h hVar2, int i16, double d16, float f16) {
        this.f201999f = markerTranslateAnimator;
        this.f201994a = hVar;
        this.f201995b = hVar2;
        this.f201996c = i16;
        this.f201997d = d16;
        this.f201998e = f16;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public void onAnimationUpdate(ValueAnimator valueAnimator) throws NumberFormatException {
        if (this.f201994a.equals(this.f201995b) || this.f201999f.f202021e[this.f201996c] == 0.0d) {
            return;
        }
        double d16 = Double.parseDouble(String.valueOf(valueAnimator.getAnimatedValue()));
        h hVar = this.f201994a;
        double d17 = hVar.f202009a;
        h hVar2 = this.f201995b;
        double d18 = (hVar2.f202009a - d17) * d16;
        double d19 = this.f201997d;
        double d26 = d17 + (d18 / d19);
        double d27 = hVar.f202010b;
        double d28 = d27 + (((hVar2.f202010b - d27) * d16) / d19);
        if (this.f201999f.getObject() == null) {
            return;
        }
        MarkerTranslateAnimator markerTranslateAnimator = this.f201999f;
        markerTranslateAnimator.f202024h = markerTranslateAnimator.f202032p.a(new h(d26, d28));
        this.f201999f.f202025i = this.f201996c;
        MarkerTranslateAnimator markerTranslateAnimator2 = this.f201999f;
        markerTranslateAnimator2.f202026j = this.f201998e + (d16 / markerTranslateAnimator2.f202021e[this.f201996c]);
        MarkerTranslateAnimator markerTranslateAnimator3 = this.f201999f;
        markerTranslateAnimator3.f202028l = markerTranslateAnimator3.f202032p.a(this.f201999f.f202027k, this.f201999f.f202024h);
        ((Marker) this.f201999f.getObject()).setPosition(this.f201999f.f202024h);
        if (this.f201999f.f202034r == null || this.f201999f.f202028l < this.f201999f.f202029m) {
            return;
        }
        this.f201999f.f202034r.onInterpolatePoint(this.f201999f.f202024h, this.f201999f.f202025i, MarkerTranslateAnimator.MarkerTranslateStatusListener.AnimationStatus.AnimationInterpolating);
        this.f201999f.f202028l = 0.0d;
        MarkerTranslateAnimator markerTranslateAnimator4 = this.f201999f;
        markerTranslateAnimator4.f202027k = markerTranslateAnimator4.f202024h;
    }
}
