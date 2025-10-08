package ld4;

import android.os.PowerManager;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.s7;
import kotlin.jvm.internal.o;

/* loaded from: classes11.dex */
public final class a implements s7 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ b f297889d;

    public a(b bVar) {
        this.f297889d = bVar;
    }

    @Override // com.tencent.mm.sdk.platformtools.s7
    public final void l1(boolean z16) {
        m2.s("MicroMsg.ScreenSensorController", "Sensor callback: on=" + z16, null);
        if (z16) {
            this.f297889d.b();
            return;
        }
        b bVar = this.f297889d;
        synchronized (bVar) {
            Object systemService = a3.f181960a.getSystemService("power");
            o.e(systemService, "null cannot be cast to non-null type android.os.PowerManager");
            PowerManager powerManager = (PowerManager) systemService;
            PowerManager.WakeLock wakeLockNewWakeLock = bVar.f297890a;
            if (wakeLockNewWakeLock == null) {
                wakeLockNewWakeLock = powerManager.newWakeLock(32, "wechat:screen multi-talk");
                bVar.f297890a = wakeLockNewWakeLock;
            }
            PowerManager.WakeLock wakeLock = wakeLockNewWakeLock;
            if (wakeLock.isHeld()) {
                m2.s("MicroMsg.ScreenSensorController", "repeatedly acquire screen off wakelock from object: %s, drop this call.", bVar.toString());
            } else {
                ie0.a.c(wakeLock, "com/tencent/mm/plugin/voip/screen/ScreenSensorController", "turnOff", "()V", "android/os/PowerManager$WakeLock_EXEC_", "acquire", "()V");
                wakeLock.acquire();
                ie0.a.f(wakeLock, "com/tencent/mm/plugin/voip/screen/ScreenSensorController", "turnOff", "()V", "android/os/PowerManager$WakeLock_EXEC_", "acquire", "()V");
                m2.j("MicroMsg.ScreenSensorController", "after acquire screen off wakelock from object: %s, isHeld: %s", bVar.toString(), Boolean.valueOf(wakeLock.isHeld()));
            }
        }
    }
}
