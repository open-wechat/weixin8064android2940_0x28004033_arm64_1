package com.tencent.tencentmap.mapsdk.maps.model;

import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.view.animation.LinearInterpolator;
import com.tencent.tencentmap.mapsdk.maps.model.GeneralTranslateAnimator;
import com.tencent.tencentmap.mapsdk.maps.model.transform.Point;
import com.tencent.tencentmap.mapsdk.maps.model.transform.SphericalMercatorProjection;
import java.util.ArrayList;

/* loaded from: classes11.dex */
public class RotateAnimationController {
    private IAnimatorModel mAnimatorModel;
    private double[] mDistances;
    private long mDuration;
    private SphericalMercatorProjection mEarthMercatorProjection;
    private a mIValueAnimatorStrategy;
    private final float mInitRotate;
    private LatLng[] mLatLngs;
    private GeneralTranslateAnimator.ModelType mModelType;
    private AnimatorSet mRotateAnimatorSet;
    private final boolean mRotateEnabled;
    private double mSumDistance;

    /* renamed from: com.tencent.tencentmap.mapsdk.maps.model.RotateAnimationController$3, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass3 {

        /* renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f201980a;

        static {
            int[] iArr = new int[GeneralTranslateAnimator.ModelType.values().length];
            f201980a = iArr;
            try {
                iArr[GeneralTranslateAnimator.ModelType.MODEL_OVERLAY.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
        }
    }

    public interface a {
        ValueAnimator a(float f16, float f17);

        double[] a();
    }

    public RotateAnimationController(IAnimatorModel iAnimatorModel, long j16, GeneralTranslateAnimator.ModelType modelType, boolean z16, float f16, LatLng[] latLngArr, double[] dArr, double d16, SphericalMercatorProjection sphericalMercatorProjection) {
        this.mRotateEnabled = z16;
        this.mInitRotate = f16;
        if (z16) {
            this.mAnimatorModel = iAnimatorModel;
            this.mDuration = j16;
            this.mModelType = modelType;
            this.mRotateAnimatorSet = new AnimatorSet();
            this.mLatLngs = latLngArr;
            this.mDistances = dArr;
            this.mSumDistance = d16;
            this.mEarthMercatorProjection = sphericalMercatorProjection;
            initValueAnimatorStrategy();
            initRotateAnimation();
        }
    }

    private double calculateAngle(double d16, double d17, double d18, double d19) {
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

    private long calculateDelay(int i16, int i17) {
        double d16 = 0.0d;
        while (i16 < i17) {
            d16 += this.mDistances[i16];
            i16++;
        }
        return (long) ((this.mDuration * d16) / this.mSumDistance);
    }

    private ValueAnimator createRotateAnimator(float f16, float f17, long j16, long j17) {
        a aVar = this.mIValueAnimatorStrategy;
        float f18 = this.mInitRotate;
        ValueAnimator valueAnimatorA = aVar.a(f16 + f18, f17 + f18);
        valueAnimatorA.setDuration(j16);
        valueAnimatorA.setStartDelay(j17);
        valueAnimatorA.setInterpolator(new LinearInterpolator());
        valueAnimatorA.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.tencent.tencentmap.mapsdk.maps.model.RotateAnimationController.2
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) throws NumberFormatException {
                double d16 = Double.parseDouble(String.valueOf(valueAnimator.getAnimatedValue()));
                if (RotateAnimationController.this.mAnimatorModel == null) {
                    return;
                }
                RotateAnimationController.this.mAnimatorModel.setRotation((float) d16);
            }
        });
        return valueAnimatorA;
    }

    private void initRotateAnimation() {
        int i16;
        long j16;
        float f16;
        ArrayList arrayList = new ArrayList();
        float f17 = 0.0f;
        int i17 = 0;
        int i18 = 1;
        int i19 = 0;
        long jCalculateDelay = 0;
        while (true) {
            Object[] objArr = this.mLatLngs;
            if (i18 >= objArr.length) {
                this.mRotateAnimatorSet.playSequentially(arrayList);
                return;
            }
            if (objArr[i19].equals(objArr[i18])) {
                i16 = i18;
            } else {
                Point point = this.mEarthMercatorProjection.toPoint(this.mLatLngs[i17]);
                Point point2 = this.mEarthMercatorProjection.toPoint(this.mLatLngs[i19]);
                Point point3 = this.mEarthMercatorProjection.toPoint(this.mLatLngs[i18]);
                double d16 = point2.f201983x;
                double d17 = d16 - point.f201983x;
                float f18 = f17;
                double d18 = point.f201984y;
                int i26 = i17;
                double d19 = point2.f201984y;
                int i27 = i18;
                int i28 = i19;
                float fCalculateAngle = (float) calculateAngle(d17, d18 - d19, point3.f201983x - d16, d19 - point3.f201984y);
                if (arrayList.size() == 0) {
                    IAnimatorModel iAnimatorModel = this.mAnimatorModel;
                    if (iAnimatorModel == null) {
                        return;
                    }
                    float rotation = iAnimatorModel.getRotation();
                    double[] dArrA = this.mIValueAnimatorStrategy.a();
                    i16 = i27;
                    fCalculateAngle = ((float) calculateAngle(dArrA[0], dArrA[1], point3.f201983x - point2.f201983x, point2.f201984y - point3.f201984y)) - rotation;
                    f16 = rotation;
                    j16 = 0;
                } else {
                    i16 = i27;
                    long jAbs = (long) ((this.mDuration * (((Math.abs(fCalculateAngle) * 3.141592653589793d) * 6.0d) / 180.0d)) / this.mSumDistance);
                    jCalculateDelay = calculateDelay(i26, i28) - (jAbs / 2);
                    j16 = jAbs;
                    f16 = f18;
                }
                float f19 = f16 + fCalculateAngle;
                arrayList.add(createRotateAnimator(f16, f19, j16, jCalculateDelay));
                f17 = f19;
                i17 = i28;
                i19 = i16;
            }
            i18 = i16 + 1;
        }
    }

    private void initValueAnimatorStrategy() {
        this.mIValueAnimatorStrategy = new a() { // from class: com.tencent.tencentmap.mapsdk.maps.model.RotateAnimationController.1
            @Override // com.tencent.tencentmap.mapsdk.maps.model.RotateAnimationController.a
            public final ValueAnimator a(float f16, float f17) {
                return AnonymousClass3.f201980a[RotateAnimationController.this.mModelType.ordinal()] != 1 ? ValueAnimator.ofFloat(f16, f17) : ValueAnimator.ofFloat(f16 * (-1.0f), f17 * (-1.0f));
            }

            @Override // com.tencent.tencentmap.mapsdk.maps.model.RotateAnimationController.a
            public final double[] a() {
                double[] dArr = {0.0d, 1.0d};
                int[] iArr = AnonymousClass3.f201980a;
                RotateAnimationController.this.mModelType.ordinal();
                return dArr;
            }
        };
    }

    public void cancelAnimation() {
        if (this.mRotateEnabled) {
            this.mRotateAnimatorSet.cancel();
        }
    }

    public void endAnimation() {
        if (this.mRotateEnabled) {
            this.mRotateAnimatorSet.end();
        }
    }

    public void startAnimation() {
        if (this.mRotateEnabled && !this.mRotateAnimatorSet.isRunning()) {
            this.mRotateAnimatorSet.start();
        }
    }
}
