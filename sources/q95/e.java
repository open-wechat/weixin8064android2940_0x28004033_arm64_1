package q95;

import android.os.PowerManager;
import com.tencent.mm.sdk.platformtools.SensorController;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.s7;
import com.tencent.mm.sdk.platformtools.u7;
import oh5.n;

/* loaded from: classes11.dex */
public final class e {

    /* renamed from: a, reason: collision with root package name */
    public PowerManager.WakeLock f334009a;

    /* renamed from: c, reason: collision with root package name */
    public boolean f334011c;

    /* renamed from: d, reason: collision with root package name */
    public boolean f334012d;

    /* renamed from: b, reason: collision with root package name */
    public long f334010b = -1;

    /* renamed from: e, reason: collision with root package name */
    public final oh5.g f334013e = oh5.h.a(c.f334007d);

    /* renamed from: f, reason: collision with root package name */
    public final oh5.g f334014f = oh5.h.a(d.f334008d);

    /* renamed from: g, reason: collision with root package name */
    public final s7 f334015g = new b(this);

    public final void a() {
        m2.j("MicroMsg.VoIPMPSensorController", "disable()", null);
        ((SensorController) ((n) this.f334013e).getValue()).a();
        ((u7) ((n) this.f334014f).getValue()).b();
        b();
    }

    public final synchronized void b() {
        PowerManager.WakeLock wakeLock = this.f334009a;
        if (wakeLock == null || !wakeLock.isHeld()) {
            m2.s("MicroMsg.VoIPMPSensorController", "repeatedly release screen off wakelock from object: %s, drop this call.", toString());
        } else {
            ie0.a.c(wakeLock, "com/tencent/mm/voipmp/v2/sensor/VoIPMPSensorController", "turnOn", "()V", "android/os/PowerManager$WakeLock_EXEC_", "release", "()V");
            wakeLock.release();
            ie0.a.f(wakeLock, "com/tencent/mm/voipmp/v2/sensor/VoIPMPSensorController", "turnOn", "()V", "android/os/PowerManager$WakeLock_EXEC_", "release", "()V");
            m2.j("MicroMsg.VoIPMPSensorController", "after release screen off wakelock from object: %s, isHeld: %s", toString(), Boolean.valueOf(wakeLock.isHeld()));
            this.f334009a = null;
        }
    }
}
