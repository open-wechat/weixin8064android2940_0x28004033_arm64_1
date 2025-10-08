package bg1;

import android.os.PowerManager;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes11.dex */
public class b implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ d f15386d;

    public b(d dVar) {
        this.f15386d = dVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        d dVar = this.f15386d;
        try {
            if (dVar.f15396p == null) {
                dVar.f15396p = ((PowerManager) a3.f181960a.getSystemService("power")).newWakeLock(26, "BackupMove Lock");
            }
            if (dVar.f15396p.isHeld()) {
                return;
            }
            m2.j("MicroMsg.BackupMoveModel", "wakeLock.acquire()", null);
            PowerManager.WakeLock wakeLock = dVar.f15396p;
            ie0.a.c(wakeLock, "com/tencent/mm/plugin/backup/backupmove/BackupMoveModel$2", "run", "()V", "android/os/PowerManager$WakeLock_EXEC_", "acquire", "()V");
            wakeLock.acquire();
            ie0.a.f(wakeLock, "com/tencent/mm/plugin/backup/backupmove/BackupMoveModel$2", "run", "()V", "android/os/PowerManager$WakeLock_EXEC_", "acquire", "()V");
        } catch (Throwable unused) {
        }
    }
}
