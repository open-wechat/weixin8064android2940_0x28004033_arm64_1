package q95;

import android.os.PowerManager;
import android.os.SystemClock;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.s7;
import com.tencent.mm.sdk.platformtools.x8;
import kotlin.jvm.internal.o;

/* loaded from: classes11.dex */
public final class b implements s7 {

    /* renamed from: d */
    public final /* synthetic */ e f334006d;

    public b(e eVar) {
        this.f334006d = eVar;
    }

    @Override // com.tencent.mm.sdk.platformtools.s7
    public final void l1(boolean z16) {
        m2.s("MicroMsg.VoIPMPSensorController", "Sensor callback: on=" + z16, null);
        e eVar = this.f334006d;
        if (eVar.f334011c) {
            boolean z17 = !z16;
            eVar.f334011c = z17;
            m2.j("MicroMsg.VoIPMPSensorController", "onSensorEvent has skip and val is %s", Boolean.valueOf(z17));
            return;
        }
        if (!z16) {
            long j16 = eVar.f334010b;
            if (j16 != -1) {
                boolean z18 = x8.f182599a;
                if (SystemClock.elapsedRealtime() - j16 > 400) {
                    this.f334006d.f334011c = true;
                    m2.j("MicroMsg.VoIPMPSensorController", "onSensorEvent has skip case shake near to small", null);
                    return;
                }
            }
        }
        e eVar2 = this.f334006d;
        eVar2.f334011c = false;
        if (z16) {
            eVar2.b();
            return;
        }
        synchronized (eVar2) {
            Object systemService = a3.f181960a.getSystemService("power");
            o.e(systemService, "null cannot be cast to non-null type android.os.PowerManager");
            PowerManager powerManager = (PowerManager) systemService;
            PowerManager.WakeLock wakeLockNewWakeLock = eVar2.f334009a;
            if (wakeLockNewWakeLock == null) {
                wakeLockNewWakeLock = powerManager.newWakeLock(32, "wechat:screen multi-talk");
                eVar2.f334009a = wakeLockNewWakeLock;
            }
            if (wakeLockNewWakeLock.isHeld()) {
                m2.s("MicroMsg.VoIPMPSensorController", "repeatedly acquire screen off wakelock from object: %s, drop this call.", eVar2.toString());
            } else {
                ie0.a.c(wakeLockNewWakeLock, "com/tencent/mm/voipmp/v2/sensor/VoIPMPSensorController", "turnOff", "()V", "android/os/PowerManager$WakeLock_EXEC_", "acquire", "()V");
                wakeLockNewWakeLock.acquire();
                ie0.a.f(wakeLockNewWakeLock, "com/tencent/mm/voipmp/v2/sensor/VoIPMPSensorController", "turnOff", "()V", "android/os/PowerManager$WakeLock_EXEC_", "acquire", "()V");
                m2.j("MicroMsg.VoIPMPSensorController", "after acquire screen off wakelock from object: %s, isHeld: %s", eVar2.toString(), Boolean.valueOf(wakeLockNewWakeLock.isHeld()));
            }
        }
    }
}
