package ld4;

import android.content.Context;
import android.os.PowerManager;
import com.tencent.mm.sdk.platformtools.SensorController;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.s7;
import kotlin.jvm.internal.o;

/* loaded from: classes11.dex */
public final class b {

    /* renamed from: a */
    public PowerManager.WakeLock f297890a;

    /* renamed from: b */
    public final SensorController f297891b;

    /* renamed from: c */
    public final s7 f297892c;

    public b(Context context) {
        o.g(context, "context");
        this.f297891b = new SensorController(context);
        this.f297892c = new a(this);
    }

    public final void a() {
        m2.j("MicroMsg.ScreenSensorController", "disable()", null);
        this.f297891b.a();
        b();
    }

    public final synchronized void b() {
        PowerManager.WakeLock wakeLock = this.f297890a;
        if (wakeLock == null || !wakeLock.isHeld()) {
            m2.s("MicroMsg.ScreenSensorController", "repeatedly release screen off wakelock from object: %s, drop this call.", toString());
        } else {
            ie0.a.c(wakeLock, "com/tencent/mm/plugin/voip/screen/ScreenSensorController", "turnOn", "()V", "android/os/PowerManager$WakeLock_EXEC_", "release", "()V");
            wakeLock.release();
            ie0.a.f(wakeLock, "com/tencent/mm/plugin/voip/screen/ScreenSensorController", "turnOn", "()V", "android/os/PowerManager$WakeLock_EXEC_", "release", "()V");
            m2.j("MicroMsg.ScreenSensorController", "after release screen off wakelock from object: %s, isHeld: %s", toString(), Boolean.valueOf(wakeLock.isHeld()));
            this.f297890a = null;
        }
    }
}
