package fg1;

import android.os.PowerManager;
import com.tencent.mm.sdk.platformtools.a3;

/* loaded from: classes12.dex */
public class a implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ c f228944d;

    public a(c cVar) {
        this.f228944d = cVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        c cVar = this.f228944d;
        try {
            if (cVar.f228955p == null) {
                cVar.f228955p = ((PowerManager) a3.f181960a.getSystemService("power")).newWakeLock(26, "BackupPc Lock");
            }
            if (cVar.f228955p.isHeld()) {
                return;
            }
            PowerManager.WakeLock wakeLock = cVar.f228955p;
            ie0.a.c(wakeLock, "com/tencent/mm/plugin/backup/backuppcmove/BackupPcModel$1", "run", "()V", "android/os/PowerManager$WakeLock_EXEC_", "acquire", "()V");
            wakeLock.acquire();
            ie0.a.f(wakeLock, "com/tencent/mm/plugin/backup/backuppcmove/BackupPcModel$1", "run", "()V", "android/os/PowerManager$WakeLock_EXEC_", "acquire", "()V");
        } catch (Throwable unused) {
        }
    }
}
