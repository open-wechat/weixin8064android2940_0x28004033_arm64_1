package com.tencent.tencentmap.mapsdk.vector.compat.utils.animation;

import a4.a;
import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.view.animation.LinearInterpolator;
import com.tencent.mapsdk.raster.model.LatLng;
import com.tencent.mapsdk.raster.model.Marker;
import com.tencent.tencentmap.mapsdk.vector.compat.utils.a.b;
import com.tencent.tencentmap.mapsdk.vector.compat.utils.a.c;
import com.tencent.tencentmap.mapsdk.vector.compat.utils.a.d;
import com.tencent.tencentmap.mapsdk.vector.compat.utils.a.e;
import com.tencent.tencentmap.mapsdk.vector.compat.utils.a.h;
import com.tencent.tencentmap.mapsdk.vector.compat.utils.a.i;
import java.util.ArrayList;

/* loaded from: classes11.dex */
public class MarkerTranslateAnimator extends OverlayAnimator {

    /* renamed from: d, reason: collision with root package name */
    public LatLng[] f202020d;

    /* renamed from: e, reason: collision with root package name */
    public double[] f202021e;

    /* renamed from: f, reason: collision with root package name */
    public double f202022f;

    /* renamed from: g, reason: collision with root package name */
    public boolean f202023g;

    /* renamed from: h, reason: collision with root package name */
    public LatLng f202024h;

    /* renamed from: i, reason: collision with root package name */
    public int f202025i;

    /* renamed from: j, reason: collision with root package name */
    public double f202026j;

    /* renamed from: k, reason: collision with root package name */
    public LatLng f202027k;

    /* renamed from: l, reason: collision with root package name */
    public double f202028l;

    /* renamed from: m, reason: collision with root package name */
    public double f202029m;

    /* renamed from: n, reason: collision with root package name */
    public float f202030n;

    /* renamed from: o, reason: collision with root package name */
    public AnimatorSet f202031o;

    /* renamed from: p, reason: collision with root package name */
    public i f202032p;

    /* renamed from: q, reason: collision with root package name */
    public volatile boolean f202033q;

    /* renamed from: r, reason: collision with root package name */
    public final MarkerTranslateStatusListener f202034r;

    public interface MarkerTranslateStatusListener {

        public enum AnimationStatus {
            AnimationInterpolating,
            AnimationComplete
        }

        void onInterpolatePoint(LatLng latLng, int i16, AnimationStatus animationStatus);

        void onInterpolateRotation(float f16, AnimationStatus animationStatus);
    }

    public MarkerTranslateAnimator(Marker marker, long j16, LatLng[] latLngArr) {
        this(marker, j16, latLngArr, false);
    }

    @Override // com.tencent.tencentmap.mapsdk.vector.compat.utils.animation.OverlayAnimator
    public void cancelAnimation() {
        AnimatorSet animatorSet;
        super.cancelAnimation();
        synchronized (this) {
            if (this.f202023g && (animatorSet = this.f202031o) != null) {
                animatorSet.cancel();
            }
        }
    }

    @Override // com.tencent.tencentmap.mapsdk.vector.compat.utils.animation.OverlayAnimator
    public ValueAnimator createSegmentAnimator(int i16) {
        return createSegmentAnimator(i16, 0.0f);
    }

    @Override // com.tencent.tencentmap.mapsdk.vector.compat.utils.animation.OverlayAnimator
    public void endAnimation() {
        AnimatorSet animatorSet;
        super.endAnimation();
        synchronized (this) {
            if (this.f202023g && (animatorSet = this.f202031o) != null) {
                animatorSet.end();
            }
        }
    }

