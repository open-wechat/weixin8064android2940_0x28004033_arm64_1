package sg;

import com.tencent.matrix.battery.accumulate.AccPowerStats;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.HashMap;
import java.util.Iterator;

/* loaded from: classes11.dex */
public final class i0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ l0 f355742d;

    public i0(l0 l0Var) {
        this.f355742d = l0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        l0 l0Var = this.f355742d;
        synchronized (l0Var.f355752a) {
            m2.j("MicroMsg.PowerAccMonitor", "#dumping, size=" + ((HashMap) l0Var.f355752a).size(), null);
            Iterator it = ((HashMap) l0Var.f355752a).values().iterator();
            while (it.hasNext()) {
                ((AccPowerStats) it.next()).dump();
            }
        }
    }
}
