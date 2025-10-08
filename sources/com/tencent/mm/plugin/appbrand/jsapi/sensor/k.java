package com.tencent.mm.plugin.appbrand.jsapi.sensor;

import android.hardware.Sensor;
import android.hardware.SensorEvent;
import com.tencent.mm.plugin.appbrand.utils.k2;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes8.dex */
public abstract class k extends l0 {

    /* renamed from: d, reason: collision with root package name */
    public boolean f78111d;

    /* renamed from: e, reason: collision with root package name */
    public float[] f78112e;

    /* renamed from: f, reason: collision with root package name */
    public float[] f78113f;

    /* renamed from: g, reason: collision with root package name */
    public final k2 f78114g;

    /* renamed from: h, reason: collision with root package name */
    public String f78115h;

    /* renamed from: i, reason: collision with root package name */
    public int f78116i;

    /* renamed from: m, reason: collision with root package name */
    public final i f78117m;

    public k(com.tencent.mm.plugin.appbrand.jsapi.l lVar) {
        super(lVar);
        this.f78112e = new float[3];
        this.f78113f = new float[3];
        this.f78115h = "unknow";
        this.f78116i = 0;
        i iVar = new i();
        this.f78117m = iVar;
        iVar.p(lVar);
        this.f78114g = new k2(f0.f78099e.I(), new j(this, lVar));
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.sensor.l0
    public void h(boolean z16) {
        this.f78111d = z16;
    }

    @Override // android.hardware.SensorEventListener
    public void onAccuracyChanged(Sensor sensor, int i16) {
    }

    @Override // android.hardware.SensorEventListener
    public void onSensorChanged(SensorEvent sensorEvent) {
        if (this.f78111d) {
            return;
        }
        float[] fArr = sensorEvent.values;
        if (fArr == null || fArr.length < 3) {
            m2.s("MicroMsg.JsApiEnableCompass", "compass sensor callback data invalidate.", null);
            return;
        }
        if (sensorEvent.sensor.getType() == 2) {
            this.f78113f = sensorEvent.values;
            int i16 = sensorEvent.accuracy;
            if (i16 == -1) {
                this.f78115h = "no-contact";
            } else if (i16 == 0) {
                this.f78115h = "unreliable";
            } else if (i16 == 1) {
                this.f78115h = "low";
            } else if (i16 == 2) {
                this.f78115h = oa.b.MEDIUM;
            } else if (i16 != 3) {
                this.f78115h = "unknow";
                this.f78116i = i16;
            } else {
                this.f78115h = "high";
            }
        } else if (sensorEvent.sensor.getType() != 1) {
            return;
        } else {
            this.f78112e = sensorEvent.values;
        }
        this.f78114g.a(new Object[0]);
    }
}
