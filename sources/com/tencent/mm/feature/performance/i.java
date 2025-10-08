package com.tencent.mm.feature.performance;

import android.hardware.Sensor;
import android.hardware.SensorManager;
import java.util.Map;

/* loaded from: classes8.dex */
public final class i extends SensorManager.DynamicSensorCallback {

    /* renamed from: a, reason: collision with root package name */
    public final oh5.g f63642a = oh5.h.b(oh5.i.f319903d, h.f63633d);

    @Override // android.hardware.SensorManager.DynamicSensorCallback
    public void onDynamicSensorConnected(Sensor sensor) {
        kotlin.jvm.internal.o.g(sensor, "sensor");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.BatteryMonitorService", "onDynamicSensorConnected: type=" + sensor.getType() + '/' + sensor.getStringType() + ", name=" + sensor.getName() + ", power=" + sensor.getPower(), null);
        zn.a.a(1, "statSensor", null, null, "sensorDynamic-1", String.valueOf(sensor.getType()), sensor.getStringType(), sensor.getName());
        ((Map) this.f63642a.getValue()).put(Integer.valueOf(sensor.getType()), Long.valueOf(System.currentTimeMillis()));
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x003c  */
    @Override // android.hardware.SensorManager.DynamicSensorCallback
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onDynamicSensorDisconnected(android.hardware.Sensor r11) {
        /*
            r10 = this;
            java.lang.String r0 = "sensor"
            kotlin.jvm.internal.o.g(r11, r0)
            oh5.g r0 = r10.f63642a
            java.lang.Object r1 = r0.getValue()
            java.util.Map r1 = (java.util.Map) r1
            int r2 = r11.getType()
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            java.lang.Object r1 = r1.get(r2)
            java.lang.Long r1 = (java.lang.Long) r1
            r2 = 1
            r3 = 0
            r4 = 0
            if (r1 == 0) goto L3c
            long r6 = r1.longValue()
            int r6 = (r6 > r4 ? 1 : (r6 == r4 ? 0 : -1))
            if (r6 <= 0) goto L2b
            r6 = r2
            goto L2c
        L2b:
            r6 = 0
        L2c:
            if (r6 == 0) goto L2f
            goto L30
        L2f:
            r1 = r3
        L30:
            if (r1 == 0) goto L3c
            long r6 = r1.longValue()
            long r8 = java.lang.System.currentTimeMillis()
            long r8 = r8 - r6
            goto L3d
        L3c:
            r8 = r4
        L3d:
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r6 = "onDynamicSensorConnected: type="
            r1.<init>(r6)
            int r6 = r11.getType()
            r1.append(r6)
            r6 = 47
            r1.append(r6)
            java.lang.String r6 = r11.getStringType()
            r1.append(r6)
            java.lang.String r6 = ", name="
            r1.append(r6)
            java.lang.String r6 = r11.getName()
            r1.append(r6)
            java.lang.String r6 = ", power="
            r1.append(r6)
            float r6 = r11.getPower()
            r1.append(r6)
            java.lang.String r6 = ",durationMs="
            r1.append(r6)
            r1.append(r8)
            java.lang.String r1 = r1.toString()
            java.lang.String r6 = "MicroMsg.BatteryMonitorService"
            com.tencent.mm.sdk.platformtools.m2.j(r6, r1, r3)
            java.util.LinkedHashMap r1 = new java.util.LinkedHashMap
            r1.<init>()
            r6 = 60000(0xea60, float:8.4078E-41)
            long r6 = (long) r6
            long r8 = r8 / r6
            java.lang.Long r6 = java.lang.Long.valueOf(r8)
            java.lang.String r7 = "deltaMin"
            r1.put(r7, r6)
            int r6 = r11.getType()
            java.lang.String r6 = java.lang.String.valueOf(r6)
            java.lang.String r7 = r11.getStringType()
            java.lang.String r8 = r11.getName()
            java.lang.String r9 = "sensorDynamic-0"
            java.lang.String[] r6 = new java.lang.String[]{r9, r6, r7, r8}
            java.lang.String r7 = "statSensor"
            zn.a.a(r2, r7, r3, r1, r6)
            java.lang.Object r0 = r0.getValue()
            java.util.Map r0 = (java.util.Map) r0
            int r11 = r11.getType()
            java.lang.Integer r11 = java.lang.Integer.valueOf(r11)
            java.lang.Long r1 = java.lang.Long.valueOf(r4)
            r0.put(r11, r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.feature.performance.i.onDynamicSensorDisconnected(android.hardware.Sensor):void");
    }
}
