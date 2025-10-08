package com.tencent.mm.plugin.lite.dynamic_module;

import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;
import android.os.Handler;
import android.os.HandlerThread;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import ic.b;
import ic.c;
import java.util.HashMap;
import org.json.JSONException;
import org.json.JSONObject;
import wd5.f;
import wd5.i;

/* loaded from: classes8.dex */
public class LiteAppModuleMotion extends c {
    private static final String LITE_APP_MODULE_MOTION_THREAD_NAME = "lite_app_module_motion_thread";
    private static final String TAG = "MicroMsg.LiteAppModuleMotion";
    private static final HashMap<String, HandlerThread> THREAD_MAP = new HashMap<>();
    private static final HashMap<Long, SensorEventListener> listenerStore = new HashMap<>();

    private static HandlerThread fetchSensorThread(String str) {
        HandlerThread handlerThreadA;
        String str2 = "MicroMsg.LiteAppModuleMotion." + str;
        HashMap<String, HandlerThread> map = THREAD_MAP;
        synchronized (map) {
            handlerThreadA = map.get(str2);
            if (handlerThreadA == null) {
                int i16 = i.f391268b;
                handlerThreadA = f.a(str2, 5);
                map.put(str2, handlerThreadA);
            }
        }
        if (handlerThreadA.getLooper() == null) {
            handlerThreadA.start();
        }
        return handlerThreadA;
    }

    private int getUpdateInterval(int i16) {
        if (i16 >= 0 && i16 <= 0) {
            return 0;
        }
        if (i16 <= 0 || i16 > 1) {
            return (i16 <= 1 || i16 > 2) ? 3 : 2;
        }
        return 1;
    }

    @b(uiThread = false)
    public void offDeviceOrientationChange() {
        SensorManager sensorManager = (SensorManager) a3.f181960a.getSystemService("sensor");
        if (sensorManager == null) {
            m2.e(TAG, "get sensor manager fail", null);
            return;
        }
        SensorEventListener sensorEventListener = listenerStore.get(Long.valueOf(getCallback().f269224a));
        if (sensorEventListener == null) {
            m2.j(TAG, "listener already stopped", null);
        } else {
            sensorManager.unregisterListener(sensorEventListener);
        }
    }

    @b(uiThread = true)
    public void onDeviceOrientationChange(JSONObject jSONObject) {
        SensorManager sensorManager = (SensorManager) a3.f181960a.getSystemService("sensor");
        if (sensorManager == null) {
            m2.e(TAG, "get sensor manager fail", null);
            return;
        }
        Sensor defaultSensor = sensorManager.getDefaultSensor(11);
        if (defaultSensor == null) {
            m2.e(TAG, "sensor not supported", null);
            return;
        }
        SensorEventListener sensorEventListener = new SensorEventListener() { // from class: com.tencent.mm.plugin.lite.dynamic_module.LiteAppModuleMotion.1
            @Override // android.hardware.SensorEventListener
            public void onAccuracyChanged(Sensor sensor, int i16) {
            }

            @Override // android.hardware.SensorEventListener
            public void onSensorChanged(SensorEvent sensorEvent) throws JSONException {
                if (sensorEvent.sensor.getType() == 11) {
                    float[] fArr = new float[16];
                    SensorManager.getRotationMatrixFromVector(fArr, sensorEvent.values);
                    float[] fArr2 = new float[3];
                    SensorManager.getOrientation(fArr, fArr2);
                    float f16 = -fArr2[1];
                    float f17 = -fArr2[0];
                    float f18 = fArr2[2];
                    m2.j(LiteAppModuleMotion.TAG, "Pitch: " + f16 + ", Yaw: " + f17 + ", Roll: " + f18, null);
                    JSONObject jSONObject2 = new JSONObject();
                    try {
                        jSONObject2.put("pitch", f16);
                        jSONObject2.put("yaw", f17);
                        jSONObject2.put("roll", f18);
                        LiteAppModuleMotion.this.getCallback().a(jSONObject2, true, false);
                    } catch (JSONException unused) {
                    }
                }
            }
        };
        sensorManager.registerListener(sensorEventListener, defaultSensor, getUpdateInterval(jSONObject.optInt("interval")), new Handler(fetchSensorThread(LITE_APP_MODULE_MOTION_THREAD_NAME).getLooper()));
        listenerStore.put(Long.valueOf(getCallback().f269224a), sensorEventListener);
    }
}
