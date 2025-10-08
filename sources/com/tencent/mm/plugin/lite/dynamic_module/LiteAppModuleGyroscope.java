package com.tencent.mm.plugin.lite.dynamic_module;

import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;
import android.os.Handler;
import android.os.HandlerThread;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import ic.c;
import ic.d;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;
import s03.b;
import wd5.f;
import wd5.i;

/* loaded from: classes8.dex */
public class LiteAppModuleGyroscope extends c {
    private static final String LITE_APP_MODULE_GYROSCOPE_SESSION_ID_PREFIX = "lite_app_module_gyroscope_session_id_";
    private static final String LITE_APP_MODULE_GYROSCOPE_THREAD_NAME = "lite_app_module_gyroscope_thread";
    private static final int SENSOR_DELAY_FASTEST = 10;
    private static final int SENSOR_DELAY_GAME = 20;
    private static final int SENSOR_DELAY_NORMAL = 200;
    private static final int SENSOR_DELAY_UI = 60;
    private static final String TAG = "MicroMsg.LiteAppModuleGyroscope";
    private static final Map<String, SensorEventListenerImpl> listenerStore = new HashMap();
    private static final HashMap<String, HandlerThread> THREAD_MAP = new HashMap<>();

    public static class SensorEventListenerImpl implements SensorEventListener {
        private static final int SENSOR_REFRESH_DATA_INTERVAL_SHORT = 5;
        private d mCallback;
        private final s03.c mLimiter = new s03.c(5, new b() { // from class: com.tencent.mm.plugin.lite.dynamic_module.LiteAppModuleGyroscope.SensorEventListenerImpl.1
            @Override // s03.b
            public boolean onAction(Object... objArr) {
                float[] fArr = (float[]) objArr[0];
                HashMap map = new HashMap();
                map.put("x", Float.valueOf(fArr[0]));
                map.put("y", Float.valueOf(fArr[1]));
                map.put("z", Float.valueOf(fArr[2]));
                JSONObject jSONObject = new JSONObject(map);
                if (SensorEventListenerImpl.this.mCallback != null) {
                    SensorEventListenerImpl.this.mCallback.a(jSONObject, true, false);
                }
                return true;
            }
        });

        public d getCallback() {
            return this.mCallback;
        }

        @Override // android.hardware.SensorEventListener
        public void onAccuracyChanged(Sensor sensor, int i16) {
        }

        @Override // android.hardware.SensorEventListener
        public void onSensorChanged(SensorEvent sensorEvent) {
            b bVar;
            if (sensorEvent.sensor.getType() != 4) {
                return;
            }
            float[] fArr = sensorEvent.values;
            if (fArr == null || fArr.length < 3) {
                m2.s(LiteAppModuleGyroscope.TAG, "gyroscope sensor callback data invalidate.", null);
                return;
            }
            m2.j(LiteAppModuleGyroscope.TAG, "onSensorChanged invoked, x:%f, y:%f, z:%f", Float.valueOf(fArr[0]), Float.valueOf(fArr[1]), Float.valueOf(fArr[2]));
            s03.c cVar = this.mLimiter;
            Object[] objArr = {fArr};
            cVar.getClass();
            if ((System.currentTimeMillis() - cVar.f351339a < 5) || (bVar = cVar.f351340b) == null || !bVar.onAction(objArr)) {
                return;
            }
            cVar.f351339a = System.currentTimeMillis();
        }

        public void setCallback(d dVar) {
            this.mCallback = dVar;
        }
    }

