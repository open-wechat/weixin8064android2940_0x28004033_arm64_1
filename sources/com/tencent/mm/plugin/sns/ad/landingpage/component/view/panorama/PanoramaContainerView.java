package com.tencent.mm.plugin.sns.ad.landingpage.component.view.panorama;

import android.content.Context;
import android.graphics.Bitmap;
import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.HorizontalScrollView;
import android.widget.ImageView;
import android.widget.ProgressBar;
import com.tencent.mm.R;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import ns3.a;
import oh5.f0;

@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u00012\u00020\u0002B\u001b\b\u0016\u0012\u0006\u0010\u0013\u001a\u00020\u0012\u0012\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014\u00a2\u0006\u0004\b\u0016\u0010\u0017B#\b\u0016\u0012\u0006\u0010\u0013\u001a\u00020\u0012\u0012\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014\u0012\u0006\u0010\u0018\u001a\u00020\u0003\u00a2\u0006\u0004\b\u0016\u0010\u0019J\u0010\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0003H\u0002J\u0010\u0010\t\u001a\u00020\u00052\b\u0010\b\u001a\u0004\u0018\u00010\u0007R\"\u0010\u0011\u001a\u00020\n8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010\u00a8\u0006\u001a"}, d2 = {"Lcom/tencent/mm/plugin/sns/ad/landingpage/component/view/panorama/PanoramaContainerView;", "Landroid/widget/FrameLayout;", "Landroid/hardware/SensorEventListener;", "", "imageWidth", "Loh5/f0;", "setImageCenterToViewport", "Landroid/graphics/Bitmap;", "bmp", "setImageBitmap", "", "q", "Z", "getShouldResponseTouchEvent", "()Z", "setShouldResponseTouchEvent", "(Z)V", "shouldResponseTouchEvent", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "defStyleAttr", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "plugin-sns_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes4.dex */
public final class PanoramaContainerView extends FrameLayout implements SensorEventListener {

    /* renamed from: d, reason: collision with root package name */
    public ImageView f153310d;

    /* renamed from: e, reason: collision with root package name */
    public ProgressBar f153311e;

    /* renamed from: f, reason: collision with root package name */
    public HorizontalScrollView f153312f;

    /* renamed from: g, reason: collision with root package name */
    public int f153313g;

    /* renamed from: h, reason: collision with root package name */
    public int f153314h;

    /* renamed from: i, reason: collision with root package name */
    public final SensorManager f153315i;

    /* renamed from: m, reason: collision with root package name */
    public boolean f153316m;

    /* renamed from: n, reason: collision with root package name */
    public float[] f153317n;

    /* renamed from: o, reason: collision with root package name */
    public float[] f153318o;

    /* renamed from: p, reason: collision with root package name */
    public int f153319p;

