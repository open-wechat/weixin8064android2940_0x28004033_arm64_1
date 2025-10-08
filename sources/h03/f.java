package h03;

import android.hardware.Sensor;
import android.hardware.SensorManager;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;

/* loaded from: classes11.dex */
public final class f {

    /* renamed from: a */
    public static final f f257246a = new f();

    /* renamed from: b */
    public static final ArrayList f257247b = new ArrayList();

    /* renamed from: c */
    public static final e f257248c = new e();

    /* renamed from: d */
    public static SensorManager f257249d;

    public final void a(d listener) {
        kotlin.jvm.internal.o.g(listener, "listener");
        ArrayList arrayList = f257247b;
        arrayList.add(listener);
        if (arrayList.size() == 1) {
            m2.j("MicroMsg.LiteAppMapSensorHelper", "startListener", null);
            if (f257249d == null) {
                Object systemService = a3.f181960a.getSystemService("sensor");
                kotlin.jvm.internal.o.e(systemService, "null cannot be cast to non-null type android.hardware.SensorManager");
                SensorManager sensorManager = (SensorManager) systemService;
                f257249d = sensorManager;
                Sensor defaultSensor = sensorManager.getDefaultSensor(3);
                SensorManager sensorManager2 = f257249d;
                kotlin.jvm.internal.o.d(sensorManager2);
                sensorManager2.registerListener(f257248c, defaultSensor, 1);
            }
        }
    }

    public final void b(d listener) {
        kotlin.jvm.internal.o.g(listener, "listener");
        ArrayList arrayList = f257247b;
        arrayList.remove(listener);
        if (arrayList.isEmpty()) {
            m2.j("MicroMsg.LiteAppMapSensorHelper", "endListener", null);
            SensorManager sensorManager = f257249d;
            if (sensorManager != null) {
                sensorManager.unregisterListener(f257248c);
                f257249d = null;
            }
        }
    }
}