    private static HandlerThread fetchSensorThread(String str) {
        HandlerThread handlerThreadA;
        String str2 = "MicroMsg.LiteAppModuleGyroscope." + str;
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

    private int getSensorRefreshInterval(int i16) {
        if (i16 >= 0 && i16 <= 10) {
            return 0;
        }
        if (i16 <= 10 || i16 > 20) {
            return (i16 <= 20 || i16 > 60) ? 3 : 2;
        }
        return 1;
    }

    @ic.b(uiThread = false)
    public boolean offGyroscopeChange() {
        m2.j(TAG, "offGyroscopeChange start ...", null);
        SensorEventListenerImpl sensorEventListenerImpl = listenerStore.get(LITE_APP_MODULE_GYROSCOPE_SESSION_ID_PREFIX + getCallback().f269224a);
        if (sensorEventListenerImpl == null) {
            m2.e(TAG, "no listener registered before, fail", null);
            return false;
        }
        if (sensorEventListenerImpl.getCallback() == null) {
            m2.e(TAG, "no js callback registered before, fail", null);
            return false;
        }
        sensorEventListenerImpl.setCallback(null);
        m2.j(TAG, "offGyroscopeChange success ...", null);
        return true;
    }

    @ic.b(uiThread = true)
    public void onGyroscopeChange() {
        m2.j(TAG, "onGyroscopeChange start ...", null);
        if (((SensorManager) a3.f181960a.getSystemService("sensor")) == null) {
            m2.e(TAG, "get sensor manager fail", null);
            return;
        }
        SensorEventListenerImpl sensorEventListenerImpl = listenerStore.get(LITE_APP_MODULE_GYROSCOPE_SESSION_ID_PREFIX + getCallback().f269224a);
        if (sensorEventListenerImpl == null) {
            m2.e(TAG, "no listener registered before, fail", null);
        } else {
            sensorEventListenerImpl.setCallback(getCallback());
            m2.j(TAG, "onGyroscopeChange success ...", null);
        }
    }

    @ic.b(uiThread = false)
    public boolean startGyroscope(JSONObject jSONObject) throws JSONException {
        m2.j(TAG, "startGyroscope start ...", null);
        try {
            int i16 = jSONObject.getInt("interval");
            if (i16 < 0) {
                m2.e(TAG, "illegal update interval, fail", null);
                return false;
            }
            String str = LITE_APP_MODULE_GYROSCOPE_SESSION_ID_PREFIX + getCallback().f269224a;
            Map<String, SensorEventListenerImpl> map = listenerStore;
            if (map.get(str) != null) {
                m2.e(TAG, "listener already exists, fail", null);
                return false;
            }
            SensorManager sensorManager = (SensorManager) a3.f181960a.getSystemService("sensor");
            if (sensorManager == null) {
                m2.e(TAG, "get sensor manager fail", null);
                return false;
            }
            Sensor defaultSensor = sensorManager.getDefaultSensor(4);
            SensorEventListenerImpl sensorEventListenerImpl = new SensorEventListenerImpl();
            map.put(str, sensorEventListenerImpl);
            if (!sensorManager.registerListener(sensorEventListenerImpl, defaultSensor, getSensorRefreshInterval(i16), new Handler(fetchSensorThread(LITE_APP_MODULE_GYROSCOPE_THREAD_NAME).getLooper()))) {
                m2.e(TAG, "listener register fail", null);
                sensorManager.unregisterListener(sensorEventListenerImpl);
            }
            m2.j(TAG, "startGyroscope success ...", null);
            return true;
        } catch (Exception e16) {
            m2.e(TAG, "no interval args, error:" + e16, null);
            return false;
        }
    }

    @ic.b(uiThread = false)
    public boolean stopGyroscope() {
        m2.j(TAG, "stopGyroscope start ...", null);
        String str = LITE_APP_MODULE_GYROSCOPE_SESSION_ID_PREFIX + getCallback().f269224a;
        Map<String, SensorEventListenerImpl> map = listenerStore;
        SensorEventListenerImpl sensorEventListenerImpl = map.get(str);
        if (sensorEventListenerImpl == null) {
            m2.e(TAG, "no listener registered before, fail", null);
            return false;
        }
        SensorManager sensorManager = (SensorManager) a3.f181960a.getSystemService("sensor");
        if (sensorManager == null) {
            m2.e(TAG, "get sensor manager fail", null);
            return false;
        }
        sensorManager.unregisterListener(sensorEventListenerImpl);
        map.remove(str);
        m2.j(TAG, "stopGyroscope success ...", null);
        return true;
    }
}