    public void setAnimatorLeftTime(long j16) {
        if (j16 < 0) {
            return;
        }
        cancelAnimation();
        double[] dArr = this.f202021e;
        int i16 = this.f202025i;
        this.f202022f = dArr[i16] * (1.0d - this.f202026j);
        while (true) {
            i16++;
            if (i16 >= this.f202020d.length - 1) {
                setDuration(j16);
                a(this.f202025i, (float) this.f202026j);
                startAnimation();
                return;
            }
            this.f202022f += this.f202021e[i16];
        }
    }

    public void setAnimatorPosition(int i16, float f16) {
        if (i16 < 0 || i16 >= this.f202021e.length) {
            return;
        }
        cancelAnimation();
        a(i16, a.a(f16, 0.0f, 1.0f));
        startAnimation();
    }

    public void setPrecision(double d16) {
        if (d16 < 0.0d) {
            d16 = 0.0d;
        }
        this.f202029m = d16;
    }

    @Override // com.tencent.tencentmap.mapsdk.vector.compat.utils.animation.OverlayAnimator
    public void startAnimation() {
        super.startAnimation();
        synchronized (this) {
            if (this.f202023g && this.f202031o != null && !this.f202033q) {
                this.f202033q = true;
                this.f202031o.start();
            }
        }
    }

    public MarkerTranslateAnimator(Marker marker, long j16, LatLng[] latLngArr, boolean z16, MarkerTranslateStatusListener markerTranslateStatusListener) {
        super(marker, j16);
        this.f202028l = 0.0d;
        this.f202029m = 0.0d;
        this.f202033q = false;
        this.f202034r = markerTranslateStatusListener;
        if (latLngArr == null) {
            return;
        }
        this.f202020d = latLngArr;
        this.f202021e = new double[latLngArr.length - 1];
        this.f202032p = new i();
        int i16 = 0;
        while (i16 < latLngArr.length - 1) {
            int i17 = i16 + 1;
            this.f202021e[i16] = this.f202032p.a(latLngArr[i16], latLngArr[i17]);
            this.f202022f += this.f202021e[i16];
            i16 = i17;
        }
        ArrayList arrayList = new ArrayList();
        for (int i18 = 0; i18 < latLngArr.length - 1; i18++) {
            arrayList.add(createSegmentAnimator(i18));
        }
        getAnimatorSet().playSequentially(arrayList);
        this.f202023g = z16;
        if (z16) {
            a(0);
        }
    }

    public ValueAnimator createSegmentAnimator(int i16, float f16) {
        h hVarA = this.f202032p.a(this.f202020d[i16]);
        h hVarA2 = this.f202032p.a(this.f202020d[i16 + 1]);
        h hVar = new h(hVarA2.f202009a, hVarA2.f202010b);
        double d16 = 1.0f - f16;
        double d17 = f16;
        h hVar2 = new h((hVarA.f202009a * d16) + (hVarA2.f202009a * d17), (d16 * hVarA.f202010b) + (d17 * hVarA2.f202010b));
        i iVar = this.f202032p;
        double dA = iVar.a(iVar.a(hVar2), this.f202032p.a(hVar));
        this.f202028l = 0.0d;
        this.f202027k = this.f202032p.a(hVar2);
        ValueAnimator valueAnimator = new ValueAnimator();
        valueAnimator.setDuration((long) ((getDuration() * dA) / this.f202022f));
        valueAnimator.setInterpolator(new LinearInterpolator());
        valueAnimator.setFloatValues((float) dA);
        valueAnimator.addListener(new com.tencent.tencentmap.mapsdk.vector.compat.utils.a.a(this));
        valueAnimator.addUpdateListener(new b(this, hVar2, hVar, i16, dA, f16));
        return valueAnimator;
    }

