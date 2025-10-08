package com.tencent.mm.plugin.sport.model;

import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;
import com.tencent.mm.autogen.events.PushKeepAliveEvent;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.thumbplayer.tmediacodec.codec.CodecError;
import java.util.Arrays;
import nt0.kc;
import rd5.t0;
import yt4.e1;
import yt4.g0;
import yt4.h0;
import yt4.n0;

/* loaded from: classes14.dex */
public class m implements SensorEventListener {

    /* renamed from: h */
    public static long f161907h;

    /* renamed from: i */
    public static long f161908i;

    /* renamed from: m */
    public static long f161909m;

    /* renamed from: n */
    public static long f161910n;

    /* renamed from: o */
    public static long f161911o;

    /* renamed from: p */
    public static long f161912p;

    /* renamed from: q */
    public static long f161913q;

    /* renamed from: r */
    public static long f161914r;

    /* renamed from: d */
    public SensorManager f161915d;

    /* renamed from: e */
    public a0 f161916e = null;

    /* renamed from: f */
    public Sensor f161917f;

    /* renamed from: g */
    public boolean f161918g;

    public m() {
        boolean z16;
        boolean z17 = false;
        this.f161918g = false;
        final com.tencent.mm.app.b0 b0Var = com.tencent.mm.app.b0.f50648d;
        IListener<PushKeepAliveEvent> iListener = new IListener<PushKeepAliveEvent>(b0Var) { // from class: com.tencent.mm.plugin.sport.model.PushSportStepDetector$1
            {
                this.__eventId = 995577628;
            }

            /* JADX WARN: Removed duplicated region for block: B:17:0x006c  */
            @Override // com.tencent.mm.sdk.event.IListener
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct code enable 'Show inconsistent code' option in preferences
            */
            public boolean callback(com.tencent.mm.sdk.event.IEvent r8) {
                /*
                    r7 = this;
                    com.tencent.mm.autogen.events.PushKeepAliveEvent r8 = (com.tencent.mm.autogen.events.PushKeepAliveEvent) r8
                    long r0 = nt0.kc.c()
                    long r2 = com.tencent.mm.plugin.sport.model.m.f161912p
                    long r0 = r0 - r2
                    r2 = 60000(0xea60, double:2.9644E-319)
                    long r0 = r0 / r2
                    java.lang.Long r8 = java.lang.Long.valueOf(r0)
                    java.lang.Object[] r8 = new java.lang.Object[]{r8}
                    java.lang.String r0 = "pushKeepAliveEvent %d"
                    java.lang.String r1 = "MicroMsg.Sport.PushSportStepDetector"
                    com.tencent.mm.sdk.platformtools.m2.j(r1, r0, r8)
                    com.tencent.mm.plugin.sport.model.m r8 = r7.f161879d
                    boolean r8 = r8.f161918g
                    r0 = 0
                    if (r8 == 0) goto Laa
                    android.content.Context r8 = com.tencent.mm.sdk.platformtools.a3.f181960a
                    java.lang.String r2 = "power"
                    java.lang.Object r8 = r8.getSystemService(r2)
                    android.os.PowerManager r8 = (android.os.PowerManager) r8
                    boolean r8 = r8.isScreenOn()
                    r2 = 0
                    if (r8 == 0) goto L3c
                    java.lang.String r8 = "Screen On"
                    com.tencent.mm.sdk.platformtools.m2.j(r1, r8, r2)
                    goto L69
                L3c:
                    java.util.Calendar r8 = java.util.Calendar.getInstance()
                    r1 = 11
                    int r1 = r8.get(r1)
                    r3 = 21
                    if (r1 != r3) goto L59
                    long r3 = r8.getTimeInMillis()
                    long r5 = com.tencent.mm.plugin.sport.model.m.f161912p
                    long r3 = r3 - r5
                    r5 = 900000(0xdbba0, double:4.44659E-318)
                    int r8 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
                    if (r8 <= 0) goto L69
                    goto L67
                L59:
                    long r3 = r8.getTimeInMillis()
                    long r5 = com.tencent.mm.plugin.sport.model.m.f161912p
                    long r3 = r3 - r5
                    r5 = 1800000(0x1b7740, double:8.89318E-318)
                    int r8 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
                    if (r8 <= 0) goto L69
                L67:
                    r8 = 1
                    goto L6a
                L69:
                    r8 = r0
                L6a:
                    if (r8 == 0) goto Laa
                    boolean r8 = com.tencent.mm.plugin.sport.model.SportForegroundService.f161880e
                    r8 = 26
                    boolean r8 = eo.h.c(r8)
                    if (r8 == 0) goto Laa
                    boolean r8 = qt4.d.c()
                    java.lang.String r1 = "MicroMsg.Sport.SportForegroundService"
                    if (r8 == 0) goto L85
                    java.lang.String r8 = "miui, not need to start sport foreground"
                    com.tencent.mm.sdk.platformtools.m2.j(r1, r8, r2)
                    goto Laa
                L85:
                    boolean r8 = com.tencent.mm.plugin.sport.model.SportForegroundService.f161880e
                    if (r8 != 0) goto Laa
                    boolean r8 = com.tencent.mm.sdk.platformtools.a3.p()
                    if (r8 != 0) goto Laa
                    java.lang.String r8 = "startSportForegroundService"
                    com.tencent.mm.sdk.platformtools.m2.j(r1, r8, r2)
                    android.content.Intent r2 = new android.content.Intent
                    android.content.Context r3 = com.tencent.mm.sdk.platformtools.a3.f181960a
                    java.lang.Class<com.tencent.mm.plugin.sport.model.SportForegroundService> r4 = com.tencent.mm.plugin.sport.model.SportForegroundService.class
                    r2.<init>(r3, r4)
                    android.content.Context r3 = com.tencent.mm.sdk.platformtools.a3.f181960a     // Catch: java.lang.Exception -> La4
                    r3.startForegroundService(r2)     // Catch: java.lang.Exception -> La4
                    goto Laa
                La4:
                    r2 = move-exception
                    java.lang.Object[] r3 = new java.lang.Object[r0]
                    com.tencent.mm.sdk.platformtools.m2.n(r1, r2, r8, r3)
                Laa:
                    return r0
                */
                throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.sport.model.PushSportStepDetector$1.callback(com.tencent.mm.sdk.event.IEvent):boolean");
            }
        };
        if (eo.h.c(28)) {
            m2.j("MicroMsg.Sport.PushSportStepDetector", "register push keep alive event", null);
            iListener.alive();
        }
        if (c0.a(a3.f181960a)) {
            if (t.c().optInt("checkWeSportInstall") != 1) {
                m2.j("MicroMsg.Sport.SportUtil", "checkPushInstallWeSport is false", null);
                z16 = false;
            } else {
                z16 = true;
            }
            if (z16) {
                z17 = true;
            }
        }
        this.f161918g = z17;
        m2.j("MicroMsg.Sport.PushSportStepDetector", "isSupportDeviceStep %b", Boolean.valueOf(z17));
        if (this.f161918g) {
            b();
        }
        f161914r = 0L;
        x xVarB = z.f161938a.b();
        long j16 = xVarB.f161930a;
        f161910n = j16;
        f161911o = xVarB.f161931b;
        f161912p = xVarB.f161932c;
        f161913q = xVarB.f161933d;
        f161907h = xVarB.f161934e;
        f161908i = xVarB.f161935f;
        f161909m = xVarB.f161936g;
        if (j16 != c0.g()) {
            m2.j("MicroMsg.Sport.PushSportStepDetector", "invalid begin time %s", c0.f(f161910n));
            f161910n = 0L;
            f161911o = 0L;
            f161912p = 0L;
            f161913q = 0L;
            f161907h = 0L;
            f161908i = 0L;
            f161909m = 0L;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x0024  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean a() {
        /*
            r5 = this;
            android.content.Context r0 = com.tencent.mm.sdk.platformtools.a3.f181960a
            boolean r0 = com.tencent.mm.plugin.sport.model.c0.a(r0)
            r1 = 0
            if (r0 == 0) goto L24
            org.json.JSONObject r0 = com.tencent.mm.plugin.sport.model.t.c()
            java.lang.String r2 = "checkWeSportInstall"
            int r0 = r0.optInt(r2)
            r2 = 1
            if (r0 == r2) goto L20
            java.lang.String r0 = "MicroMsg.Sport.SportUtil"
            java.lang.String r3 = "checkPushInstallWeSport is false"
            r4 = 0
            com.tencent.mm.sdk.platformtools.m2.j(r0, r3, r4)
            r0 = r1
            goto L21
        L20:
            r0 = r2
        L21:
            if (r0 == 0) goto L24
            goto L25
        L24:
            r2 = r1
        L25:
            r5.f161918g = r2
            if (r2 == 0) goto L31
            r5.d()
            boolean r0 = r5.b()
            return r0
        L31:
            r5.d()
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.sport.model.m.a():boolean");
    }

    public final boolean b() {
        try {
            if (this.f161915d == null) {
                this.f161915d = (SensorManager) a3.f181960a.getSystemService("sensor");
            }
            if (this.f161916e == null) {
                this.f161916e = new a0(this);
            }
        } catch (Exception e16) {
            m2.e("MicroMsg.Sport.PushSportStepDetector", "Exception in registerDetector %s", e16.getMessage());
        }
        if (this.f161915d == null || !a3.f181960a.getPackageManager().hasSystemFeature("android.hardware.sensor.stepcounter") || !((e1) ((n0) bv4.n0.c(n0.class))).sa(h0.HEALTHY, g0.F)) {
            m2.j("MicroMsg.Sport.PushSportStepDetector", "no step sensor", null);
            return false;
        }
        Sensor defaultSensor = this.f161915d.getDefaultSensor(19);
        this.f161917f = defaultSensor;
        if (defaultSensor == null) {
            m2.j("MicroMsg.Sport.PushSportStepDetector", " TYPE_STEP_COUNTER sensor null", null);
            return false;
        }
        boolean zRegisterListener = this.f161915d.registerListener(this.f161916e, this.f161917f, t.c().optInt("stepCounterRateUs", CodecError.DEQUEUEOUTPUTBUFFER_ILLEGAL));
        if (!zRegisterListener) {
            d();
        }
        m2.j("MicroMsg.Sport.PushSportStepDetector", "registerDetector() ok.(result : %s)", Boolean.valueOf(zRegisterListener));
        return zRegisterListener;
    }

    public final void c() {
        long j16 = f161910n;
        long j17 = f161911o;
        long j18 = f161912p;
        long j19 = f161913q;
        long j26 = f161907h;
        long j27 = f161908i;
        long j28 = f161909m;
        z zVar = z.f161938a;
        String str = String.format("%d,%d,%d,%d,%d,%d,%d", Arrays.copyOf(new Object[]{Long.valueOf(j16), Long.valueOf(j17), Long.valueOf(j18), Long.valueOf(j19), Long.valueOf(j26), Long.valueOf(j27), Long.valueOf(j28)}, 7));
        kotlin.jvm.internal.o.f(str, "format(...)");
        zVar.c().A("KEY_STEP_DETAIL_INFO", str);
        m2.j("MicroMsg.Sport.SportKvStorage", "saveSportDetailInfo detailInfo:".concat(str), null);
    }

    public final void d() {
        try {
            if (this.f161915d == null) {
                this.f161915d = (SensorManager) a3.f181960a.getSystemService("sensor");
            }
            a0 a0Var = this.f161916e;
            if (a0Var != null) {
                this.f161915d.unregisterListener(a0Var);
                this.f161916e = null;
            }
            m2.j("MicroMsg.Sport.PushSportStepDetector", "unregisterDetector() success!", null);
        } catch (Exception e16) {
            m2.e("MicroMsg.Sport.PushSportStepDetector", "Exception in unregisterDetector %s", e16.getMessage());
        }
    }

    @Override // android.hardware.SensorEventListener
    public void onAccuracyChanged(Sensor sensor, int i16) {
    }

    @Override // android.hardware.SensorEventListener
    public void onSensorChanged(SensorEvent sensorEvent) {
        int i16 = 0;
        float f16 = sensorEvent.values[0];
        if (a3.p()) {
            return;
        }
        float[] fArr = sensorEvent.values;
        if (fArr != null && fArr.length > 0) {
            ((t0) t0.f344539d).h(new n(kc.c(), (long) sensorEvent.values[0], sensorEvent.timestamp, "PUSH"), "PushUpdateStepTag");
            return;
        }
        if (fArr == null) {
            m2.e("MicroMsg.Sport.PushSportStepDetector", "[Willen][Step] SensorEvent Exception. event==null:%s , event.values==null:%s", false, true);
            return;
        }
        m2.e("MicroMsg.Sport.PushSportStepDetector", "[Willen][Step] SensorEvent Exception accuracy: %d, timestamp: %s", Integer.valueOf(sensorEvent.accuracy), Long.valueOf(sensorEvent.timestamp));
        float[] fArr2 = sensorEvent.values;
        int length = fArr2.length;
        int i17 = 0;
        while (i16 < length) {
            m2.e("MicroMsg.Sport.PushSportStepDetector", "[Willen][Step] SensorEvent Exception event[%d]: %f", Integer.valueOf(i17), Float.valueOf(fArr2[i16]));
            i16++;
            i17++;
        }
    }
}
