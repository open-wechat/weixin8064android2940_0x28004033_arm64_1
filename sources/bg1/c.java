package bg1;

import android.os.PowerManager;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes11.dex */
public class c implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ d f15388d;

    public c(d dVar) {
        this.f15388d = dVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        d dVar = this.f15388d;
        try {
            PowerManager.WakeLock wakeLock = dVar.f15396p;
            if (wakeLock == null || !wakeLock.isHeld()) {
                return;
            }
            m2.j("MicroMsg.BackupMoveModel", "wakeLock.release()", null);
            PowerManager.WakeLock wakeLock2 = dVar.f15396p;
            ie0.a.c(wakeLock2, "com/tencent/mm/plugin/backup/backupmove/BackupMoveModel$3", "run", "()V", "android/os/PowerManager$WakeLock_EXEC_", "release", "()V");
            wakeLock2.release();
            ie0.a.f(wakeLock2, "com/tencent/mm/plugin/backup/backupmove/BackupMoveModel$3", "run", "()V", "android/os/PowerManager$WakeLock_EXEC_", "release", "()V");
        } catch (Throwable unused) {
        }
    }
}
