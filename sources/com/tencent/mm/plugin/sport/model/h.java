package com.tencent.mm.plugin.sport.model;

import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;
import android.os.Bundle;
import com.tencent.mm.ipcinvoker.d0;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.z9;
import com.tencent.mm.storage.y2;
import com.tencent.thumbplayer.tmediacodec.codec.CodecError;
import nt0.kc;
import rg0.j1;
import yt4.e1;
import yt4.g0;
import yt4.h0;
import yt4.n0;

/* loaded from: classes14.dex */
public class h implements SensorEventListener {

    /* renamed from: f, reason: collision with root package name */
    public SensorManager f161898f;

    /* renamed from: h, reason: collision with root package name */
    public Sensor f161900h;

    /* renamed from: i, reason: collision with root package name */
    public boolean f161901i;

    /* renamed from: d, reason: collision with root package name */
    public long f161896d = 0;

    /* renamed from: e, reason: collision with root package name */
    public long f161897e = 0;

    /* renamed from: g, reason: collision with root package name */
    public a0 f161899g = null;

    public h() {
        boolean z16 = c0.a(a3.f181960a) && c0.e();
        this.f161901i = z16;
        m2.j("MicroMsg.Sport.MMSportStepDetector", "isSupportDeviceStep %b", Boolean.valueOf(z16));
        if (this.f161901i) {
            a();
        }
    }

    public final boolean a() {
        try {
            if (this.f161898f == null) {
                this.f161898f = (SensorManager) a3.f181960a.getSystemService("sensor");
            }
            if (this.f161899g == null) {
                this.f161899g = new a0(this);
            }
        } catch (Exception e16) {
            m2.e("MicroMsg.Sport.MMSportStepDetector", "Exception in registerDetector %s", e16.getMessage());
        }
        if (this.f161898f == null || !a3.f181960a.getPackageManager().hasSystemFeature("android.hardware.sensor.stepcounter") || !((e1) ((n0) bv4.n0.c(n0.class))).sa(h0.HEALTHY, g0.F)) {
            m2.j("MicroMsg.Sport.MMSportStepDetector", "no step sensor", null);
            return false;
        }
        Sensor defaultSensor = this.f161898f.getDefaultSensor(19);
        this.f161900h = defaultSensor;
        if (defaultSensor == null) {
            m2.j("MicroMsg.Sport.MMSportStepDetector", " TYPE_STEP_COUNTER sensor null", null);
            return false;
        }
        boolean zRegisterListener = this.f161898f.registerListener(this.f161899g, this.f161900h, t.c().optInt("stepCounterRateUs", CodecError.DEQUEUEOUTPUTBUFFER_ILLEGAL));
        if (zRegisterListener) {
            j1.u().d().x(y2.USERINFO_REGISTER_STEP_COUNTER_FAIL_INT, 0);
        } else {
            j1.u().d().x(y2.USERINFO_REGISTER_STEP_COUNTER_FAIL_INT, 1);
            b();
        }
        m2.j("MicroMsg.Sport.MMSportStepDetector", "registerDetector() ok.(result : %s)", Boolean.valueOf(zRegisterListener));
        return zRegisterListener;
    }

    public final void b() {
        try {
            if (this.f161898f == null) {
                this.f161898f = (SensorManager) a3.f181960a.getSystemService("sensor");
            }
            a0 a0Var = this.f161899g;
            if (a0Var != null) {
                this.f161898f.unregisterListener(a0Var);
                this.f161899g = null;
            }
            m2.j("MicroMsg.Sport.MMSportStepDetector", "unregisterDetector() success!", null);
        } catch (Exception e16) {
            m2.e("MicroMsg.Sport.MMSportStepDetector", "Exception in unregisterDetector %s", e16.getMessage());
        }
    }

    @Override // android.hardware.SensorEventListener
    public void onAccuracyChanged(Sensor sensor, int i16) {
    }

    @Override // android.hardware.SensorEventListener
    public void onSensorChanged(SensorEvent sensorEvent) {
        float[] fArr;
        int i16 = 0;
        if (sensorEvent != null && (fArr = sensorEvent.values) != null && fArr.length > 0) {
            long j16 = (long) fArr[0];
            long j17 = sensorEvent.timestamp;
            long jC = kc.c();
            if (Math.abs(j16 - this.f161896d) >= 20 || jC - this.f161897e >= 60000) {
                m2.j("MicroMsg.Sport.MMSportStepDetector", "Step change %d, sensorNanoTime %s", Long.valueOf(j16), Long.valueOf(j17));
                this.f161896d = j16;
                this.f161897e = jC;
                Bundle bundle = new Bundle();
                bundle.putLong("lastTickTime", this.f161897e);
                bundle.putLong("lastStep", this.f161896d);
                bundle.putLong("lastTime", j17);
                d0.d(z9.f182650b, bundle, l.class, new g(this));
                return;
            }
            return;
        }
        if (sensorEvent == null || sensorEvent.values == null) {
            Object[] objArr = new Object[2];
            objArr[0] = Boolean.valueOf(sensorEvent == null);
            objArr[1] = Boolean.valueOf(sensorEvent != null);
            m2.e("MicroMsg.Sport.MMSportStepDetector", "[Willen][Step] SensorEvent Exception. event==null:%s , event.values==null:%s", objArr);
            return;
        }
        m2.e("MicroMsg.Sport.MMSportStepDetector", "[Willen][Step] SensorEvent Exception accuracy: %d, timestamp: %s", Integer.valueOf(sensorEvent.accuracy), Long.valueOf(sensorEvent.timestamp));
        float[] fArr2 = sensorEvent.values;
        int length = fArr2.length;
        int i17 = 0;
        while (i16 < length) {
            m2.e("MicroMsg.Sport.MMSportStepDetector", "[Willen][Step] SensorEvent Exception event[%d]: %f", Integer.valueOf(i17), Float.valueOf(fArr2[i16]));
            i16++;
            i17++;
        }
    }
}
