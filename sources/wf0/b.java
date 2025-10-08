package wf0;

import ht4.i0;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.jvm.internal.o;

/* loaded from: classes6.dex */
public class b implements Runnable {
    @Override // java.lang.Runnable
    public void run() {
        d dVar = c.f391535a;
        dVar.getClass();
        dVar.f391539d.i("KeyNodeInfo", "DELETE FROM KeyNodeInfo where happen_time<=" + (System.currentTimeMillis() - (e.c() * 86400000)));
        a aVar = c.f391536b;
        aVar.getClass();
        String str = "DELETE FROM FewShotLearning where time<=" + (System.currentTimeMillis() - 15552000000L);
        i0 i0Var = aVar.f391534d;
        i0Var.i("FewShotLearning", str);
        ArrayList arrayList = new ArrayList();
        arrayList.add("MomentVideo");
        arrayList.add("LiveHomeRedDot");
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            String str2 = (String) it.next();
            int i16 = 0;
            int iX0 = aVar.x0(str2, 0);
            int iX02 = aVar.x0(str2, 1);
            int i17 = iX0 > 1500 ? iX0 - 1500 : 0;
            if (iX02 > 1500) {
                i16 = iX02 - 1500;
            }
            i0Var.i("FewShotLearning", "DELETE FROM FewShotLearning WHERE rowid IN (SELECT rowid FROM FewShotLearning WHERE label=0 AND model=='" + str2 + "' ORDER BY time LIMIT " + i17 + ");");
            i0Var.i("FewShotLearning", "DELETE FROM FewShotLearning WHERE rowid IN (SELECT rowid FROM FewShotLearning WHERE label=1 AND model=='" + str2 + "' ORDER BY time LIMIT " + i16 + ");");
        }
        f fVar = c.f391537c;
        fVar.getClass();
        String str3 = "DELETE FROM PredictResultCache where save_time<=" + (System.currentTimeMillis() - 86400000);
        i0 i0Var2 = fVar.f391543d;
        o.d(i0Var2);
        i0Var2.i("PredictResultCache", str3);
    }
}
