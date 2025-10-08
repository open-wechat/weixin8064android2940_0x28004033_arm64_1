package xv3;

import android.content.Context;
import android.hardware.Sensor;
import android.hardware.SensorManager;
import kotlin.jvm.internal.o;

/* loaded from: classes4.dex */
public final class g {

    /* renamed from: a, reason: collision with root package name */
    public final e f427900a;

    /* renamed from: b, reason: collision with root package name */
    public final SensorManager f427901b;

    /* renamed from: c, reason: collision with root package name */
    public final Sensor f427902c;

    /* renamed from: d, reason: collision with root package name */
    public f f427903d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f427904e;

    public g(Context context, e eVar) {
        o.g(context, "context");
        this.f427900a = eVar;
        Object systemService = context.getSystemService("sensor");
        SensorManager sensorManager = systemService instanceof SensorManager ? (SensorManager) systemService : null;
        this.f427901b = sensorManager;
        this.f427902c = sensorManager != null ? sensorManager.getDefaultSensor(1) : null;
    }
}
