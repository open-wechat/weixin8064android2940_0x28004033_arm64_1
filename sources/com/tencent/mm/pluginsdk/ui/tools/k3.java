package com.tencent.mm.pluginsdk.ui.tools;

import android.content.Context;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;
import com.tencent.tinker.loader.shareutil.ShareConstants;

/* loaded from: classes13.dex */
public class k3 implements l8 {

    /* renamed from: f, reason: collision with root package name */
    public static k3 f181294f;

    /* renamed from: a, reason: collision with root package name */
    public final float[] f181295a = new float[3];

    /* renamed from: b, reason: collision with root package name */
    public int f181296b = ShareConstants.ERROR_LOAD_GET_INTENT_FAIL;

    /* renamed from: c, reason: collision with root package name */
    public int f181297c = ShareConstants.ERROR_LOAD_GET_INTENT_FAIL;

    /* renamed from: d, reason: collision with root package name */
    public SensorManager f181298d;

    /* renamed from: e, reason: collision with root package name */
    public SensorEventListener f181299e;

    @Override // com.tencent.mm.pluginsdk.ui.tools.l8
    public void a(Context context) {
        d(context);
    }

    @Override // com.tencent.mm.pluginsdk.ui.tools.l8
    public void b(Context context) {
        SensorEventListener sensorEventListener;
        SensorManager sensorManager = this.f181298d;
        if (sensorManager == null || (sensorEventListener = this.f181299e) == null) {
            return;
        }
        sensorManager.unregisterListener(sensorEventListener);
        this.f181298d = null;
        this.f181299e = null;
    }

    @Override // com.tencent.mm.pluginsdk.ui.tools.l8
    public void c(Context context) {
        SensorEventListener sensorEventListener;
        f181294f = null;
        SensorManager sensorManager = this.f181298d;
        if (sensorManager == null || (sensorEventListener = this.f181299e) == null) {
            return;
        }
        sensorManager.unregisterListener(sensorEventListener);
        this.f181298d = null;
        this.f181299e = null;
    }

    public void d(Context context) {
        if (context == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.HeadingPitchSensorMgr", "initSensor() context == null", null);
            return;
        }
        if (this.f181298d == null) {
            this.f181298d = (SensorManager) com.tencent.mm.sdk.platformtools.a3.f181960a.getSystemService("sensor");
        }
        if (this.f181299e == null) {
            this.f181299e = new j3(this);
        }
        SensorManager sensorManager = this.f181298d;
        sensorManager.registerListener(this.f181299e, sensorManager.getDefaultSensor(3), 3);
    }

    @Override // com.tencent.mm.pluginsdk.ui.tools.l8
    public String getName() {
        return "HeadingPitchSensorMgr";
    }
}
