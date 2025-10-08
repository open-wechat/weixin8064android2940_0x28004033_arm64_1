package com.tencent.mm.sdk.platformtools;

import android.content.Context;
import android.hardware.Sensor;
import android.hardware.SensorManager;
import java.util.List;

/* loaded from: classes11.dex */
public class u7 {

    /* renamed from: a, reason: collision with root package name */
    public final SensorManager f182540a;

    /* renamed from: b, reason: collision with root package name */
    public t7 f182541b;

    public u7(Context context) {
        this.f182540a = (SensorManager) context.getSystemService("sensor");
    }

    public boolean a(Runnable runnable) {
        List<Sensor> sensorList;
        SensorManager sensorManager = this.f182540a;
        if (sensorManager == null || (sensorList = sensorManager.getSensorList(1)) == null || sensorList.size() <= 0) {
            return false;
        }
        t7 t7Var = new t7(runnable);
        this.f182541b = t7Var;
        sensorManager.registerListener(t7Var, 2, 3);
        return true;
    }

    public void b() {
        t7 t7Var;
        SensorManager sensorManager = this.f182540a;
        if (sensorManager == null || (t7Var = this.f182541b) == null) {
            return;
        }
        sensorManager.unregisterListener(t7Var, 2);
    }
}
