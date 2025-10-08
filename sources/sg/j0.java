package sg;

import com.tencent.matrix.battery.accumulate.AccPowerStats;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.r4;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes11.dex */
public final class j0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ l0 f355743d;

    public j0(l0 l0Var) {
        this.f355743d = l0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        l0 l0Var = this.f355743d;
        synchronized (l0Var.f355752a) {
            StringBuilder sb6 = new StringBuilder("#saving, size=");
            sb6.append(((HashMap) l0Var.f355752a).size());
            sb6.append(l0Var.f355754c <= 0 ? "" : ", delayActual=" + (System.currentTimeMillis() - l0Var.f355754c));
            m2.j("MicroMsg.PowerAccMonitor", sb6.toString(), null);
            for (Map.Entry entry : ((HashMap) l0Var.f355752a).entrySet()) {
                tg.k.f364306a.b((String) entry.getKey(), (AccPowerStats) entry.getValue(), "acc-power-stats.bin");
            }
        }
        boolean z16 = nl.w.f312609a;
        m2.j("MicroMsg.NotifyPowerInspector", "#save", null);
        r4 r4VarH = r4.H("notify-inspect.bin");
        StringBuilder sb7 = new StringBuilder();
        nl.y yVar = nl.w.f312612d;
        sb7.append(yVar.f312635a);
        sb7.append("-count");
        r4VarH.putLong(sb7.toString(), yVar.f312637c);
        r4VarH.putLong(yVar.f312635a + "-during", yVar.f312640f);
        StringBuilder sb8 = new StringBuilder();
        nl.y yVar2 = nl.w.f312614f;
        sb8.append(yVar2.f312635a);
        sb8.append("-count");
        r4VarH.putLong(sb8.toString(), yVar2.f312637c);
        r4VarH.putLong(yVar2.f312635a + "-during", yVar2.f312640f);
        StringBuilder sb9 = new StringBuilder();
        nl.y yVar3 = nl.w.f312618j;
        sb9.append(yVar3.f312635a);
        sb9.append("-count");
        r4VarH.putLong(sb9.toString(), yVar3.f312637c);
        r4VarH.putLong(yVar3.f312635a + "-during", yVar3.f312640f);
        r4VarH.putLong("light-push-during", nl.w.f312611c);
    }
}
