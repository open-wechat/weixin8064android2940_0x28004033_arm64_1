package ah;

import android.os.Process;
import android.view.View;
import android.widget.Toast;
import com.tencent.matrix.batterycanary.monitor.feature.JiffiesMonitorFeature$JiffiesSnapshot;
import dh.t0;
import java.util.Iterator;
import java.util.LinkedHashMap;
import xg.f0;
import xg.u;
import yg.o2;

/* loaded from: classes11.dex */
public class a implements t0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ o f3208a;

    public a(o oVar) {
        this.f3208a = oVar;
    }

    @Override // dh.t0
    public void accept(Object obj) {
        StringBuilder sb6;
        com.tencent.matrix.batterycanary.stats.k kVar;
        Iterator it;
        Object obj2;
        o2 o2Var = (o2) obj;
        o oVar = this.f3208a;
        if (o2Var == null) {
            View view = oVar.f3243e;
            if (view != null) {
                Toast.makeText(view.getContext(), "Skip dump: no data", 0).show();
                return;
            }
            return;
        }
        JiffiesMonitorFeature$JiffiesSnapshot jiffiesMonitorFeature$JiffiesSnapshot = (JiffiesMonitorFeature$JiffiesSnapshot) o2Var.f436476c;
        if (jiffiesMonitorFeature$JiffiesSnapshot.f33971d != Process.myPid()) {
            View view2 = oVar.f3243e;
            if (view2 != null) {
                Toast.makeText(view2.getContext(), "Skip dump: only support curr process now", 0).show();
                return;
            }
            return;
        }
        u uVar = new u();
        uVar.i();
        uVar.a("| TOP_THREAD_DUMP\n");
        if (o2Var.b()) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            long jLongValue = ((Long) jiffiesMonitorFeature$JiffiesSnapshot.f33974g.f436542a).longValue();
            long j16 = o2Var.f436477d / 10;
            float fK = zg.c.k(jLongValue, j16);
            linkedHashMap.put("load", Float.valueOf(fK));
            uVar.b("Proc");
            uVar.h("pid", String.valueOf(jiffiesMonitorFeature$JiffiesSnapshot.f33971d));
            uVar.h("cmm", String.valueOf(jiffiesMonitorFeature$JiffiesSnapshot.f33973f));
            uVar.h("load", zg.c.m(fK, 1) + "%");
            uVar.c("Thread(" + jiffiesMonitorFeature$JiffiesSnapshot.f33975h.f436550a.size() + ")");
            uVar.g("  TID\tLOAD \tSTATUS \tTHREAD_NAME \tJIFFY");
            Iterator it5 = jiffiesMonitorFeature$JiffiesSnapshot.f33975h.f436550a.iterator();
            while (true) {
                boolean zHasNext = it5.hasNext();
                sb6 = uVar.f423316a;
                if (!zHasNext) {
                    break;
                }
                JiffiesMonitorFeature$JiffiesSnapshot.ThreadJiffiesEntry threadJiffiesEntry = (JiffiesMonitorFeature$JiffiesSnapshot.ThreadJiffiesEntry) it5.next();
                Iterator it6 = it5;
                long jLongValue2 = ((Long) threadJiffiesEntry.f436542a).longValue();
                sb6.append((Object) "|   -> ");
                sb6.append((Object) zg.c.l(String.valueOf(threadJiffiesEntry.f33978b), 5));
                sb6.append((Object) "\t");
                StringBuilder sb7 = new StringBuilder();
                LinkedHashMap linkedHashMap2 = linkedHashMap;
                sb7.append(zg.c.m(zg.c.k(jLongValue2, j16), 1));
                sb7.append("%");
                sb6.append((Object) zg.c.l(sb7.toString(), 4));
                sb6.append((Object) "\t");
                sb6.append((Object) (threadJiffiesEntry.f33980d ? "+" : "~"));
                sb6.append((Object) "/");
                sb6.append((Object) threadJiffiesEntry.f33981e);
                sb6.append((Object) "\t");
                sb6.append((Object) zg.c.l(threadJiffiesEntry.f33979c, 16));
                sb6.append((Object) "\t");
                sb6.append(Long.valueOf(jLongValue2));
                sb6.append((Object) "\t");
                uVar.a("\n");
                it5 = it6;
                linkedHashMap = linkedHashMap2;
            }
            LinkedHashMap linkedHashMap3 = linkedHashMap;
            uVar.b("Stacks");
            Iterator it7 = jiffiesMonitorFeature$JiffiesSnapshot.f33975h.f436550a.iterator();
            while (it7.hasNext()) {
                JiffiesMonitorFeature$JiffiesSnapshot.ThreadJiffiesEntry threadJiffiesEntry2 = (JiffiesMonitorFeature$JiffiesSnapshot.ThreadJiffiesEntry) it7.next();
                if (zg.c.k(((Long) threadJiffiesEntry2.f436542a).longValue(), j16) <= 0.0f) {
                    break;
                }
                uVar.c(threadJiffiesEntry2.f33979c + "(" + threadJiffiesEntry2.f33978b + ")");
                String strA = oVar.f3247i.a(threadJiffiesEntry2.f33978b);
                LinkedHashMap linkedHashMap4 = linkedHashMap3;
                linkedHashMap4.put("stack_" + threadJiffiesEntry2.f33979c + "(" + threadJiffiesEntry2.f33978b + ")", strA);
                String[] strArrSplit = strA.split("\n");
                int length = strArrSplit.length;
                int i16 = 0;
                int i17 = 0;
                while (i16 < length) {
                    String str = strArrSplit[i16];
                    if (i17 == 0) {
                        it = it7;
                        obj2 = "|   -> ";
                    } else {
                        it = it7;
                        obj2 = "|      ";
                    }
                    sb6.append(obj2);
                    sb6.append((Object) str);
                    uVar.a("\n");
                    i17++;
                    i16++;
                    it7 = it;
                }
                linkedHashMap3 = linkedHashMap4;
            }
            LinkedHashMap linkedHashMap5 = linkedHashMap3;
            f0 f0Var = oVar.f3244f;
            if (f0Var != null && (kVar = (com.tencent.matrix.batterycanary.stats.k) f0Var.i(com.tencent.matrix.batterycanary.stats.k.class)) != null) {
                kVar.k("MATRIX_TOP_DUMP", jiffiesMonitorFeature$JiffiesSnapshot.f33971d, linkedHashMap5);
            }
        } else {
            uVar.b("Invalid data, ignore");
        }
        uVar.f();
        uVar.d();
        View view3 = oVar.f3243e;
        if (view3 != null) {
            Toast.makeText(view3.getContext(), "Dump finish, search TAG 'TOP_THREAD_DUMP' for detail", 1).show();
        }
    }
}
