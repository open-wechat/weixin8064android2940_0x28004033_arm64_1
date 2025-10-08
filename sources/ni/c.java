package ni;

import android.os.SystemClock;
import com.tencent.matrix.trace.core.AppMethodBeat;

/* loaded from: classes11.dex */
public class c implements Runnable {
    @Override // java.lang.Runnable
    public void run() {
        while (true) {
            try {
                if (AppMethodBeat.isPauseUpdateTime || AppMethodBeat.status <= -1) {
                    synchronized (AppMethodBeat.updateTimeLock) {
                        AppMethodBeat.updateTimeLock.wait();
                    }
                } else {
                    long unused = AppMethodBeat.sCurrentDiffTime = SystemClock.uptimeMillis() - AppMethodBeat.sDiffTime;
                    SystemClock.sleep(5L);
                }
            } catch (Exception e16) {
                vi.j.b("Matrix.AppMethodBeat", "" + e16.toString(), new Object[0]);
                return;
            }
        }
    }
}
