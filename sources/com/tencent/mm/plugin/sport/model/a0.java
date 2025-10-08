package com.tencent.mm.plugin.sport.model;

import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import com.tencent.mm.sdk.platformtools.m2;
import java.lang.ref.WeakReference;
import java.util.LinkedHashMap;

/* loaded from: classes8.dex */
public final class a0 implements SensorEventListener {

    /* renamed from: d, reason: collision with root package name */
    public long f161883d;

    /* renamed from: e, reason: collision with root package name */
    public final WeakReference f161884e;

    public a0(SensorEventListener originListener) {
        kotlin.jvm.internal.o.g(originListener, "originListener");
        this.f161884e = new WeakReference(originListener);
    }

    @Override // android.hardware.SensorEventListener
    public void onAccuracyChanged(Sensor sensor, int i16) {
        SensorEventListener sensorEventListener = (SensorEventListener) this.f161884e.get();
        if (sensorEventListener != null) {
            sensorEventListener.onAccuracyChanged(sensor, i16);
        }
    }

    @Override // android.hardware.SensorEventListener
    public void onSensorChanged(SensorEvent sensorEvent) {
        SensorEventListener sensorEventListener = (SensorEventListener) this.f161884e.get();
        if (sensorEventListener != null) {
            sensorEventListener.onSensorChanged(sensorEvent);
        }
        Sensor sensor = sensorEvent != null ? sensorEvent.sensor : null;
        StringBuilder sb6 = new StringBuilder("onSensorChanged: type=");
        sb6.append(sensor != null ? Integer.valueOf(sensor.getType()) : null);
        sb6.append('/');
        sb6.append(sensor != null ? sensor.getStringType() : null);
        sb6.append(", name=");
        sb6.append(sensor != null ? sensor.getName() : null);
        sb6.append(", power=");
        sb6.append(sensor != null ? Float.valueOf(sensor.getPower()) : null);
        m2.j("MicroMsg.SportSensorListener", sb6.toString(), null);
        if (nl.o.j(false, 1, null)) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            Long lValueOf = Long.valueOf(this.f161883d);
            if (!(lValueOf.longValue() > 0)) {
                lValueOf = null;
            }
            if (lValueOf != null) {
                lValueOf.longValue();
                linkedHashMap.put("delta-millis", Long.valueOf(jCurrentTimeMillis - this.f161883d));
            }
            if (nl.o.k(100)) {
                Throwable th6 = new Throwable();
                String[] strArr = new String[2];
                strArr[0] = "sensorChanged";
                strArr[1] = sensorEvent != null ? sensorEvent.toString() : null;
                zn.a.a(1, "statSensor", th6, linkedHashMap, strArr);
            }
            this.f161883d = jCurrentTimeMillis;
        }
    }
}
