package dz0;

import android.content.Context;
import com.tencent.mm.plugin.finder.storage.a20;
import com.tencent.mm.plugin.finder.storage.md0;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentLinkedQueue;
import nt0.kc;

@cv4.b
/* loaded from: classes7.dex */
public final class o1 extends bv4.w {

    /* renamed from: d */
    public final oh5.g f217303d = oh5.h.a(n1.f217284d);

    @Override // bv4.w
    public void onAccountInitialized(Context context) {
        t32.z0 z0Var;
        String str;
        kotlin.jvm.internal.o.g(context, "context");
        super.onAccountInitialized(context);
        t32.r1 r1Var = (t32.r1) ((oh5.n) this.f217303d).getValue();
        r1Var.getClass();
        try {
            if (rg0.j1.a()) {
                long jC = kc.c() - 259200000;
                t32.u1 u1Var = t32.u1.f360527a;
                u1Var.b(1, jC);
                List listC = u1Var.c(1);
                ConcurrentLinkedQueue concurrentLinkedQueue = r1Var.f360506e;
                concurrentLinkedQueue.clear();
                Iterator it = listC.iterator();
                while (it.hasNext()) {
                    t32.z0 z0VarT = r1Var.t((md0) it.next());
                    Map map = z0VarT.f360546b;
                    String str2 = (String) map.get(".sysmsg.content.task_id");
                    if (str2 == null) {
                        str2 = "";
                    }
                    int iD1 = com.tencent.mm.sdk.platformtools.x8.D1((String) map.get(".sysmsg.content.last_deliver_time"), 0);
                    long jC2 = kc.c();
                    if (iD1 != 0) {
                        z0Var = z0VarT;
                        if (jC2 / 1000 > iD1) {
                            com.tencent.mm.sdk.platformtools.m2.j("Finder.GlobalPushNewXmlConsumer", "drop item taskId = " + str2 + " lastDeliverTime = " + iD1 + " now = " + jC2, null);
                            u1Var.d(str2);
                        } else {
                            str = "Finder.GlobalPushNewXmlConsumer";
                        }
                    } else {
                        z0Var = z0VarT;
                        str = "Finder.GlobalPushNewXmlConsumer";
                    }
                    com.tencent.mm.sdk.platformtools.m2.j(str, "add item taskId = " + str2 + " lastDeliverTime = " + iD1 + " now = " + jC2, null);
                    concurrentLinkedQueue.add(z0Var);
                }
                com.tencent.mm.sdk.platformtools.m2.j("Finder.GlobalPushNewXmlConsumer", "loadPendingList from disk, size = " + concurrentLinkedQueue.size(), null);
                u1Var.a(1);
                r1Var.f360511j = true;
                a20 a20Var = a20.f118939a;
                r1Var.c(((Number) ((o32.g) ((oh5.n) a20.f119199r5).getValue()).p()).intValue(), t32.c1.f360407h);
            }
        } catch (Throwable th6) {
            StringWriter stringWriter = new StringWriter();
            th6.printStackTrace(new PrintWriter(stringWriter));
            ah0.z.a(np2.b.f313277b, "finderGlobalPushError", false, null, null, false, false, new t32.o1(stringWriter), 60, null);
        }
    }
}
