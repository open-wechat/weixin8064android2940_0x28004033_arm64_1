package gl0;

import android.content.Context;
import com.tencent.mm.sdk.platformtools.r4;
import com.tencent.mm.sdk.platformtools.z9;
import java.util.LinkedHashMap;
import java.util.Random;

/* loaded from: classes11.dex */
public final class e3 implements Runnable {

    /* renamed from: d */
    public static final e3 f254092d = new e3();

    @Override // java.lang.Runnable
    public final void run() {
        t0 t0Var = t0.f254212k;
        t0Var.getClass();
        if (com.tencent.mm.sdk.platformtools.a3.s()) {
            if (!nl.o.h(false, 1, null)) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.proc.AccMonitor", "checkAlive abort: report=" + nl.o.h(false, 1, null) + ", pull=false", null);
                return;
            }
            h1 h1Var = p1.f254161d;
            p1 p1VarA = h1Var.a();
            String PROCESS_MAIN = z9.f182649a;
            kotlin.jvm.internal.o.f(PROCESS_MAIN, "PROCESS_MAIN");
            boolean zJ = p1VarA.j(PROCESS_MAIN);
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.proc.AccMonitor", "checkAlive: " + zJ + ", count=" + t0Var.f254214b, null);
            t0Var.i().collectCheckAliveCount((long) t0Var.f254214b);
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put("ver", 1);
            linkedHashMap.put("report-alive", Boolean.valueOf(zJ));
            p1 p1VarA2 = h1Var.a();
            Context context = com.tencent.mm.sdk.platformtools.a3.f181960a;
            kotlin.jvm.internal.o.f(context, "getContext(...)");
            p1VarA2.getClass();
            linkedHashMap.put("batt-ign-opt", Boolean.valueOf(com.tencent.mm.booter.o.f(context)));
            linkedHashMap.put("report-aliveCount", Integer.valueOf(t0Var.f254214b));
            w1 w1Var = a3.f254075d;
            linkedHashMap.put("report-suicideMin", Integer.valueOf(w1Var.a().e()));
            linkedHashMap.put("report-suicideMode", Integer.valueOf(w1Var.a().n()));
            linkedHashMap.put("report-pullMainProc", Boolean.FALSE);
            w1Var.a().getClass();
            int iNextInt = r4.G().getInt("battery-accproclife-pull-up-mode", -1);
            if (iNextInt == -1) {
                iNextInt = new Random().nextInt(3) + 0;
                r4.G().putInt("battery-accproclife-pull-up-mode", iNextInt);
            }
            linkedHashMap.put("report-pullMainMode", Integer.valueOf(iNextInt));
            String[] strArr = new String[4];
            strArr[0] = zJ ? "1" : "0";
            strArr[1] = String.valueOf(t0Var.f254214b);
            strArr[2] = String.valueOf(w1Var.a().n());
            strArr[3] = String.valueOf(w1Var.a().e());
            zn.a.a(1, "accProcCheckAlive", null, linkedHashMap, strArr);
            if (zJ || t0Var.f254214b > 6) {
                t0Var.f254214b = 0;
                return;
            }
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.proc.AccMonitor", "post checkAlive", null);
            t0Var.f254214b++;
            t0Var.i().collectCheckAliveCount(t0Var.f254214b);
            q3.j(q3.f254185t, 600000L, null, 2, null);
        }
    }
}
