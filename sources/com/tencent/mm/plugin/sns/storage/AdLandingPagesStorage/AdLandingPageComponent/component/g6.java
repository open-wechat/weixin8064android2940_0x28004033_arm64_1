package com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component;

import android.content.Context;
import android.graphics.Bitmap;
import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;
import android.view.View;
import android.view.ViewGroup;
import android.widget.HorizontalScrollView;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.RelativeLayout;
import com.tencent.mm.R;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public class g6 extends a2 implements SensorEventListener {
    public float[] A;
    public boolean B;

    /* renamed from: s, reason: collision with root package name */
    public SensorManager f155472s;

    /* renamed from: t, reason: collision with root package name */
    public ProgressBar f155473t;

    /* renamed from: u, reason: collision with root package name */
    public Sensor f155474u;

    /* renamed from: v, reason: collision with root package name */
    public Sensor f155475v;

    /* renamed from: w, reason: collision with root package name */
    public ImageView f155476w;

    /* renamed from: x, reason: collision with root package name */
    public int f155477x;

    /* renamed from: y, reason: collision with root package name */
    public HorizontalScrollView f155478y;

    /* renamed from: z, reason: collision with root package name */
    public float[] f155479z;

    public g6(Context context, nx3.w wVar, ViewGroup viewGroup) {
        super(context, wVar, viewGroup);
        this.B = true;
    }

    @Override // com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.a2
    public boolean B(JSONObject jSONObject) throws JSONException {
        SnsMethodCalculate.markStartTimeMs("setComponentKVReportData", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPagePanoramaImageComponent");
        if (!super.B(jSONObject)) {
            SnsMethodCalculate.markEndTimeMs("setComponentKVReportData", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPagePanoramaImageComponent");
            return false;
        }
        try {
            SnsMethodCalculate.markStartTimeMs("getSwapCount", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPagePanoramaImageComponent");
            SnsMethodCalculate.markEndTimeMs("getSwapCount", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPagePanoramaImageComponent");
            jSONObject.put("swipeCount", 0);
            if (!this.B) {
                String strA = com.tencent.mm.sdk.platformtools.z2.a(L().imgeUrl);
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("urlMd5", strA);
                jSONObject2.put("needDownload", 1);
                jSONObject.put("imgUrlInfo", jSONObject2);
            }
            SnsMethodCalculate.markEndTimeMs("setComponentKVReportData", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPagePanoramaImageComponent");
            return true;
        } catch (JSONException e16) {
            com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.Sns.AdLandingPagePanoramaImageComponent", e16, "", new Object[0]);
            SnsMethodCalculate.markEndTimeMs("setComponentKVReportData", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPagePanoramaImageComponent");
            return false;
        }
    }

    @Override // com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.a2
    public void H() {
        SnsMethodCalculate.markStartTimeMs("viewWillAppear", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPagePanoramaImageComponent");
        super.H();
        SnsMethodCalculate.markStartTimeMs("registerListener", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPagePanoramaImageComponent");
        this.f155472s.registerListener(this, this.f155474u, 1);
        this.f155472s.registerListener(this, this.f155475v, 1);
        SnsMethodCalculate.markEndTimeMs("registerListener", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPagePanoramaImageComponent");
        SnsMethodCalculate.markEndTimeMs("viewWillAppear", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPagePanoramaImageComponent");
    }

    @Override // com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.a2
    public void K() {
        SnsMethodCalculate.markStartTimeMs("viewWillDisappear", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPagePanoramaImageComponent");
        super.K();
        SnsMethodCalculate.markStartTimeMs("unregisterListener", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPagePanoramaImageComponent");
        this.f155472s.unregisterListener(this);
        SnsMethodCalculate.markEndTimeMs("unregisterListener", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPagePanoramaImageComponent");
        SnsMethodCalculate.markEndTimeMs("viewWillDisappear", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPagePanoramaImageComponent");
    }

    public final nx3.w L() {
        SnsMethodCalculate.markStartTimeMs("getInfo", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPagePanoramaImageComponent");
        nx3.w wVar = (nx3.w) this.f155307e;
        SnsMethodCalculate.markEndTimeMs("getInfo", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPagePanoramaImageComponent");
        return wVar;
    }

    public void N(Bitmap bitmap) {
        SnsMethodCalculate.markStartTimeMs("setImage", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPagePanoramaImageComponent");
        if (bitmap == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.Sns.AdLandingPagePanoramaImageComponent", "when set image the bmp is null!", null);
            SnsMethodCalculate.markEndTimeMs("setImage", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPagePanoramaImageComponent");
            return;
        }
        if (this.f155476w == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.Sns.AdLandingPagePanoramaImageComponent", "when set image the imageView is null!", null);
            SnsMethodCalculate.markEndTimeMs("setImage", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPagePanoramaImageComponent");
            return;
        }
        if (bitmap.getHeight() == 0) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.Sns.AdLandingPagePanoramaImageComponent", "when set image the bmp.getHeight is 0!", null);
            SnsMethodCalculate.markEndTimeMs("setImage", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPagePanoramaImageComponent");
            return;
        }
        this.f155473t.setVisibility(8);
        this.f155476w.setImageBitmap(bitmap);
        this.f155476w.post(new f6(this));
        if (bitmap.getHeight() != 0) {
            int i16 = L().f315131n != 2.1474836E9f ? (int) L().f315131n : this.f155316q;
            this.f155476w.setLayoutParams(new RelativeLayout.LayoutParams((bitmap.getWidth() * i16) / bitmap.getHeight(), i16));
        }
        SnsMethodCalculate.markEndTimeMs("setImage", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPagePanoramaImageComponent");
    }

    @Override // com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.a2
    public void g() {
        SnsMethodCalculate.markStartTimeMs("createView", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPagePanoramaImageComponent");
        View view = this.f155313n;
        SensorManager sensorManager = (SensorManager) com.tencent.mm.sdk.platformtools.a3.f181960a.getSystemService("sensor");
        this.f155472s = sensorManager;
        this.f155474u = sensorManager.getDefaultSensor(1);
        this.f155475v = this.f155472s.getDefaultSensor(2);
        this.f155478y = (HorizontalScrollView) view.findViewById(R.id.f39299hr);
        this.f155476w = (ImageView) view.findViewById(R.id.f39300hs);
        ProgressBar progressBar = (ProgressBar) view.findViewById(R.id.lc6);
        this.f155473t = progressBar;
        progressBar.setVisibility(8);
        SnsMethodCalculate.markEndTimeMs("createView", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPagePanoramaImageComponent");
    }

    @Override // com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.a2
    public void j() throws Throwable {
        SnsMethodCalculate.markStartTimeMs("fillItem", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPagePanoramaImageComponent");
        if (!com.tencent.mm.vfs.w6.k(mx3.t0.l("adId", L().imgeUrl))) {
            this.B = false;
        }
        String str = L().imgeUrl;
        Bitmap bitmapH = mx3.t0.h(str);
        if (bitmapH != null) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Sns.AdLandingPagePanoramaImageComponent", "loaded cached image with  " + str, null);
            N(bitmapH);
        } else {
            SnsMethodCalculate.markStartTimeMs("startLoading", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPagePanoramaImageComponent");
            this.f155473t.setVisibility(0);
            SnsMethodCalculate.markEndTimeMs("startLoading", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPagePanoramaImageComponent");
            mx3.t0.c(str, false, L().f315125e, 0, new e6(this, str));
        }
        SnsMethodCalculate.markEndTimeMs("fillItem", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPagePanoramaImageComponent");
    }

    @Override // android.hardware.SensorEventListener
    public void onAccuracyChanged(Sensor sensor, int i16) {
        SnsMethodCalculate.markStartTimeMs("onAccuracyChanged", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPagePanoramaImageComponent");
        SnsMethodCalculate.markEndTimeMs("onAccuracyChanged", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPagePanoramaImageComponent");
    }

    @Override // android.hardware.SensorEventListener
    public void onSensorChanged(SensorEvent sensorEvent) {
        float[] fArr;
        SnsMethodCalculate.markStartTimeMs("onSensorChanged", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPagePanoramaImageComponent");
        if (sensorEvent.sensor.getType() == 1) {
            this.f155479z = sensorEvent.values;
        }
        if (sensorEvent.sensor.getType() == 2) {
            this.A = sensorEvent.values;
        }
        float[] fArr2 = this.f155479z;
        if (fArr2 != null && (fArr = this.A) != null) {
            float[] fArr3 = new float[9];
            if (SensorManager.getRotationMatrix(fArr3, new float[9], fArr2, fArr)) {
                float[] fArr4 = new float[3];
                SensorManager.getOrientation(fArr3, fArr4);
                float f16 = fArr4[2];
                int i16 = this.f155477x;
                if (i16 != 0) {
                    if (f16 > 10.0f) {
                        f16 = 10.0f;
                    }
                    if (f16 < -10.0f) {
                        f16 = -10.0f;
                    }
                    this.f155478y.scrollBy((int) ((i16 * f16) / 10.0f), 0);
                }
            }
        }
        SnsMethodCalculate.markEndTimeMs("onSensorChanged", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPagePanoramaImageComponent");
    }

    @Override // com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.a2
    public int t() {
        SnsMethodCalculate.markStartTimeMs("getLayout", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPagePanoramaImageComponent");
        SnsMethodCalculate.markEndTimeMs("getLayout", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPagePanoramaImageComponent");
        return R.layout.cp_;
    }

    @Override // com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.a2
    public boolean y() {
        SnsMethodCalculate.markStartTimeMs("isExposure", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPagePanoramaImageComponent");
        if (r() >= ((int) (v().getHeight() * 0.1f))) {
            SnsMethodCalculate.markEndTimeMs("isExposure", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPagePanoramaImageComponent");
            return true;
        }
        SnsMethodCalculate.markEndTimeMs("isExposure", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPagePanoramaImageComponent");
        return false;
    }
}
