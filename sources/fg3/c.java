package fg3;

import android.content.Intent;
import com.tencent.mm.plugin.report.service.g0;
import com.tencent.mm.storage.i1;
import java.util.Iterator;
import java.util.LinkedList;
import wq4.d5;
import wq4.e5;
import wq4.h5;
import wq4.n5;
import wq4.sj;
import wq4.wk;
import wq4.xk;
import wq4.yk;

/* loaded from: classes13.dex */
public abstract class c {
    public static String a(wk wkVar) {
        xk xkVar;
        if (wkVar == null || (xkVar = wkVar.f413497d) == null || xkVar.f414403g == null) {
            return "";
        }
        StringBuilder sb6 = new StringBuilder("[");
        Iterator it = wkVar.f413497d.f414403g.iterator();
        while (it.hasNext()) {
            yk ykVar = (yk) it.next();
            sb6.append(ykVar.f415284d + "#" + ykVar.f415287g + ";");
            LinkedList linkedList = ykVar.f415289i;
            if (linkedList != null) {
                Iterator it5 = linkedList.iterator();
                while (it5.hasNext()) {
                    yk ykVar2 = (yk) it5.next();
                    sb6.append(ykVar2.f415284d + "#" + ykVar2.f415287g + ";");
                }
            }
        }
        sb6.append("]");
        return sb6.toString();
    }

    public static String b(sj sjVar) {
        if (sjVar == null) {
            return "";
        }
        StringBuilder sb6 = new StringBuilder("[");
        Iterator it = sjVar.f409895d.iterator();
        while (it.hasNext()) {
            h5 h5Var = (h5) it.next();
            n5 n5Var = h5Var.f400529d;
            if (n5Var != null) {
                long j16 = n5Var.f405388d;
                e5 e5Var = h5Var.f400534i;
                if (e5Var == null) {
                    sb6.append(j16);
                    sb6.append(";");
                } else {
                    LinkedList linkedList = e5Var.f397930e;
                    if (linkedList != null) {
                        Iterator it5 = linkedList.iterator();
                        while (it5.hasNext()) {
                            d5 d5Var = (d5) it5.next();
                            sb6.append(j16);
                            sb6.append("#");
                            sb6.append(d5Var.f397104g);
                            sb6.append(";");
                        }
                    }
                }
            }
        }
        sb6.append("]");
        return sb6.toString();
    }

    public static void c(String str, int i16, int i17, int i18, long j16, long j17, int i19, int i26, int i27, int i28, String str2, String str3, String str4, String str5, String str6, String str7, Intent intent, int i29) {
        long j18 = j16 / 1000;
        long j19 = j17 / 1000;
        g0.INSTANCE.c(10298, str, Integer.valueOf(i16), Integer.valueOf(i17), Integer.valueOf(i18), Long.valueOf(j16), Long.valueOf(j17), Integer.valueOf(i19), Integer.valueOf(i26), Integer.valueOf(i27), Integer.valueOf(i28), str2, str3, str4, Integer.valueOf(i1.f183472b), str5, str6, str7, Long.valueOf(System.currentTimeMillis()), Integer.valueOf(intent != null ? intent.getIntExtra("Contact_Sub_Scene", 0) : 0), Integer.valueOf(i29));
    }
}