    public final void a(int i16, float f16) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(createSegmentAnimator(i16, f16));
        for (int i17 = i16 + 1; i17 < this.f202020d.length - 1; i17++) {
            arrayList.add(createSegmentAnimator(i17));
        }
        setAnimatorSet(new AnimatorSet());
        getAnimatorSet().playSequentially(arrayList);
        if (this.f202023g) {
            a(i16);
        }
    }

    public final void a(int i16) {
        int i17;
        long j16;
        float f16;
        AnimatorSet animatorSet = new AnimatorSet();
        this.f202031o = animatorSet;
        animatorSet.addListener(new c(this));
        ArrayList arrayList = new ArrayList();
        int i18 = i16;
        int i19 = this.f202025i;
        int i26 = i16 + 1;
        float f17 = 0.0f;
        long jA = 0;
        while (true) {
            Object[] objArr = this.f202020d;
            if (i26 < objArr.length) {
                if (!objArr[i18].equals(objArr[i26])) {
                    h hVarA = this.f202032p.a(this.f202020d[i19]);
                    h hVarA2 = this.f202032p.a(this.f202020d[i18]);
                    h hVarA3 = this.f202032p.a(this.f202020d[i26]);
                    double d16 = hVarA2.f202009a;
                    double d17 = d16 - hVarA.f202009a;
                    double d18 = hVarA.f202010b;
                    double d19 = hVarA2.f202010b;
                    int i27 = i18;
                    int i28 = i19;
                    float fA = (float) a(d17, d18 - d19, hVarA3.f202009a - d16, d19 - hVarA3.f202010b);
                    if (arrayList.size() == 0) {
                        if (getObject() == null) {
                            return;
                        }
                        float rotation = ((Marker) getObject()).getRotation();
                        fA = ((float) a(0.0d, 1.0d, hVarA3.f202009a - hVarA2.f202009a, hVarA2.f202010b - hVarA3.f202010b)) - rotation;
                        i17 = i27;
                        f16 = rotation;
                        j16 = 0;
                    } else {
                        long duration = (long) ((getDuration() * (((Math.abs(fA) * 3.141592653589793d) * 6.0d) / 180.0d)) / this.f202022f);
                        i17 = i27;
                        jA = a(i28, i17) - (duration / 2);
                        j16 = duration;
                        f16 = f17;
                    }
                    float f18 = f16 + fA;
                    arrayList.add(a(f16, f18, j16, jA));
                    i19 = i17;
                    f17 = f18;
                    i18 = i26;
                }
                i26++;
            } else {
                this.f202031o.playSequentially(arrayList);
                return;
            }
        }
    }

    public MarkerTranslateAnimator(Marker marker, long j16, LatLng[] latLngArr, boolean z16) {
        this(marker, j16, latLngArr, z16, null);
    }

    public final double a(double d16, double d17, double d18, double d19) {
        double dSqrt = ((d16 * d18) + (d17 * d19)) / (Math.sqrt((d16 * d16) + (d17 * d17)) * Math.sqrt((d18 * d18) + (d19 * d19)));
        if (Double.isNaN(dSqrt)) {
            return 0.0d;
        }
        if (dSqrt < -1.0d) {
            dSqrt = -1.0d;
        }
        if (dSqrt > 1.0d) {
            dSqrt = 1.0d;
        }
        double dAcos = (Math.acos(dSqrt) * 180.0d) / 3.141592653589793d;
        if ((d16 * d19) - (d17 * d18) > 0.0d) {
            dAcos = -dAcos;
        }
        return (float) dAcos;
    }

    public final long a(int i16, int i17) {
        double d16 = 0.0d;
        while (i16 < i17) {
            d16 += this.f202021e[i16];
            i16++;
        }
        return (long) ((getDuration() * d16) / this.f202022f);
    }

    public final ValueAnimator a(float f16, float f17, long j16, long j17) {
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(f16, f17);
        valueAnimatorOfFloat.setDuration(j16);
        valueAnimatorOfFloat.setStartDelay(j17);
        valueAnimatorOfFloat.setInterpolator(new LinearInterpolator());
        valueAnimatorOfFloat.addListener(new d(this));
        valueAnimatorOfFloat.addUpdateListener(new e(this));
        return valueAnimatorOfFloat;
    }
}