    /* renamed from: q, reason: collision with root package name and from kotlin metadata */
    public boolean shouldResponseTouchEvent;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public PanoramaContainerView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        o.g(context, "context");
    }

    public static final /* synthetic */ void a(PanoramaContainerView panoramaContainerView, int i16) {
        SnsMethodCalculate.markStartTimeMs("access$setImageCenterToViewport", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.panorama.PanoramaContainerView");
        panoramaContainerView.setImageCenterToViewport(i16);
        SnsMethodCalculate.markEndTimeMs("access$setImageCenterToViewport", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.panorama.PanoramaContainerView");
    }

    private final void setImageCenterToViewport(int i16) {
        SnsMethodCalculate.markStartTimeMs("setImageCenterToViewport", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.panorama.PanoramaContainerView");
        HorizontalScrollView horizontalScrollView = this.f153312f;
        if (horizontalScrollView == null) {
            SnsMethodCalculate.markEndTimeMs("setImageCenterToViewport", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.panorama.PanoramaContainerView");
            return;
        }
        int i17 = this.f153314h;
        if (i16 > i17) {
            int i18 = (i16 - i17) / 2;
            this.f153319p = i18;
            horizontalScrollView.scrollBy(i18, 0);
        }
        SnsMethodCalculate.markEndTimeMs("setImageCenterToViewport", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.panorama.PanoramaContainerView");
    }

    public final void b(boolean z16) {
        SnsMethodCalculate.markStartTimeMs("showLoadingProgress", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.panorama.PanoramaContainerView");
        ProgressBar progressBar = this.f153311e;
        if (progressBar == null) {
            SnsMethodCalculate.markEndTimeMs("showLoadingProgress", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.panorama.PanoramaContainerView");
            return;
        }
        if (z16) {
            progressBar.setVisibility(0);
        } else {
            progressBar.setVisibility(8);
        }
        SnsMethodCalculate.markEndTimeMs("showLoadingProgress", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.panorama.PanoramaContainerView");
    }

    public final boolean getShouldResponseTouchEvent() {
        SnsMethodCalculate.markStartTimeMs("getShouldResponseTouchEvent", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.panorama.PanoramaContainerView");
        boolean z16 = this.shouldResponseTouchEvent;
        SnsMethodCalculate.markEndTimeMs("getShouldResponseTouchEvent", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.panorama.PanoramaContainerView");
        return z16;
    }

    @Override // android.hardware.SensorEventListener
    public void onAccuracyChanged(Sensor sensor, int i16) {
        SnsMethodCalculate.markStartTimeMs("onAccuracyChanged", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.panorama.PanoramaContainerView");
        m2.j("SnsAd.PanoramaView", "the onAccuracyChanged is called, accuracy is " + i16, null);
        SnsMethodCalculate.markEndTimeMs("onAccuracyChanged", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.panorama.PanoramaContainerView");
    }

    @Override // android.view.View
    public void onFinishInflate() {
        SnsMethodCalculate.markStartTimeMs("onFinishInflate", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.panorama.PanoramaContainerView");
        super.onFinishInflate();
        this.f153312f = (HorizontalScrollView) findViewById(R.id.n5c);
        this.f153310d = (ImageView) findViewById(R.id.n5a);
        this.f153311e = (ProgressBar) findViewById(R.id.n5b);
        SnsMethodCalculate.markEndTimeMs("onFinishInflate", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.panorama.PanoramaContainerView");
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        SnsMethodCalculate.markStartTimeMs("onInterceptTouchEvent", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.panorama.PanoramaContainerView");
        boolean zOnInterceptTouchEvent = this.shouldResponseTouchEvent ? super.onInterceptTouchEvent(motionEvent) : true;
        SnsMethodCalculate.markEndTimeMs("onInterceptTouchEvent", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.panorama.PanoramaContainerView");
        return zOnInterceptTouchEvent;
    }

    @Override // android.hardware.SensorEventListener
    public void onSensorChanged(SensorEvent sensorEvent) {
        float[] fArr;
        SnsMethodCalculate.markStartTimeMs("onSensorChanged", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.panorama.PanoramaContainerView");
        HorizontalScrollView horizontalScrollView = this.f153312f;
        if (horizontalScrollView == null) {
            SnsMethodCalculate.markEndTimeMs("onSensorChanged", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.panorama.PanoramaContainerView");
            return;
        }
        if ((sensorEvent != null ? sensorEvent.sensor : null) != null) {
            if ((sensorEvent != null ? sensorEvent.values : null) != null) {
                if (sensorEvent.sensor.getType() == 1) {
                    this.f153317n = sensorEvent.values;
                }
                if (sensorEvent.sensor.getType() == 2) {
                    this.f153318o = sensorEvent.values;
                }
                float[] fArr2 = this.f153317n;
                if (fArr2 != null && (fArr = this.f153318o) != null) {
                    float[] fArr3 = new float[9];
                    if (SensorManager.getRotationMatrix(fArr3, new float[9], fArr2, fArr)) {
                        float[] fArr4 = new float[3];
                        SensorManager.getOrientation(fArr3, fArr4);
                        float f16 = fArr4[2];
                        if (this.f153319p != 0) {
                            horizontalScrollView.scrollBy((int) Math.rint((this.f153319p * (Float.min(Math.abs(f16), 10.0f) * Math.signum(f16))) / 10.0f), 0);
                        }
                    }
                }
                SnsMethodCalculate.markEndTimeMs("onSensorChanged", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.panorama.PanoramaContainerView");
                return;
            }
        }
        SnsMethodCalculate.markEndTimeMs("onSensorChanged", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.panorama.PanoramaContainerView");
    }

    public final void setImageBitmap(Bitmap bitmap) {
        SnsMethodCalculate.markStartTimeMs("setImageBitmap", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.panorama.PanoramaContainerView");
        ImageView imageView = this.f153310d;
        if (imageView == null) {
            SnsMethodCalculate.markEndTimeMs("setImageBitmap", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.panorama.PanoramaContainerView");
            return;
        }
        int i16 = this.f153313g;
        f0 f0Var = null;
        if (bitmap == null) {
            imageView.setImageBitmap(null);
        } else {
            imageView.setImageBitmap(bitmap);
            kotlin.jvm.internal.f0 f0Var2 = new kotlin.jvm.internal.f0();
            f0Var2.f292775d = bitmap.getWidth();
            if (i16 > 0 && bitmap.getHeight() > 0 && bitmap.getHeight() != i16) {
                int iCeil = (int) Math.ceil(((bitmap.getWidth() * i16) * 1.0f) / bitmap.getHeight());
                ViewGroup.LayoutParams layoutParams = imageView.getLayoutParams();
                if (layoutParams != null) {
                    layoutParams.height = i16;
                    layoutParams.width = iCeil;
                    imageView.requestLayout();
                    f0Var = f0.f319900a;
                }
                if (f0Var == null) {
                    imageView.setLayoutParams(new ViewGroup.LayoutParams(iCeil, i16));
                }
                f0Var2.f292775d = iCeil;
            }
            imageView.addOnLayoutChangeListener(new a(f0Var2, imageView, this));
        }
        SnsMethodCalculate.markEndTimeMs("setImageBitmap", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.panorama.PanoramaContainerView");
    }

    public final void setShouldResponseTouchEvent(boolean z16) {
        SnsMethodCalculate.markStartTimeMs("setShouldResponseTouchEvent", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.panorama.PanoramaContainerView");
        this.shouldResponseTouchEvent = z16;
        SnsMethodCalculate.markEndTimeMs("setShouldResponseTouchEvent", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.panorama.PanoramaContainerView");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PanoramaContainerView(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16, 0);
        o.g(context, "context");
        this.shouldResponseTouchEvent = true;
        Object systemService = context.getSystemService("sensor");
        this.f153315i = systemService instanceof SensorManager ? (SensorManager) systemService : null;
    }
}
