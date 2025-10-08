package sr3;

import android.content.Context;
import android.hardware.Sensor;
import android.hardware.SensorManager;
import com.tencent.mm.plugin.report.service.g0;
import com.tencent.mm.sdk.platformtools.a3;

/* loaded from: classes4.dex */
public class g {

    /* renamed from: a */
    public final b f358395a;

    public g() {
        Context context = a3.f181960a;
        SensorManager sensorManager = (SensorManager) context.getSystemService("sensor");
        Sensor defaultSensor = sensorManager.getDefaultSensor(4);
        if (defaultSensor != null) {
            this.f358395a = new f(context, defaultSensor);
            g0.INSTANCE.y(1572, 10);
            return;
        }
        Sensor defaultSensor2 = sensorManager.getDefaultSensor(9);
        if (defaultSensor2 == null) {
            g0.INSTANCE.y(1572, 12);
        } else {
            this.f358395a = new d(context, defaultSensor2);
            g0.INSTANCE.y(1572, 11);
        }
    }
}
