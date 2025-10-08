package fl0;

import android.content.Context;
import android.hardware.Sensor;
import android.hardware.SensorManager;

/* loaded from: classes4.dex */
public abstract class s2 {
    public static final Sensor a(Context context, int i16) {
        Object objInvoke;
        kotlin.jvm.internal.o.g(context, "context");
        Object systemService = context.getSystemService("sensor");
        kotlin.jvm.internal.o.e(systemService, "null cannot be cast to non-null type android.hardware.SensorManager");
        for (Sensor sensor : ((SensorManager) systemService).getSensorList(-1)) {
            try {
                objInvoke = sensor.getClass().getDeclaredMethod("getHandle", new Class[0]).invoke(sensor, new Object[0]);
                kotlin.jvm.internal.o.e(objInvoke, "null cannot be cast to non-null type kotlin.Int");
            } catch (Throwable unused) {
            }
            if (i16 == ((Integer) objInvoke).intValue()) {
                return sensor;
            }
        }
        return null;
    }
}
