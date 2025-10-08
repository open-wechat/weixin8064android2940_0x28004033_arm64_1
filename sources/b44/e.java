package b44;

import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.TimerTask;

/* loaded from: classes9.dex */
public class e extends TimerTask {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ f f11953d;

    public e(f fVar) {
        this.f11953d = fVar;
    }

    @Override // java.util.TimerTask, java.lang.Runnable
    public void run() {
        synchronized (this.f11953d.f11959g) {
            f fVar = this.f11953d;
            if (fVar.f11957e) {
                Iterator it = fVar.f11956d.values().iterator();
                while (it.hasNext()) {
                    a aVar = (a) ((b) it.next());
                    aVar.getClass();
                    double d16 = d.INSTANCE.f11950g;
                    if (d16 > 60.0d) {
                        d16 = 60.0d;
                    }
                    if (d16 < 0.0d) {
                        d16 = 0.0d;
                    }
                    ((ArrayList) aVar.f11940a).add(Double.valueOf(d16));
                }
            } else {
                m2.s("MicroMsg.PerformanceMonitor", "hy: already stopped", null);
                cancel();
            }
        }
    }
}
