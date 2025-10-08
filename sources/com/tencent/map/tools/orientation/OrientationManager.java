package com.tencent.map.tools.orientation;

import android.content.Context;
import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;
import android.view.OrientationEventListener;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes8.dex */
public class OrientationManager extends OrientationEventListener implements SensorEventListener {
    private static final float THRESHOLD = 1.0E-6f;
    private Context contextObj;
    private float mLastAngle;
    private List<OrientationListener> mListeners;
    private int mOrientation;

    public OrientationManager(Context context) {
        super(context, 3);
        this.mListeners = new ArrayList();
        this.contextObj = context;
    }

    public void addOrientationListener(OrientationListener orientationListener) {
        if (this.mListeners.contains(orientationListener)) {
            return;
        }
        this.mListeners.add(orientationListener);
        if (this.mListeners.size() == 1) {
            try {
                enable();
                SensorManager sensorManager = (SensorManager) this.contextObj.getSystemService("sensor");
                List<Sensor> sensorList = sensorManager.getSensorList(11);
                if (sensorList.isEmpty()) {
                    return;
                }
                sensorManager.registerListener(this, sensorList.get(0), 2);
            } catch (Exception unused) {
            }
        }
    }

    public void destroy() {
        this.mListeners.clear();
        try {
            disable();
            SensorManager sensorManager = (SensorManager) this.contextObj.getSystemService("sensor");
            if (!sensorManager.getSensorList(11).isEmpty()) {
                sensorManager.unregisterListener(this);
            }
        } catch (Exception unused) {
        }
        this.contextObj = null;
    }

    @Override // android.hardware.SensorEventListener
    public void onAccuracyChanged(Sensor sensor, int i16) {
    }

    @Override // android.view.OrientationEventListener
    public void onOrientationChanged(int i16) {
        if (i16 >= 0) {
            this.mOrientation = i16;
        }
    }

    @Override // android.hardware.SensorEventListener
    public void onSensorChanged(SensorEvent sensorEvent) {
        float f16;
        if (sensorEvent.sensor.getType() == 11) {
            float[] fArr = new float[16];
            SensorManager.getRotationMatrixFromVector(fArr, sensorEvent.values);
            SensorManager.getOrientation(fArr, new float[3]);
            boolean z16 = false;
            float degrees = (float) Math.toDegrees(r1[0]);
            float degrees2 = (float) Math.toDegrees(r1[1]);
            float degrees3 = (float) Math.toDegrees(r1[2]);
            if (Math.abs(degrees) <= THRESHOLD) {
                return;
            }
            if (Math.abs(this.mLastAngle - degrees) > 30.0f) {
                this.mLastAngle = degrees;
                return;
            }
            float f17 = (degrees + this.mLastAngle) / 2.0f;
            this.mLastAngle = f17;
            try {
                if (this.contextObj.getResources().getConfiguration().orientation == 2) {
                    z16 = true;
                }
            } catch (Exception unused) {
            }
            int i16 = this.mOrientation;
            if (z16) {
                if (i16 > 45 && i16 <= 135) {
                    f16 = 270.0f;
                } else if (i16 > 135 && i16 <= 225) {
                    f16 = 180.0f;
                } else if (i16 > 225 && i16 < 315) {
                    f16 = 90.0f;
                }
                f17 = (f17 + f16) % 360.0f;
            }
            try {
                ArrayList arrayList = new ArrayList();
                arrayList.addAll(this.mListeners);
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    OrientationListener orientationListener = (OrientationListener) it.next();
                    if (orientationListener != null) {
                        orientationListener.onOrientationChanged(f17, degrees2, degrees3);
                    }
                }
            } catch (ArrayIndexOutOfBoundsException | OutOfMemoryError unused2) {
            }
        }
    }

    public void removeOrientationListener(OrientationListener orientationListener) {
        if (this.mListeners.contains(orientationListener)) {
            this.mListeners.remove(orientationListener);
            if (this.mListeners.isEmpty()) {
                try {
                    disable();
                    SensorManager sensorManager = (SensorManager) this.contextObj.getSystemService("sensor");
                    if (sensorManager.getSensorList(11).isEmpty()) {
                        return;
                    }
                    sensorManager.unregisterListener(this);
                } catch (Exception unused) {
                }
            }
        }
    }
}
