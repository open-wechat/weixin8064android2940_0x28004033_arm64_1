package rz1;

import android.content.Context;
import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;
import com.tencent.mm.sdk.platformtools.a3;
import java.util.LinkedList;
import wq4.pk3;
import wq4.qk3;

/* loaded from: classes8.dex */
public final class v implements SensorEventListener {

    /* renamed from: d, reason: collision with root package name */
    public SensorManager f351131d;

    /* renamed from: e, reason: collision with root package name */
    public final pk3 f351132e = new pk3();

    /* renamed from: f, reason: collision with root package name */
    public long f351133f;

    public final void a() {
        pk3 pk3Var = this.f351132e;
        if (pk3Var != null) {
            pk3Var.f407407d = false;
        }
        Context context = a3.f181960a;
        Object systemService = context != null ? context.getSystemService("sensor") : null;
        SensorManager sensorManager = systemService instanceof SensorManager ? (SensorManager) systemService : null;
        if (sensorManager == null) {
            sensorManager = null;
        }
        this.f351131d = sensorManager;
        if (sensorManager != null) {
            Sensor defaultSensor = sensorManager != null ? sensorManager.getDefaultSensor(4) : null;
            if (defaultSensor != null) {
                SensorManager sensorManager2 = this.f351131d;
                if (sensorManager2 != null) {
                    sensorManager2.registerListener(this, defaultSensor, 3);
                }
                if (pk3Var != null) {
                    pk3Var.f407407d = true;
                }
            }
        }
        this.f351133f = 0L;
    }

    @Override // android.hardware.SensorEventListener
    public void onAccuracyChanged(Sensor sensor, int i16) {
    }

    @Override // android.hardware.SensorEventListener
    public void onSensorChanged(SensorEvent sensorEvent) {
        LinkedList linkedList;
        LinkedList linkedList2;
        if (sensorEvent != null) {
            qk3 qk3Var = new qk3();
            float[] fArr = sensorEvent.values;
            qk3Var.f408354d = fArr[0];
            qk3Var.f408355e = fArr[1];
            qk3Var.f408356f = fArr[2];
            long j16 = sensorEvent.timestamp;
            qk3Var.f408357g = j16;
            long j17 = this.f351133f;
            if (j16 - j17 > 2000000000) {
                pk3 pk3Var = this.f351132e;
                if (0 == j17 && pk3Var != null && (linkedList2 = pk3Var.f407408e) != null) {
                    linkedList2.clear();
                }
                this.f351133f = sensorEvent.timestamp;
                if (pk3Var == null || (linkedList = pk3Var.f407408e) == null) {
                    return;
                }
                linkedList.add(qk3Var);
            }
        }
    }
}
