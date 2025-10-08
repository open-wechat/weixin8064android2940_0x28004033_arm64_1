package com.tencent.mm.plugin.appbrand.jsapi.sensor;

import android.hardware.Sensor;
import android.hardware.SensorEvent;
import com.tencent.mm.plugin.appbrand.utils.k2;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes8.dex */
public abstract class y extends l0 {

    /* renamed from: d, reason: collision with root package name */
    public boolean f78147d;

    /* renamed from: e, reason: collision with root package name */
    public final k2 f78148e;

    /* renamed from: f, reason: collision with root package name */
    public final w f78149f;

    public y(com.tencent.mm.plugin.appbrand.jsapi.l lVar) {
        super(lVar);
        w wVar = new w();
        this.f78149f = wVar;
        wVar.p(lVar);
        this.f78148e = new k2(f0.f78099e.I(), new x(this, lVar));
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.sensor.l0
    public void h(boolean z16) {
        this.f78147d = z16;
    }

    @Override // android.hardware.SensorEventListener
    public void onAccuracyChanged(Sensor sensor, int i16) {
    }

    @Override // android.hardware.SensorEventListener
    public void onSensorChanged(SensorEvent sensorEvent) {
        if (!this.f78147d && sensorEvent.sensor.getType() == 4) {
            float[] fArr = sensorEvent.values;
            if (fArr == null || fArr.length < 3) {
                m2.s("MicroMsg.JsApiEnableGyroscope", "deviceMotion sensor callback data invalidate.", null);
            } else {
                this.f78148e.a(fArr);
            }
        }
    }
}
