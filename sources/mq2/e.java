package mq2;

import android.content.Context;
import android.hardware.Sensor;
import android.hardware.SensorManager;
import com.tencent.mm.sdk.platformtools.a3;

/* loaded from: classes7.dex */
public class e {

    /* renamed from: a, reason: collision with root package name */
    public SensorManager f306244a;

    /* renamed from: b, reason: collision with root package name */
    public c f306245b;

    /* renamed from: c, reason: collision with root package name */
    public boolean f306246c = false;

    public e(b bVar) {
    }

    public void a(Context context) {
        if (this.f306246c) {
            return;
        }
        this.f306246c = true;
        SensorManager sensorManager = (SensorManager) a3.f181960a.getSystemService("sensor");
        this.f306244a = sensorManager;
        Sensor defaultSensor = sensorManager.getDefaultSensor(5);
        if (defaultSensor != null) {
            c cVar = new c(this, null);
            this.f306245b = cVar;
            this.f306244a.registerListener(cVar, defaultSensor, 3);
        }
    }
}
