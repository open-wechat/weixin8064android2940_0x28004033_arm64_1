package xv3;

import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import java.lang.ref.WeakReference;
import kotlin.jvm.internal.o;

/* loaded from: classes4.dex */
public final class f implements SensorEventListener {

    /* renamed from: e, reason: collision with root package name */
    public long f427897e;

    /* renamed from: g, reason: collision with root package name */
    public final WeakReference f427899g;

    /* renamed from: d, reason: collision with root package name */
    public float f427896d = 9.8f;

    /* renamed from: f, reason: collision with root package name */
    public float f427898f = 1.0f;

    public f(e eVar) {
        if (eVar != null) {
            this.f427899g = new WeakReference(eVar);
        }
    }

    @Override // android.hardware.SensorEventListener
    public void onAccuracyChanged(Sensor sensor, int i16) {
        SnsMethodCalculate.markStartTimeMs("onAccuracyChanged", "com.tencent.mm.plugin.sns.ad.widget.shakead.bidding.SnsAdShakeDetector$ShakeDetectListener");
        o.g(sensor, "sensor");
        SnsMethodCalculate.markEndTimeMs("onAccuracyChanged", "com.tencent.mm.plugin.sns.ad.widget.shakead.bidding.SnsAdShakeDetector$ShakeDetectListener");
    }

    @Override // android.hardware.SensorEventListener
    public void onSensorChanged(SensorEvent event) {
        e eVar;
        SnsMethodCalculate.markStartTimeMs("onSensorChanged", "com.tencent.mm.plugin.sns.ad.widget.shakead.bidding.SnsAdShakeDetector$ShakeDetectListener");
        o.g(event, "event");
        Sensor sensor = event.sensor;
        if (sensor != null && sensor.getType() == 1) {
            float[] fArr = event.values;
            float f16 = fArr[0];
            float f17 = fArr[1];
            float f18 = fArr[2];
            float fSqrt = (float) Math.sqrt((f16 * f16) + (f17 * f17) + (f18 * f18));
            long jCurrentTimeMillis = System.currentTimeMillis();
            if (jCurrentTimeMillis - this.f427897e > 1000) {
                float f19 = this.f427896d;
                if (fSqrt - f19 > this.f427898f * 9.8f) {
                    Math.abs(fSqrt - f19);
                    this.f427897e = jCurrentTimeMillis;
                    WeakReference weakReference = this.f427899g;
                    if (weakReference != null && (eVar = (e) weakReference.get()) != null) {
                        eVar.a();
                    }
                }
            }
            this.f427896d = fSqrt;
        }
        SnsMethodCalculate.markEndTimeMs("onSensorChanged", "com.tencent.mm.plugin.sns.ad.widget.shakead.bidding.SnsAdShakeDetector$ShakeDetectListener");
    }
}
