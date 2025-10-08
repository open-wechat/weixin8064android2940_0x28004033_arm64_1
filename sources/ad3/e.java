package ad3;

import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;
import android.os.Handler;
import android.os.HandlerThread;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: classes11.dex */
public class e implements SensorEventListener {

    /* renamed from: e */
    public final d f2535e;

    /* renamed from: d */
    public final AtomicBoolean f2534d = new AtomicBoolean(false);

    /* renamed from: f */
    public final Map f2536f = new HashMap();

    /* renamed from: h */
    public HandlerThread f2538h = null;

    /* renamed from: i */
    public Handler f2539i = null;

    /* renamed from: g */
    public final SensorManager f2537g = (SensorManager) a3.f181960a.getApplicationContext().getSystemService("sensor");

    public e(d dVar) {
        this.f2535e = null;
        this.f2535e = dVar;
    }

    @Override // android.hardware.SensorEventListener
    public void onAccuracyChanged(Sensor sensor, int i16) {
    }

    @Override // android.hardware.SensorEventListener
    public void onSensorChanged(SensorEvent sensorEvent) {
        ArrayList arrayList;
        try {
            int iA = bd3.a.a(sensorEvent.sensor.getType());
            f fVar = (f) ((HashMap) this.f2536f).get(Integer.valueOf(iA));
            if (fVar == null) {
                return;
            }
            fVar.a(sensorEvent);
            List list = fVar.f2543d;
            if (((ArrayList) list).size() < 20) {
                arrayList = null;
            } else {
                ArrayList arrayList2 = new ArrayList(list);
                ((ArrayList) list).clear();
                arrayList = arrayList2;
            }
            if (arrayList == null) {
                return;
            }
            ((c) this.f2535e).c(2, iA, arrayList, 0L);
        } catch (Throwable th6) {
            m2.e("MicroMsg.NormsgSensorListener", "onSensorChanged() error:" + th6.toString(), null);
        }
    }
}
