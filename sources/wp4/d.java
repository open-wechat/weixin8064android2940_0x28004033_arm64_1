package wp4;

import android.content.Context;
import android.hardware.Sensor;
import android.hardware.SensorManager;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.List;

/* loaded from: classes11.dex */
public class d {

    /* renamed from: a */
    public final SensorManager f394259a = (SensorManager) a3.f181960a.getSystemService("sensor");

    /* renamed from: b */
    public c f394260b;

    public d(Context context) {
    }

    public final boolean a() {
        SensorManager sensorManager = this.f394259a;
        if (sensorManager == null) {
            m2.e("MicroMsg.ShakeSensorService", "cannot init sensor manager", null);
            return false;
        }
        List<Sensor> sensorList = sensorManager.getSensorList(1);
        return sensorList != null && sensorList.size() > 0;
    }

    public void b(c cVar) {
        c();
        if (!a()) {
            m2.e("MicroMsg.ShakeSensorService", "no sensor found for shake detection", null);
            return;
        }
        this.f394260b = cVar;
        SensorManager sensorManager = this.f394259a;
        sensorManager.registerListener(cVar, sensorManager.getDefaultSensor(1), 1);
    }

    public void c() {
        c cVar = this.f394260b;
        if (cVar != null) {
            cVar.onRelease();
            c cVar2 = this.f394260b;
            SensorManager sensorManager = this.f394259a;
            sensorManager.unregisterListener(cVar2, sensorManager.getDefaultSensor(1));
            this.f394260b = null;
        }
    }
}
