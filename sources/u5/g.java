package u5;

import androidx.work.impl.WorkDatabase;
import c6.g0;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes11.dex */
public abstract class g {

    /* renamed from: a */
    public static final String f369938a = t5.a0.e("Schedulers");

    public static void a(t5.d dVar, WorkDatabase workDatabase, List list) {
        if (list == null || list.size() == 0) {
            return;
        }
        c6.x xVarN = workDatabase.n();
        workDatabase.c();
        try {
            g0 g0Var = (g0) xVarN;
            List listC = g0Var.c(dVar.f361472h);
            List listB = g0Var.b(200);
            if (((ArrayList) listC).size() > 0) {
                long jCurrentTimeMillis = System.currentTimeMillis();
                Iterator it = ((ArrayList) listC).iterator();
                while (it.hasNext()) {
                    g0Var.l(((c6.w) it.next()).f19742a, jCurrentTimeMillis);
                }
            }
            workDatabase.h();
            workDatabase.f();
            ArrayList arrayList = (ArrayList) listC;
            if (arrayList.size() > 0) {
                c6.w[] wVarArr = (c6.w[]) arrayList.toArray(new c6.w[arrayList.size()]);
                Iterator it5 = list.iterator();
                while (it5.hasNext()) {
                    f fVar = (f) it5.next();
                    if (fVar.c()) {
                        fVar.e(wVarArr);
                    }
                }
            }
            ArrayList arrayList2 = (ArrayList) listB;
            if (arrayList2.size() > 0) {
                c6.w[] wVarArr2 = (c6.w[]) arrayList2.toArray(new c6.w[arrayList2.size()]);
                Iterator it6 = list.iterator();
                while (it6.hasNext()) {
                    f fVar2 = (f) it6.next();
                    if (!fVar2.c()) {
                        fVar2.e(wVarArr2);
                    }
                }
            }
        } catch (Throwable th6) {
            workDatabase.f();
            throw th6;
        }
    }
}
