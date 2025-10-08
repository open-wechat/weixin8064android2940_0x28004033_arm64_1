package ni;

import com.tencent.matrix.trace.core.AppMethodBeat;

/* loaded from: classes11.dex */
public class d implements Runnable {
    @Override // java.lang.Runnable
    public void run() {
        synchronized (AppMethodBeat.statusLock) {
            vi.j.c("Matrix.AppMethodBeat", "[startExpired] timestamp:%s status:%s", Long.valueOf(System.currentTimeMillis()), Integer.valueOf(AppMethodBeat.status));
            if (AppMethodBeat.status == Integer.MAX_VALUE || AppMethodBeat.status == 1) {
                int unused = AppMethodBeat.status = -2;
            }
        }
    }
}
