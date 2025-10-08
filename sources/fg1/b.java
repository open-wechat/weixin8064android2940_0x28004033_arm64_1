package fg1;

import android.os.PowerManager;

/* loaded from: classes12.dex */
public class b implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ c f228947d;

    public b(c cVar) {
        this.f228947d = cVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        c cVar = this.f228947d;
        try {
            PowerManager.WakeLock wakeLock = cVar.f228955p;
            if (wakeLock == null || !wakeLock.isHeld()) {
                return;
            }
            PowerManager.WakeLock wakeLock2 = cVar.f228955p;
            ie0.a.c(wakeLock2, "com/tencent/mm/plugin/backup/backuppcmove/BackupPcModel$2", "run", "()V", "android/os/PowerManager$WakeLock_EXEC_", "release", "()V");
            wakeLock2.release();
            ie0.a.f(wakeLock2, "com/tencent/mm/plugin/backup/backuppcmove/BackupPcModel$2", "run", "()V", "android/os/PowerManager$WakeLock_EXEC_", "release", "()V");
        } catch (Throwable unused) {
        }
    }
}
