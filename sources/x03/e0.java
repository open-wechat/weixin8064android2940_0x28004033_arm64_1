package x03;

import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import com.tencent.wxmm.v2helper;
import java.lang.ref.WeakReference;
import java.util.HashSet;
import java.util.Iterator;

/* loaded from: classes13.dex */
public class e0 implements SensorEventListener {

    /* renamed from: d */
    public float f419202d = 0.0f;

    /* renamed from: e */
    public long f419203e = 200;

    /* renamed from: f */
    public final /* synthetic */ f0 f419204f;

    public e0(f0 f0Var) {
        this.f419204f = f0Var;
    }

    @Override // android.hardware.SensorEventListener
    public void onAccuracyChanged(Sensor sensor, int i16) {
    }

    @Override // android.hardware.SensorEventListener
    public void onSensorChanged(SensorEvent sensorEvent) {
        if (sensorEvent.sensor.getType() == 3) {
            long jCurrentTimeMillis = System.currentTimeMillis() - this.f419203e;
            float f16 = sensorEvent.values[0];
            if (f16 <= 0.0f) {
                f16 += (((((int) f16) * (-1)) / v2helper.VOIP_ENC_HEIGHT_LV1) + 1) * v2helper.VOIP_ENC_HEIGHT_LV1;
            }
            float f17 = f16 % 360.0f;
            if (jCurrentTimeMillis <= 200 || Math.abs(f17 - this.f419202d) <= 3.0f) {
                return;
            }
            f0 f0Var = this.f419204f;
            f0Var.f419213h = f17;
            HashSet hashSet = f0Var.f419208c;
            if (hashSet != null) {
                hashSet.size();
            }
            if (hashSet != null) {
                Iterator it = hashSet.iterator();
                while (it.hasNext()) {
                    WeakReference weakReference = (WeakReference) it.next();
                    if (weakReference != null && weakReference.get() != null) {
                        ((d0) weakReference.get()).a(f0Var.f419214i ? f0Var.f419209d : f0Var.f419213h);
                    }
                }
            }
            this.f419202d = f17;
            this.f419203e = System.currentTimeMillis();
        }
    }
}
