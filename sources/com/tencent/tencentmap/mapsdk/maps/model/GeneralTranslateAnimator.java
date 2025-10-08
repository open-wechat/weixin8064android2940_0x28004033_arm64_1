package com.tencent.tencentmap.mapsdk.maps.model;

import android.animation.ValueAnimator;
import android.view.animation.LinearInterpolator;
import com.tencent.tencentmap.mapsdk.maps.model.IAnimatorModel;
import com.tencent.tencentmap.mapsdk.maps.model.transform.OverlayAnimator;
import com.tencent.tencentmap.mapsdk.maps.model.transform.Point;
import com.tencent.tencentmap.mapsdk.maps.model.transform.SphericalMercatorProjection;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes11.dex */
public class GeneralTranslateAnimator extends OverlayAnimator {
    private List<IAnimatorModel.IAnimatorEndListener> mAnimatorEndListeners;
    private final IAnimatorModel mAnimatorModel;
    private double[] mDistances;
    private SphericalMercatorProjection mEarthMercatorProjection;
    private LatLng[] mLatLngs;
    private RotateAnimationController mRotateAnimationController;
    private double mSumDistance;

    /* renamed from: com.tencent.tencentmap.mapsdk.maps.model.GeneralTranslateAnimator$1 */
    public class AnonymousClass1 implements ValueAnimator.AnimatorUpdateListener {

        /* renamed from: a */
        final /* synthetic */ Point f201966a;

        /* renamed from: b */
        final /* synthetic */ Point f201967b;

        /* renamed from: c */
        final /* synthetic */ int f201968c;

        public AnonymousClass1(Point point, Point point2, int i16) {
            point = point;
            point = point2;
            i = i16;
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public final void onAnimationUpdate(ValueAnimator valueAnimator) throws NumberFormatException {
            if (point.equals(point)) {
                return;
            }
            double d16 = Double.parseDouble(String.valueOf(valueAnimator.getAnimatedValue()));
            double d17 = point.f201983x;
            double d18 = d17 + (((point.f201983x - d17) * d16) / GeneralTranslateAnimator.this.mDistances[i]);
            double d19 = point.f201984y;
            double d26 = d19 + (((point.f201984y - d19) * d16) / GeneralTranslateAnimator.this.mDistances[i]);
            if (GeneralTranslateAnimator.this.mAnimatorModel == null) {
                return;
            }
            GeneralTranslateAnimator.this.mAnimatorModel.setPosition(GeneralTranslateAnimator.this.mEarthMercatorProjection.toLatLng(new Point(d18, d26)));
        }
    }

    public static class Builder {
        private final IAnimatorModel animatorModel;
        private final long duration;
        private final LatLng[] latLngs;
        private boolean rotateEnabled = false;
        private float initRotate = 0.0f;
        private ModelType modelType = ModelType.MARKER_OVERLAY;

        public Builder(IAnimatorModel iAnimatorModel, long j16, LatLng[] latLngArr) {
            this.animatorModel = iAnimatorModel;
            this.duration = j16;
            this.latLngs = latLngArr;
        }

        public GeneralTranslateAnimator build() {
            return new GeneralTranslateAnimator(this);
        }

        public Builder initRotate(float f16) {
            this.initRotate = f16;
            return this;
        }

        public Builder modelType(ModelType modelType) {
            this.modelType = modelType;
            return this;
        }

        public Builder rotateEnabled(boolean z16) {
            this.rotateEnabled = z16;
            return this;
        }
    }

    public enum ModelType {
        MARKER_OVERLAY,
        MODEL_OVERLAY
    }

    public GeneralTranslateAnimator(Builder builder) {
        super(builder.animatorModel, builder.duration);
        this.mAnimatorModel = builder.animatorModel;
        if (builder.latLngs == null || builder.latLngs.length <= 0 || builder.duration < 0) {
            return;
        }
        this.mLatLngs = builder.latLngs;
        this.mAnimatorEndListeners = new ArrayList();
        this.mEarthMercatorProjection = new SphericalMercatorProjection();
        ArrayList arrayList = new ArrayList();
        this.mDistances = new double[this.mLatLngs.length - 1];
        int i16 = 0;
        while (true) {
            LatLng[] latLngArr = this.mLatLngs;
            if (i16 >= latLngArr.length - 1) {
                break;
            }
            int i17 = i16 + 1;
            this.mDistances[i16] = this.mEarthMercatorProjection.distanceBetween(latLngArr[i16], latLngArr[i17]);
            this.mSumDistance += this.mDistances[i16];
            i16 = i17;
        }
        for (int i18 = 0; i18 < this.mLatLngs.length - 1; i18++) {
            arrayList.add(createSegmentAnimator(i18));
        }
        getAnimatorSet().playSequentially(arrayList);
        this.mRotateAnimationController = new RotateAnimationController(builder.animatorModel, builder.duration, builder.modelType, builder.rotateEnabled, builder.initRotate, this.mLatLngs, this.mDistances, this.mSumDistance, this.mEarthMercatorProjection);
    }

