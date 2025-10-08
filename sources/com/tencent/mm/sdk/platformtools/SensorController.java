package com.tencent.mm.sdk.platformtools;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.hardware.Sensor;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;

/* loaded from: classes11.dex */
public class SensorController extends BroadcastReceiver implements SensorEventListener {

    /* renamed from: o, reason: collision with root package name */
    public static double f181935o = -1.0d;

    /* renamed from: p, reason: collision with root package name */
    public static final /* synthetic */ int f181936p = 0;

    /* renamed from: d, reason: collision with root package name */
    public final SensorManager f181937d;

    /* renamed from: e, reason: collision with root package name */
    public s7 f181938e;

    /* renamed from: f, reason: collision with root package name */
    public final Sensor f181939f;

    /* renamed from: i, reason: collision with root package name */
    public final Context f181942i;

    /* renamed from: m, reason: collision with root package name */
    public final float f181943m;

    /* renamed from: g, reason: collision with root package name */
    public boolean f181940g = false;

    /* renamed from: h, reason: collision with root package name */
    public boolean f181941h = false;

    /* renamed from: n, reason: collision with root package name */
    public float f181944n = -1.0f;

    public SensorController(Context context) {
        this.f181943m = -1.0f;
        if (context == null) {
            return;
        }
        this.f181942i = context;
        SensorManager sensorManager = (SensorManager) context.getSystemService("sensor");
        this.f181937d = sensorManager;
        Sensor defaultSensor = sensorManager.getDefaultSensor(8);
        this.f181939f = defaultSensor;
        if (defaultSensor != null) {
            this.f181943m = Math.min(10.0f, defaultSensor.getMaximumRange());
        }
        float f16 = this.f181943m;
        if (f16 < 0.0f) {
            m2.e("MicroMsg.SensorController", "error, getMaximumRange return %s, set to 1", Float.valueOf(f16));
            this.f181943m = 1.0f;
        }
    }

    public synchronized void a() {
        m2.j("MicroMsg.SensorController", "sensor callback removed", null);
        try {
            this.f181942i.unregisterReceiver(this);
        } catch (Exception unused) {
        }
        this.f181937d.unregisterListener(this, this.f181939f);
        this.f181937d.unregisterListener(this);
        this.f181941h = false;
        this.f181938e = null;
        this.f181944n = -1.0f;
    }

    public synchronized void b(s7 s7Var) {
        m2.j("MicroMsg.SensorController", "sensor callback set, isRegistered:" + this.f181941h + ", proximitySensor: " + this.f181939f + ", maxValue: " + this.f181943m, null);
        if (!this.f181941h) {
            this.f181944n = -1.0f;
            IntentFilter intentFilter = new IntentFilter();
            intentFilter.addAction("android.intent.action.HEADSET_PLUG");
            this.f181942i.registerReceiver(this, intentFilter);
            this.f181937d.registerListener(this, this.f181939f, 2);
            this.f181941h = true;
        }
        this.f181938e = s7Var;
    }

    @Override // android.hardware.SensorEventListener
    public void onAccuracyChanged(Sensor sensor, int i16) {
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        String action;
        if (intent == null || (action = intent.getAction()) == null || !action.equals("android.intent.action.HEADSET_PLUG")) {
            return;
        }
        int intExtra = intent.getIntExtra("state", 0);
        if (intExtra == 1) {
            this.f181940g = true;
        }
        if (intExtra == 0) {
            this.f181940g = false;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x006d A[Catch: all -> 0x00cd, TryCatch #0 {, blocks: (B:4:0x0003, B:6:0x0007, B:9:0x000d, B:13:0x0013, B:18:0x0066, B:21:0x0073, B:24:0x009d, B:28:0x00a3, B:35:0x00b0, B:37:0x00c9, B:36:0x00bd, B:20:0x006d), top: B:45:0x0003 }] */
    @Override // android.hardware.SensorEventListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public synchronized void onSensorChanged(android.hardware.SensorEvent r13) {
        /*
            Method dump skipped, instructions count: 210
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.sdk.platformtools.SensorController.onSensorChanged(android.hardware.SensorEvent):void");
    }
}
