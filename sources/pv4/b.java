package pv4;

import android.net.wifi.WifiManager;
import android.os.PowerManager;

/* loaded from: classes9.dex */
public class b {

    /* renamed from: a, reason: collision with root package name */
    public PowerManager.WakeLock f331146a;

    /* renamed from: b, reason: collision with root package name */
    public WifiManager.WifiLock f331147b;

    public void a() {
        try {
            PowerManager.WakeLock wakeLock = this.f331146a;
            if (wakeLock != null && wakeLock.isHeld()) {
                PowerManager.WakeLock wakeLock2 = this.f331146a;
                ie0.a.c(wakeLock2, "com/tencent/mm/toolkit/downloader/DownloadPerformerImpl$Locker", "release", "()V", "android/os/PowerManager$WakeLock_EXEC_", "release", "()V");
                wakeLock2.release();
                ie0.a.f(wakeLock2, "com/tencent/mm/toolkit/downloader/DownloadPerformerImpl$Locker", "release", "()V", "android/os/PowerManager$WakeLock_EXEC_", "release", "()V");
            }
            WifiManager.WifiLock wifiLock = this.f331147b;
            if (wifiLock == null || !wifiLock.isHeld()) {
                return;
            }
            this.f331147b.release();
        } catch (Throwable unused) {
        }
    }
}
