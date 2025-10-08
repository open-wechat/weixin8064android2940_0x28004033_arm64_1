package com.tencent.mm.plugin.appbrand.jsapi.sensor;

import android.hardware.Sensor;
import android.hardware.SensorEvent;
import com.tencent.mm.plugin.appbrand.utils.k2;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes8.dex */
public abstract class e extends l0 {

    /* renamed from: e */
    public boolean f78096e = false;

    /* renamed from: d */
    public final k2 f78095d = new k2(f0.f78099e.I(), new d(this));

    @Override // com.tencent.mm.plugin.appbrand.jsapi.sensor.l0
    public void h(boolean z16) {
        this.f78096e = z16;
    }

    @Override // android.hardware.SensorEventListener
    public void onAccuracyChanged(Sensor sensor, int i16) {
    }

    @Override // android.hardware.SensorEventListener
    public void onSensorChanged(SensorEvent sensorEvent) {
        if (!this.f78096e && sensorEvent.sensor.getType() == 1) {
            float[] fArr = sensorEvent.values;
            if (fArr == null || fArr.length < 3) {
                m2.s("MicroMsg.JsApiEnableAccelerometer", "ACCELEROMETER sensor callback data invalidate.", null);
            } else {
                this.f78095d.a(fArr);
            }
        }
    }
}