    public void addAnimatorEndListener(IAnimatorModel.IAnimatorEndListener iAnimatorEndListener) {
        List<IAnimatorModel.IAnimatorEndListener> list = this.mAnimatorEndListeners;
        if (list == null || list.contains(iAnimatorEndListener) || iAnimatorEndListener == null) {
            return;
        }
        this.mAnimatorEndListeners.add(iAnimatorEndListener);
        addAnimationListener();
    }

    @Override // com.tencent.tencentmap.mapsdk.maps.model.transform.OverlayAnimator
    public void cancelAnimation() {
        super.cancelAnimation();
        if (this.mRotateAnimationController == null) {
            return;
        }
        synchronized (this) {
            this.mRotateAnimationController.cancelAnimation();
        }
    }

    @Override // com.tencent.tencentmap.mapsdk.maps.model.transform.OverlayAnimator
    public ValueAnimator createSegmentAnimator(int i16) {
        Point point = this.mEarthMercatorProjection.toPoint(this.mLatLngs[i16]);
        Point point2 = this.mEarthMercatorProjection.toPoint(this.mLatLngs[i16 + 1]);
        ValueAnimator valueAnimator = new ValueAnimator();
        valueAnimator.setDuration((long) ((getDuration() * this.mDistances[i16]) / this.mSumDistance));
        valueAnimator.setInterpolator(new LinearInterpolator());
        valueAnimator.setFloatValues((float) this.mDistances[i16]);
        valueAnimator.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.tencent.tencentmap.mapsdk.maps.model.GeneralTranslateAnimator.1

            /* renamed from: a */
            final /* synthetic */ Point f201966a;

            /* renamed from: b */
            final /* synthetic */ Point f201967b;

            /* renamed from: c */
            final /* synthetic */ int f201968c;

            public AnonymousClass1(Point point3, Point point22, int i162) {
                point = point3;
                point = point22;
                i = i162;
            }

            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator2) throws NumberFormatException {
                if (point.equals(point)) {
                    return;
                }
                double d16 = Double.parseDouble(String.valueOf(valueAnimator2.getAnimatedValue()));
                double d17 = point.f201983x;
                double d18 = d17 + (((point.f201983x - d17) * d16) / GeneralTranslateAnimator.this.mDistances[i]);
                double d19 = point.f201984y;
                double d26 = d19 + (((point.f201984y - d19) * d16) / GeneralTranslateAnimator.this.mDistances[i]);
                if (GeneralTranslateAnimator.this.mAnimatorModel == null) {
                    return;
                }
                GeneralTranslateAnimator.this.mAnimatorModel.setPosition(GeneralTranslateAnimator.this.mEarthMercatorProjection.toLatLng(new Point(d18, d26)));
            }
        });
        return valueAnimator;
    }

    @Override // com.tencent.tencentmap.mapsdk.maps.model.transform.OverlayAnimator
    public void endAnimation() {
        super.endAnimation();
        if (this.mRotateAnimationController == null) {
            return;
        }
        synchronized (this) {
            this.mRotateAnimationController.endAnimation();
        }
    }

    @Override // com.tencent.tencentmap.mapsdk.maps.model.transform.OverlayAnimator
    public void innerAnimationEnd() {
        List<IAnimatorModel.IAnimatorEndListener> list = this.mAnimatorEndListeners;
        if (list == null) {
            return;
        }
        Iterator<IAnimatorModel.IAnimatorEndListener> it = list.iterator();
        while (it.hasNext()) {
            it.next().onAnimatorEnd();
        }
    }

    public void removeAnimatorEndListener(IAnimatorModel.IAnimatorEndListener iAnimatorEndListener) {
        List<IAnimatorModel.IAnimatorEndListener> list = this.mAnimatorEndListeners;
        if (list == null) {
            return;
        }
        list.remove(iAnimatorEndListener);
        removeAnimationListener();
    }

    @Override // com.tencent.tencentmap.mapsdk.maps.model.transform.OverlayAnimator
    public void startAnimation() {
        super.startAnimation();
        if (this.mRotateAnimationController == null) {
            return;
        }
        synchronized (this) {
            this.mRotateAnimationController.startAnimation();
        }
    }
}
