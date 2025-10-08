package wi2;

import bv4.n0;
import com.tencent.mm.sdk.platformtools.m2;
import dz0.w6;
import java.util.concurrent.CopyOnWriteArrayList;
import oe2.p4;
import wq4.dw0;
import wq4.v72;
import wq4.wb0;
import xm2.i4;

/* loaded from: classes14.dex */
public abstract class q {
    public static final void a(dm.g gVar, dj2.m task) {
        String string;
        v72 v72Var;
        String string2;
        v72 v72Var2;
        kotlin.jvm.internal.o.g(gVar, "<this>");
        kotlin.jvm.internal.o.g(task, "task");
        dw0 dw0Var = new dw0();
        dw0Var.set(0, Long.valueOf(task.W1));
        dw0Var.set(1, 0);
        dw0Var.set(9, Integer.valueOf(gVar.field_averageSpeed));
        dw0Var.set(13, Integer.valueOf(gVar.field_firstRequestCost));
        dw0Var.set(5, Integer.valueOf((int) gVar.field_fileLength));
        dw0Var.set(3, Integer.valueOf((int) gVar.field_recvedBytes));
        dw0Var.set(4, Integer.valueOf((int) gVar.field_recvedBytes));
        p4 p4Var = task.V1;
        dw0Var.set(6, Integer.valueOf(p4Var.f319079e.getInteger(3)));
        dw0Var.set(16, Integer.valueOf(gVar.field_averageConnectCost));
        dw0Var.set(18, gVar.f214926d);
        dw0Var.set(19, Integer.valueOf(gVar.f214927e));
        dw0Var.set(17, Integer.valueOf(gVar.f214928f));
        dw0Var.set(15, Long.valueOf(((w6) n0.c(w6.class)).Qd().f445039l));
        dw0Var.set(21, Long.valueOf(p4Var.f319079e.getLong(24) > 60000 ? task.W1 : 0L));
        wb0 wb0Var = new wb0();
        wb0Var.set(0, Long.valueOf(gVar.field_recvedBytes));
        wb0Var.set(2, Long.valueOf(gVar.field_startTime));
        wb0Var.set(3, Long.valueOf(gVar.field_endTime));
        wb0Var.set(7, gVar.f214926d);
        wb0Var.set(5, gVar.field_clientIP);
        wb0Var.set(4, Integer.valueOf(gVar.f214928f));
        wb0Var.set(1, Long.valueOf(gVar.field_receiveCostTime));
        dw0Var.set(23, wb0Var);
        dw0Var.set(26, Long.valueOf(p4Var.f319079e.getLong(24)));
        dw0Var.set(27, Integer.valueOf(task.f211932b2));
        dw0Var.set(28, Long.valueOf(gVar.field_recvedBytes));
        dw0Var.set(30, 0);
        dw0Var.set(31, 0);
        zi2.l lVarQd = ((w6) n0.c(w6.class)).Qd();
        rj.l lVar = lVarQd.f445045r;
        String str = task.Z1;
        oh5.o oVar = (oh5.o) lVar.get(str);
        dw0Var.set(24, Integer.valueOf(oVar != null ? (int) ((Number) oVar.f319917f).longValue() : 0));
        rj.l lVar2 = lVarQd.f445045r;
        oh5.o oVar2 = (oh5.o) lVar2.get(str);
        String str2 = "";
        if (oVar2 == null || (v72Var2 = (v72) oVar2.f319915d) == null || (string = v72Var2.getString(0)) == null) {
            string = "";
        }
        dw0Var.set(25, string);
        oh5.o oVar3 = (oh5.o) lVar2.get(str);
        if (oVar3 != null && (v72Var = (v72) oVar3.f319915d) != null && (string2 = v72Var.getString(0)) != null) {
            str2 = string2;
        }
        dw0Var.set(20, str2);
        i4 i4Var = i4.f424949a;
        m2.j("Finder.FinderNetworkStatusStatistic", "addNetworkInfo info:" + dw0Var + " size:" + i4.f424950b.size(), null);
        CopyOnWriteArrayList copyOnWriteArrayList = i4.f424952d;
        if (copyOnWriteArrayList.size() > 10) {
            copyOnWriteArrayList.remove(0);
        }
        copyOnWriteArrayList.add(dw0Var);
    }
}
