package wx3;

import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.os.Message;
import com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.widget.SphereImageView.SphereImageView;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import java.lang.ref.WeakReference;

/* loaded from: classes13.dex */
public class b0 implements SensorEventListener {

    /* renamed from: d, reason: collision with root package name */
    public long f417958d = 0;

    /* renamed from: e, reason: collision with root package name */
    public final WeakReference f417959e;

    public b0(SphereImageView sphereImageView) {
        this.f417959e = new WeakReference(sphereImageView);
    }

    @Override // android.hardware.SensorEventListener
    public void onAccuracyChanged(Sensor sensor, int i16) {
        SnsMethodCalculate.markStartTimeMs("onAccuracyChanged", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.widget.SphereImageView.SphereImageView$GyroSensorEventListener");
        SnsMethodCalculate.markEndTimeMs("onAccuracyChanged", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.widget.SphereImageView.SphereImageView$GyroSensorEventListener");
    }

    @Override // android.hardware.SensorEventListener
    public void onSensorChanged(SensorEvent sensorEvent) {
        SnsMethodCalculate.markStartTimeMs("onSensorChanged", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.widget.SphereImageView.SphereImageView$GyroSensorEventListener");
        SphereImageView sphereImageView = (SphereImageView) this.f417959e.get();
        if (sphereImageView == null) {
            SnsMethodCalculate.markEndTimeMs("onSensorChanged", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.widget.SphereImageView.SphereImageView$GyroSensorEventListener");
            return;
        }
        if (sensorEvent.sensor.getType() == 4) {
            if (this.f417958d != 0) {
                long jCurrentTimeMillis = System.currentTimeMillis();
                float f16 = (jCurrentTimeMillis - this.f417958d) / 1000.0f;
                if (f16 < 0.012d) {
                    SnsMethodCalculate.markEndTimeMs("onSensorChanged", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.widget.SphereImageView.SphereImageView$GyroSensorEventListener");
                    return;
                }
                this.f417958d = jCurrentTimeMillis;
                float[] fArrF = SphereImageView.f(sphereImageView);
                fArrF[0] = fArrF[0] + (sensorEvent.values[0] * f16);
                float[] fArrF2 = SphereImageView.f(sphereImageView);
                fArrF2[1] = fArrF2[1] + (sensorEvent.values[1] * f16);
                float[] fArrF3 = SphereImageView.f(sphereImageView);
                fArrF3[2] = fArrF3[2] + (sensorEvent.values[2] * f16);
                float degrees = (float) Math.toDegrees(SphereImageView.f(sphereImageView)[0]);
                float degrees2 = (float) Math.toDegrees(SphereImageView.f(sphereImageView)[1]);
                Math.toDegrees(SphereImageView.f(sphereImageView)[2]);
                d0 d0Var = new d0();
                SnsMethodCalculate.markStartTimeMs("setSensorX", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.widget.SphereImageView.SphereImageView$SensorData");
                d0Var.f417969a = degrees2;
                SnsMethodCalculate.markEndTimeMs("setSensorX", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.widget.SphereImageView.SphereImageView$SensorData");
                SnsMethodCalculate.markStartTimeMs("setSensorY", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.widget.SphereImageView.SphereImageView$SensorData");
                d0Var.f417970b = degrees;
                SnsMethodCalculate.markEndTimeMs("setSensorY", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.widget.SphereImageView.SphereImageView$SensorData");
                SnsMethodCalculate.markStartTimeMs("setSensorZ", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.widget.SphereImageView.SphereImageView$SensorData");
                SnsMethodCalculate.markEndTimeMs("setSensorZ", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.widget.SphereImageView.SphereImageView$SensorData");
                Message messageObtain = Message.obtain();
                messageObtain.what = 1;
                messageObtain.obj = d0Var;
                sphereImageView.f156181J.sendMessage(messageObtain);
            } else {
                this.f417958d = System.currentTimeMillis();
            }
        }
        SnsMethodCalculate.markEndTimeMs("onSensorChanged", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.widget.SphereImageView.SphereImageView$GyroSensorEventListener");
    }
}
